# TP Java : Programmation orientée objet

Classe, héritage et polymorphisme, avec une petite application pédagogique.

**Auteur :** Bejaoui Khaled

## Description
Modélisation des personnes d'un établissement : étudiants et enseignants.

## Classes (package `ecole`)
- `Personne` : classe abstraite (nom, prénom, email, `getRole()`, `afficherInfos()`)
- `Etudiant` : hérite de `Personne` (matricule, notes, moyenne)
- `Enseignant` : hérite de `Personne` (spécialité, nombre d'heures)
- `Cours` : bonus (responsable, étudiants inscrits, meilleur étudiant)
- `Main` : tableau polymorphe `Personne[]` et affichage

## Notions utilisées
Encapsulation, héritage (`extends`, `super`), redéfinition (`@Override`), classe abstraite, polymorphisme.

## Exécution
Importer le projet dans Eclipse (JDK 17 ou supérieur), puis lancer `Main.java` avec Run As > Java Application.
