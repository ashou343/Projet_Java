# User Management Application

## Description
Cette application Java permet de gérer des utilisateurs.
Elle suit l’architecture MVC (Model – View – Controller).

Fonctionnalités :
- Ajouter un utilisateur
- Récupérer un utilisateur par ID
- Afficher tous les utilisateurs
- Supprimer un utilisateur

## Architecture
Le projet est structuré selon le modèle MVC :
- Model : User
- Repository : gestion des données
- Service : logique métier
- Controller : gestion des interactions utilisateur

## Technologies utilisées
- Java 8
- Architecture MVC
- Stockage en mémoire (HashMap)
- Préparation pour une migration MySQL

## Lancement de l’application
Exécuter la classe `Main.java`.

## Évolutions possibles
- Migration vers une base de données MySQL
- Ajout d’une interface web avec Spring Boot
