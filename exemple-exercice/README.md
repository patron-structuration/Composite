# Patron Composite – Exercice : système de fichiers

> **Exercice du cours non résolu.** L'énoncé ci-dessous a été donné en cours sans correction. La solution de ce dossier est une proposition personnelle, pas un corrigé officiel.

## Énoncé

On considère un système de gestion de fichiers. Ce système gère des dossiers (répertoires) et chaque répertoire peut contenir des sous-répertoires (pouvant eux aussi contenir des sous-répertoires) et des fichiers. Le système ne connaît que 2 types de fichiers : les fichiers TXT et les fichiers PDF. Chaque élément du système de fichiers est caractérisé par :

- Deux attributs : nom et type (txt, pdf ou dossier)
- Des méthodes :
  - `decrire` : affiche le nom et le type de l'élément. Un dossier affiche en plus la description de tous les éléments qu'il contient.
  - ajouter un élément à un autre
  - supprimer un élément d'un autre
  - obtenir le i-ème élément d'un autre

## Solution proposée

Le patron Composite permet de composer des objets en **structure arborescente** et de traiter **de la même manière** les objets simples et les objets composés.

| Classe | Rôle dans le patron |
|---|---|
| `ElementSysteme` (abstraite) | **Composant** : interface commune (`decrire()`, `ajouter()`, `supprimer()`, `getElement()`) |
| `Fichier` (abstraite) | **Feuille** : `ajouter()` / `supprimer()` / `getElement()` lèvent une exception |
| `FichierTxt`, `FichierPdf` | Feuilles concrètes |
| `Dossier` | **Composite** : contient une liste d'`ElementSysteme` (fichiers ou dossiers) |
| `TypeElement` | Énumération : `TXT`, `PDF`, `DOSSIER` |

- `decrire()` d'un `Dossier` s'affiche puis appelle `decrire()` sur ses enfants (récursif, avec indentation).
- `App` construit l'arbre : `racine` → (`cours` → `notes.txt`, `patrons` → `composite.pdf`, `decorateur.pdf`), `todo.txt`.
