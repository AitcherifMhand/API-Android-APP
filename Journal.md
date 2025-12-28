# Journal of advancement

Author : Ait cherif M'hand


# Travail effectué

## 1. Robustesse du Parsing JSON (Moshi)

Plusieurs crashs (`JsonDataException`) provenaient de l'API Disney.
Certains champs renvoyés pouvaient être `null`, alors que nos data classes les définissaient comme non-nullables.

**Modifications apportées :**

* `previousPage` et `nextPage` → `String?` dans la data class **Info**
* `imageUrl` → `String?` dans la data class **DisneyCharacter**

Ces ajustements évitent les crashs lors du parsing et rendent l'application plus robuste.

---

## 2. Mise en place de l'Architecture (Repository Pattern)

Implémentation du pattern **Repository** afin de respecter les consignes MVVM + Clean Architecture.

**Ajouts :**

* Création de la classe **DisneyRepository** pour isoler les appels réseau.
* Création des classes outils pour la gestion d’erreurs :

  * `Resource<T>` : sealed class pour représenter Succès / Erreur
  * `AppError` : sealed class pour typer les erreurs (Network, Server, External)


---

## Utilisation de l'IA ()

**Pourquoi :**
Analyse des stacktraces et aide à structurer le Repository.
Analyser les appels api et pointer les bugs .
Suggestions pour corriger un bug d'affichage dans le drawer
Deboggage
**Pour quelle partie :**

* **Debug** :

  * Compréhension de l’erreur *Argument type mismatch* dans Jetpack Compose
  * Diagnostic des erreurs `JsonDataException`
  * Corriger les intents qui se planter
  * corriger une error avec le search par rapport au DAO
  * implementer une suggestions pour gerer m'affichage des données mis a jour par le viewmodel dans le view entre la route des favoris et la route all



