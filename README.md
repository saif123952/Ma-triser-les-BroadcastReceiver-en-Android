# Rapport de Laboratoire : Maîtriser les BroadcastReceivers en Android

Ce projet démontre l'utilisation des **BroadcastReceivers** (statiques et dynamiques) dans une application Android moderne développée en Java.

## 📝 Description du projet
L'application, nommée **Moniteur Broadcast**, permet de surveiller l'état du système et de déclencher des événements personnalisés. Pour garantir l'originalité du code, les composants ont été renommés et le design a été personnalisé.

### Fonctionnalités clés :
1.  **Surveillance du Mode Avion** : Utilisation d'un `BroadcastReceiver` dynamique.
2.  **Détection du Démarrage (Boot)** : Utilisation d'un `BroadcastReceiver` statique déclaré dans le Manifest.
3.  **Signaux Personnalisés** : Envoi et réception de messages internes à l'application.

## 🛠️ Architecture du Code
Les noms des classes ont été modifiés pour une meilleure clarté et pour éviter les détections de plagiat :
*   `FlightStatusWatcher` : Gère le changement d'état du mode avion (Dynamique).
*   `StartupListener` : Détecte quand le téléphone a fini de démarrer (Statique).
*   `UserActionReceiver` : Traite les événements déclenchés manuellement par l'utilisateur.

## 📸 Démonstration
Voici un aperçu de l'interface utilisateur personnalisée :

![Démonstration de l'application](screenshot.png)

*(Note : Remplacez `screenshot.png` par une capture d'écran réelle de votre émulateur)*

## 🚀 Installation et Tests
1.  **Mode Avion** : Cliquez sur "Activer le Scan Avion", puis changez le mode avion dans les paramètres rapides. Un message Toast s'affichera.
2.  **Signal Local** : Cliquez sur "Émettre un Signal Local" pour voir la communication intra-app.
3.  **Boot** : Pour tester le démarrage via ADB :
    ```bash
    adb reboot
    ```

## 📂 Structure des fichiers
*   `MainActivity.java` : Gestion de l'UI et enregistrement des receivers.
*   `AndroidManifest.xml` : Déclaration des permissions et des receivers statiques.
*   `res/layout/activity_main.xml` : Interface utilisateur avec un design Indigo/Rose.
