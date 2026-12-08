# Patron Composite

Le patron Composite permet de composer des objets en **structure arborescente** et de traiter **de la même manière** les objets simples (feuilles) et les objets composés (composites).

## Projets

- **`exemple-cours/`** : exemple du cours, un document composé de `Section` (composite) et de `Paragraphe` (feuille).
- **`exemple-modifie/`** : même exemple avec une nouvelle feuille `Image`. `description()` est rendue polymorphe, donc on peut ajouter une feuille sans modifier `Section`.

Chaque projet a son propre README avec le détail des classes.
