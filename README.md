# LAB-9-Consommer-un-Web-Service-PHP

Application Andro*

https://github.com/user-attachments/assets/832050c6-3073-460e-8894-86f9e5f60c69

id Java `GEtudiant` qui consomme un Web Service PHP/MySQL avec Volley et Gson.

## Objectif

L'application permet d'ajouter un etudiant dans une base MySQL `school`, table `Etudiant`, en envoyant les donnees vers un service PHP local XAMPP.

## Parcours de l'application

1. L'utilisateur ouvre l'application `GEtudiant`.
2. L'ecran principal affiche deux actions :
   - Ajouter un etudiant
   - Voir la liste des etudiants
3. Dans l'ecran d'ajout, l'utilisateur saisit :
   - le nom
   - le prenom
   - la ville avec un `Spinner`
   - le sexe avec deux `RadioButton`
4. Quand l'utilisateur clique sur `ADD`, l'application verifie que les champs obligatoires sont remplis.
5. L'application envoie une requete `POST` avec Volley vers :

```text
http://10.0.2.2/projet/ws/createEtudiant.php
```

6. Les parametres envoyes sont :

```text
nom
prenom
ville
sexe
```

7. La reponse JSON du serveur est parse avec Gson.
8. La reponse est affichee dans Logcat.
9. Un message `Toast` confirme le succes ou affiche une erreur.
10. L'utilisateur peut ouvrir la liste des etudiants.
11. L'application envoie une requete `GET` vers :

```text
http://10.0.2.2/projet/ws/loadEtudiant.php
```

12. Les etudiants sont affiches dans une `ListView`.

## Test rapide

1. Lancer XAMPP.
2. Demarrer Apache et MySQL.
3. Verifier que le projet PHP existe dans :

```text
C:/xampp/htdocs/projet
```

4. Lancer l'application sur l'emulateur Android.
5. Ajouter un etudiant, par exemple :

```text
Nom : DUPONT
Prenom : Sara
Ville : Casablanca
Sexe : femme
```

6. Cliquer sur `ADD`.
7. Verifier la reponse dans Logcat avec le tag `REPONSE`.
8. Ouvrir phpMyAdmin et verifier l'ajout dans la table `Etudiant`.

## Remarque

Dans l'emulateur Android, `10.0.2.2` represente le `localhost` de la machine PC. C'est pour cela que les URLs n'utilisent pas `localhost`.
