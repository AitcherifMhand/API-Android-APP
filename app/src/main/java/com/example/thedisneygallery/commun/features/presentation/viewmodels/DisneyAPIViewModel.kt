package com.example.thedisneygallery.commun.features.presentation.viewmodels

import android.content.Context
import android.media.MediaScannerConnection
import android.net.Uri
import android.os.Environment
import android.util.Log
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.datastore.preferences.preferencesDataStore
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.thedisneygallery.commun.features.domain.model.DisneyCharacter
import com.example.thedisneygallery.commun.features.domain.usecases.GetCharacterDetailsUseCase
import com.example.thedisneygallery.commun.features.domain.usecases.GetCharactersUseCase
import com.example.thedisneygallery.commun.features.domain.usecases.GetFavouriteCharactersUseCase
import com.example.thedisneygallery.commun.features.domain.usecases.searchCharacterUseCase
import com.example.thedisneygallery.commun.features.domain.usecases.updateCharacterUseCase
import com.example.thedisneygallery.commun.features.presentation.view.DetailUiState
import com.example.thedisneygallery.commun.features.presentation.view.DisneyUIState
import com.squareup.moshi.Moshi
import com.squareup.moshi.Types
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.io.BufferedReader
import java.io.File
import java.io.InputStreamReader
import java.net.UnknownHostException
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import com.example.thedisneygallery.commun.features.domain.usecases.DeleteCharacterUseCase
import kotlinx.coroutines.flow.map

val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "settings")

