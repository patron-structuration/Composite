# Patron Composite

Le patron Composite permet de composer des objets en **structure arborescente** et de traiter **de la même manière** les objets simples (feuilles) et les objets composés (composites).

## Projets

- **`exemple-cours/`** : exemple du cours, un document composé de `Section` (composite) et de `Paragraphe` (feuille).
- **`exemple-modifie/`** : même exemple avec une nouvelle feuille `Image`. `description()` est rendue polymorphe, donc on peut ajouter une feuille sans modifier `Section`.
- **`exemple-exercice/`** : exercice du cours **non résolu en classe** (système de fichiers avec dossiers, fichiers TXT et PDF). La solution proposée est personnelle.

Chaque projet a son propre README avec le détail des classes.
