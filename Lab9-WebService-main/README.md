# 🎓 Service de Gestion des Étudiants (Android + PHP)
chemrari maroua 




## 🛠️ Stack Technique
- **Mobile :** Android Studio (Java), Volley (HTTP), GSON (Parsing JSON).
- **Backend :** PHP 8 (Scripts Web Service).
- **Base de données :** MySQL (via XAMPP/WAMP).

---

## 🚀 Guide d'Installation (Étape par étape)

Pour faire fonctionner ce projet sur votre machine, suivez attentivement ces étapes :

### 1. Configuration de la Base de Données
*   Lancez **MySQL** via XAMPP ou WAMP.
*   Créez une base de données nommée `school1`.
*   Importez ou exécutez le code SQL suivant pour créer la table :
```sql
CREATE TABLE etudiant (
    id INT PRIMARY KEY AUTO_INCREMENT,
    nom VARCHAR(50),
    prenom VARCHAR(50),
    ville VARCHAR(50),
    sexe VARCHAR(10)
);
```

### 2. Configuration du Serveur PHP (Backend)

*   Copiez ce dossier **`WebService_PHP`** et collez-le dans le répertoire de votre serveur local (ex: `C:\xampp\htdocs\`).
*   **Important :** Le dossier dans `htdocs` doit se nommer exactement `WebService_PHP`.
*   Lancez le module **Apache** via XAMPP.

### 3. Configuration de l'Application Android
*   Ouvrez le projet dans **Android Studio**.
*   **IP Serveur :**
    *   Si vous utilisez un **téléphone réel**,le projet est déjà configuré sur l'adresse IP de mon ordinateur, il faut que tu remplace par celle de votre ordinateur par exemple 192.168.1.x .
    *   Si vous utilisez l'**émulateur**, ouvrez `AddEtudiant.java` et `ListEtudiant.java` et remplacez par `http://10.0.2.2/` (alias du localhost PC).
*   Compilez et lancez l'application !

---

## 📱 Fonctionnalités du Challenge
*   **Ajout** : Formulaire complet avec sélecteur de villes et genre.
*   **Liste** : Affichage dynamique de tous les étudiants.
*   **Modification** : Cliquez sur un étudiant pour modifier ses informations.
*   **Suppression** : Cliquez sur un étudiant pour le supprimer (avec alerte de confirmation).

---
