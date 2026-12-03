# Projet Méthode Numériques pour l'Apprentissage Machine

Pour ce projet, nous avons codés plusieurs programmes principaux pour pouvoir tester les différents modes d'exécutions.

## Mode interactif

* **InterActive Main.java** : L'utilisateur fait se déplacer le drone dans un environnement qui ne contient pas de cellule danger, via l'interface du terminal. Les 3 paramètres `maxX`, `maxY` définissant la taille du terrain, et `zoneCount` sont internes au programme, pour les modifier, il faut modifier le code. De plus `ZoneCount` doit être un carré parfait pour que le programme fonctionne dans le fichier.
* **InteractiveMain_v2.java** : Ici, le drone se déplace dans l'environnement décrit dans le fichier `terrain.csv` situé à la racine du projet (voir plus loin pour la syntaxe du fichier).

## Mode Automatique

* **AutoMain.java** : Ce programme a besoin de deux fichiers à la racine du projet :
  * `terrain.csv` qui définit l'environnement
  * `actions.csv` qui définit la liste des actions effectuées par le programme

## Syntaxe des fichiers

### `terrain.csv`

Il est important de noter que la coordonnée `x` correspond à un numéro de ligne sur l'interface.
Ce fichier doit contenir au minimum les éléments suivants :

* Les 3 paramètres `maxX`, `maxY` et `zoneCount` définis de la façon suivante :
  ```csv
  PARAM, Nom du paramètre, valeur
  ```
* La base et ses coordonnées `x` et `y` définis avec :
  ```csv
  BASE,x,y
  ```

On peut rajouter les arguments optionnels suivants :

* Une probabilité de crash (dont la valeur par défaut est fixée à 100%) avec :
  ```csv
  PARAM, proba_crash,valeur
  ```
* Une case de danger en `(x,y)` avec :
  ```csv
  DANGER,x,y
  ```
* Une zone de danger rectangulaire entre les points `(x1,y1)` et `(x2,y2)` avec :
  ```csv
  ZONE_DANGER,x1,y1,x2,y2
  ```

---
*Page 2*

* Une ligne de danger sur la ligne `x`, et entre les colonnes `y1` et `y2` avec :
  ```csv
  LIGNE_DANGER,x,y1,y2
  ```
* Une colonne de danger sur la colonne `y`, et entre les lignes `x1` et `x2` avec :
  ```csv
  LIGNE_DANGER,y,x1,x2
  ```
* Une diagonale de danger entre les points `(x1,y1)` et `(x2,y2)` avec :
  ```csv
  DIAGONALE_DANGER,x1,y1,x2,y2
  ```
  > À noter que si les points `(x1,y1)` et `(x2,y2)` ne sont pas sur une même diagonale, cette ligne ne fera rien.

### `actions.csv`

La liste des commandes qu'il est possible de mettre dans ce fichier est la suivante :

* `TAKEOFF`
* `DOCK`
* `UNDOCK`
* `CHARGE`
* `RETURN_HOME`
* `EMERGENCY_STOP`
* `MOVE,x,y`
* `AVOID_MANEUVER,x,y`

Cette liste d'actions correspond à l'ensemble des fonctions demandées dans le sujet.
