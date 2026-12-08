# Patron Composite – Exemple modifié

Le patron Composite permet de composer des objets en **structure arborescente** et de traiter **de la même manière** les objets simples et les objets composés.

Reprise de l'exemple du cours (document) avec **une nouvelle feuille : `Image`**.

| Classe | Rôle dans le patron |
|---|---|
| `Texte` (abstraite) | **Composant** : interface commune (`longueur()`, `description()`, `ajout()`, `retrait()`) |
| `Paragraphe` | **Feuille** : contient du texte |
| `Image` *(nouvelle)* | **Feuille** : un fichier image + une légende (`longueur()` = longueur de la légende) |
| `Section` | **Composite** : contient une liste de `Texte` |

**Modifications par rapport au cours :**
- `description()` est déplacée dans `Texte` : chaque élément se décrit lui-même, `Section` n'utilise plus `instanceof`. On peut ainsi ajouter `Image` sans modifier `Section`.
- `ajout(String)` devient `ajout(Texte)` pour avoir la même interface dans le composant et le composite.