enum class SortType { NONE, AZ, FILMS, GAMES, PARKS }
class DisneyAPIViewModel(
    private val context: Context,
    private val getCharactersUseCase: GetCharactersUseCase,
    private val getCharacterDetailsUseCase: GetCharacterDetailsUseCase,
    private val searchCharacterUseCase: searchCharacterUseCase,
    private val updateCharacterUseCase: updateCharacterUseCase,
    private val favouritesUseCase: GetFavouriteCharactersUseCase,
    private val deleteCharacterUseCase: DeleteCharacterUseCase
) : ViewModel() {

    enum class DisplayMode { ALL, FAVORITES }
    private var currentMode = DisplayMode.ALL
    private val SORT_KEY = stringPreferencesKey("sort_mode")
    private var rawList: List<DisneyCharacter> = emptyList()
    private val _results = mutableStateOf<List<DisneyCharacter>>(listOf())
    val results: State<List<DisneyCharacter>> = _results

    var errMessage = mutableStateOf("")
    private val _uiState = MutableStateFlow<DisneyUIState>(DisneyUIState.Loading)
    val uiState = _uiState.asStateFlow()
    private val _searchQuery = MutableStateFlow("")
    val searchQuery = _searchQuery.asStateFlow()
    private var currentSortType: SortType = SortType.NONE
    
    private val _isOffline = MutableStateFlow(false)
    val isOffline = _isOffline.asStateFlow()

    init {
        viewModelScope.launch {
            context.dataStore.data
                .map { preferences ->
                    val sortName = preferences[SORT_KEY] ?: SortType.NONE.name
                    try { SortType.valueOf(sortName) } catch (e: Exception) { SortType.NONE }
                }
                .collect { savedSortType ->
                    currentSortType = savedSortType
                    if (rawList.isNotEmpty()) {
                        saveSort(savedSortType)
                    }
                }
        }
        getResults()
    }
    private fun saveSort(sortType: SortType) {
        if (rawList.isEmpty()) return

        val sortedList = when (sortType) {
            SortType.AZ -> rawList.sortedBy { it.name }
            SortType.FILMS -> rawList.sortedByDescending { it.films.isNotEmpty() }
            SortType.GAMES -> rawList.sortedByDescending { it.videoGames.isNotEmpty() }
            SortType.PARKS -> rawList.sortedByDescending { it.parkAttractions.isNotEmpty() }
            SortType.NONE -> rawList
        }

        _uiState.value = DisneyUIState.Success(sortedList, _isOffline.value)
    }
     fun getResults() {
         viewModelScope.launch {
             _uiState.value = DisneyUIState.Loading
             getCharactersUseCase().fold(
                 onSuccess = { (characters, isOffline) ->
                     rawList = characters
                     _isOffline.value = isOffline
                     saveSort(currentSortType)
                 },
                 onFailure = { exception ->
                     val message = if (exception is UnknownHostException) {
                         _isOffline.value = true
                         "Pas de connexion internet"
                     } else {
                         exception.message ?: "Erreur"
                     }
                     _uiState.value = DisneyUIState.Error(message)
                 }
             )
         }
    }

    fun onSearchQueryChanged(query: String) {
        _searchQuery.value = query
        viewModelScope.launch() {
            _uiState.value = DisneyUIState.Loading
            if (query.isEmpty()) {
                getResults()
            } else {
                searchCharacterUseCase(query).fold(
                    onSuccess = { characters ->
                        rawList = characters
                        _uiState.value = DisneyUIState.Success(characters, _isOffline.value)
                    },
                    onFailure = { exception ->
                        _uiState.value = DisneyUIState.Error(exception.message ?: "Unknown Error")
                    }
                )
            }
        }
    }

    private val _detailUiState = MutableStateFlow<DetailUiState>(DetailUiState.Loading)
    val detailUiState = _detailUiState.asStateFlow()

    fun loadCharacterDetail(id: Int) {
        val currentState = _detailUiState.value
        if (currentState is DetailUiState.Success && currentState.character._id == id) {
            return
        }
        viewModelScope.launch {
            _detailUiState.value = DetailUiState.Loading
            getCharacterDetailsUseCase(id).fold(
                onSuccess = { character ->
                    _detailUiState.value = DetailUiState.Success(character)
                },
                onFailure = { e ->
                    _detailUiState.value = DetailUiState.Error(e.message ?: "Unknown Error")
                }
            )
        }
    }

    fun favourite(character: DisneyCharacter) {
        viewModelScope.launch {
            val newFavoriteStatus = !character.favourite
            updateCharacterUseCase(character, newFavoriteStatus).fold(
                onSuccess = { updatedList ->
                    val currentDetailState = _detailUiState.value
                    if (currentDetailState is DetailUiState.Success && currentDetailState.character._id == character._id) {
                        _detailUiState.value = DetailUiState.Success(
                            currentDetailState.character.copy(favourite = newFavoriteStatus)
                        )
                    }
                    refreshList()
                    _results.value = updatedList
                    _uiState.value = DisneyUIState.Success(updatedList, _isOffline.value)
                },
                onFailure = { e ->
                    Log.e("Favourite update Error", "database update failure")
                }
            )
        }
    }
    fun favouriteList(ids: List<Int>) {
        val currentList = (_uiState.value as? DisneyUIState.Success)?.characters ?: return

        currentList.filter { it._id in ids }.forEach { character ->
            favourite(character)
        }
    }
    fun showFavouritesOnly() {
            viewModelScope.launch {
                _uiState.value = DisneyUIState.Loading
                favouritesUseCase().fold(
                    onSuccess = { favs ->
                        _uiState.value = DisneyUIState.Success(favs, _isOffline.value)
                    },
                    onFailure = { e ->
                        _uiState.value = DisneyUIState.Error(e.message ?: "Erreur chargement favoris")
                    }
                )
            }
        }

    fun selectCharacter(character: DisneyCharacter) {
        _detailUiState.value = DetailUiState.Success(character)
    }
    private fun refreshList() {
        when (currentMode) {
            DisplayMode.ALL -> getResults()
            DisplayMode.FAVORITES -> showFavouritesOnly()
        }
    }
    fun setDisplayMode(mode: DisplayMode) {
        currentMode = mode
        refreshList()
    }
    fun deleteCharacter(character: DisneyCharacter) {
        viewModelScope.launch {
            deleteCharacterUseCase(character).fold(
                onSuccess = {
                    refreshList()
                },
                onFailure = { e -> _uiState.value = DisneyUIState.Error(e.message ?: "Erreur") }
            )
        }
    }

    fun deleteCharacterList(ids: List<Int>) {
        val currentList = (_uiState.value as? DisneyUIState.Success)?.characters ?: return

        currentList.filter { it._id in ids }.forEach { character ->
            deleteCharacter(character)
        }
    }

    fun sortCharactersAZ() {
        saveSortPreference(SortType.AZ)
    }

    fun sortCharactersfilms() {
        saveSortPreference(SortType.FILMS)
    }

    fun sortCharactersByGames() {
        saveSortPreference(SortType.GAMES)
    }

    fun sortCharactersByParks() {
        saveSortPreference(SortType.PARKS)
    }

    private fun saveSortPreference(sortType: SortType) {
        viewModelScope.launch {
            context.dataStore.edit { settings ->
                settings[SORT_KEY] = sortType.name
            }
        }
    }
    fun exportFavouritesToJson(context: Context) {
        viewModelScope.launch {
            favouritesUseCase().fold(
                onSuccess = { favList ->
                    if (favList.isEmpty()) {
                        Log.d("ExportJSON", "No favourites to export.")
                    }

                    try {
                        val moshi = Moshi.Builder().add(KotlinJsonAdapterFactory()).build()
                        val listType = Types.newParameterizedType(List::class.java, DisneyCharacter::class.java)
                        val adapter = moshi.adapter<List<DisneyCharacter>>(listType)
                        val jsonString = adapter.toJson(favList)

                        val downloadsDir = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS)
                        val file = File(downloadsDir, "disney_favourites.json")
                        file.writeText(jsonString)

                        MediaScannerConnection.scanFile(context, arrayOf(file.absolutePath), null, null)
                        Log.d("ExportJSON", "Favourites exported to: ${file.absolutePath}")
                    } catch (e: Exception) {
                        Log.e("ExportJSON", "Error exporting favourites", e)
                    }
                },
                onFailure = { e ->
                    Log.e("ExportJSON", "Failed to fetch favourites", e)
                }
            )
        }
    }

    fun importFavouritesFromJSON(context: Context, uri: Uri) {
        viewModelScope.launch {
            try {
                val contentResolver = context.contentResolver
                val stringBuilder = StringBuilder()
                contentResolver.openInputStream(uri)?.use { inputStream ->
                    BufferedReader(InputStreamReader(inputStream)).use { reader ->
                        var line: String? = reader.readLine()
                        while (line != null) {
                            stringBuilder.append(line)
                            line = reader.readLine()
                        }
                    }
                }
                val jsonString = stringBuilder.toString()
                val moshi = Moshi.Builder().add(KotlinJsonAdapterFactory()).build()
                val listType = Types.newParameterizedType(List::class.java, DisneyCharacter::class.java)
                val adapter = moshi.adapter<List<DisneyCharacter>>(listType)

                val importedList = adapter.fromJson(jsonString) ?: emptyList()
                var lastUpdatedList: List<DisneyCharacter>? = null

                importedList.forEach { character ->
                    updateCharacterUseCase(character, true).fold(
                        onSuccess = { updatedList ->
                            lastUpdatedList = updatedList
                        },
                        onFailure = { e ->
                            Log.e("ImportJSON", "Failed to update character ${character.name}")
                        }
                    )
                }
                if (lastUpdatedList != null) {
                    _results.value = lastUpdatedList!!
                    _uiState.value = DisneyUIState.Success(lastUpdatedList!!, _isOffline.value)
                } else {
                    getResults()
                }

            } catch (e: Exception) {
                Log.e("ImportJSON", "Error reading file", e)
            }
        }
    }
}
