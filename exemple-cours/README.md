# Patron Composite – Exemple du cours

Le patron Composite permet de composer des objets en **structure arborescente** et de traiter **de la même manière** les objets simples et les objets composés.

## Application ici : un document

| Classe | Rôle dans le patron |
|---|---|
| `Texte` (abstraite) | **Composant** : interface commune (`longueur()`, `ajout()`, `retrait()`) |
| `Paragraphe` | **Feuille** : objet simple, contient du texte |
| `Section` | **Composite** : contient une liste de `Texte` (paragraphes ou autres sections) |

- `longueur()` d'une `Section` = somme des `longueur()` de ses enfants (appel récursif).
- `ajout()` / `retrait()` sur une feuille lèvent une exception.
- `App` construit l'arbre : `Section 2` → (`Section 1` → `Titre 1`, `Titre 2`), `Titre 3`.
