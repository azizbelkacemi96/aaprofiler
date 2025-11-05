# Temperature Converter (Android)

Cette application Android en Kotlin propose un convertisseur de températures simple permettant de passer de Fahrenheit à Celsius et inversement.

## Fonctionnalités

- Saisie d'une température au format décimal.
- Sélection du sens de conversion (Fahrenheit → Celsius ou Celsius → Fahrenheit).
- Affichage du résultat arrondi à deux décimales.
- Messages d'erreur lorsque la saisie est vide ou invalide.

## Prérequis

- Android Studio Iguana (ou version ultérieure).
- Android SDK 34.
- JDK 17.

## Lancer le projet

1. Cloner ce dépôt et ouvrir le dossier `android-temperature-converter` dans Android Studio.
2. Synchroniser Gradle si nécessaire.
3. Exécuter l'application sur un émulateur ou un appareil physique Android (minSdk 24).

## Architecture

Le projet se compose d'un module unique `app` utilisant View Binding pour relier l'interface XML à `MainActivity`.

- `MainActivity.kt` : logique de conversion et gestion de l'interface.
- `activity_main.xml` : écran principal avec le champ de saisie, les options de conversion et l'affichage du résultat.

## Tests

Les dépendances de test unitaires (JUnit) et instrumentés (AndroidX Test) sont configurées, mais aucun test automatisé n'est encore fourni.
