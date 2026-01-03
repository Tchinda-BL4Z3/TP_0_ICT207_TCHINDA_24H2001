
#### Name: **TCHINDA FOGANG PIERRE LEGARND**
#### Matricule: **24H2001**
#### Niveau: **L2**
## UE : **ICT207 - Programmation en Java**

- **Application 1 & 2** : *Classe Point* 

### Exercice : Manipulation de la Classe Point

#### Description :
Ce projet implémente une classe de base `Point` représentant une coordonnée (x, y) dans un plan 2D. Il illustre les concepts fondamentaux de la Programmation Orientée Objet (POO) en Java.

### Concepts Clés
- **Constructeurs :** Utilisation du constructeur par défaut et du constructeur avec paramètres (surcharge).
- **Encapsulation :** Gestion des attributs de coordonnées.
- **Méthodes d'instance :**
    - `deplacer(dx, dy)` : Modifie les coordonnées du point.
    - `afficher()` : Affiche la position actuelle.
    - `distance(Point p)` : Calcule la distance euclidienne entre deux objets `Point`.

- **Structure du Code :**
    - `Point.java` : Définition de la classe et de ses méthodes.

#### Comment exécuter
```bash
    javac Point.java
    java Point
```
```bash
    # Ou tous simplement avec :
    java Point.java
```
------------------------------------
- **Application 2** : *Classe TestPoint*
#### Description :
Ce projet implémente une classe de base représentant une coordonnée (x, y) dans un plan 2D qui est utilisee dans la creation de points `TestPoint` coordonnée (x1, y1), (x2, y2), ..., (xn, yn). En utilisant la class de base `Point.java`.
#### Comment exécuter

```bash
    javac TestPoint.java
    java TestPoint
```
```bash
    # Ou tous simplement avec :
    java TestPoint.java
```

------------------------------------
- **Application 3** : *Classe TestDivision*
    - Division (Statique vs Instance)
### Exercice : Méthodes de Classe vs Méthodes d'Instance

### Objectif :
Comparer l'utilisation des méthodes **statiques** `(méthodes de classe)` et des méthodes **d'instance** à travers une opération mathématique simple : la division.

### Points Importants :
- **Méthode d'instance :** Nécessite l'instanciation d'un objet (`new Division()`) pour être appelée.
- **Méthode statique (`static`) :** Peut être appelée directement via le `nom de la classe`. Elle est préférable ici car l'opération ne dépend pas de l'état d'un objet.
- **Gestion d'erreur :** Inclusion d'une vérification pour éviter la division par zéro.

### Conclusion de l'exercice :
La méthode **statique** est jugée meilleure dans ce contexte car elle est plus légère en mémoire et plus rapide à appeler pour une simple fonction utilitaire.

### Comment exécuter :
```bash
    javac TestDivision.java
    java TestDivision
```
```bash
    # Ou tous simplement avec :
    java TestDivision.java
```

------------------------------------
- **Application 4 :** : *Classe TestVehiculeUML*
    - Spécialisation des Vehicules (*Polymorphisme 2/3*)
### Exercice : Polymorphisme et Classes Abstraites

### Description :
Ce projet utilise un diagramme UML pour représenter une hiérarchie de véhicules. Il démontre comment une classe mère peut définir un comportement général que chaque sous-classe implémente de manière spécifique.

### Hiérarchie des Classes :
- **Vehicule (Abstraite) :** Classe de base définissant la méthode abstraite `seDeplacer()`.
- **Train / Voiture / Bateau :** Sous-classes concrètes redéfinissant le mode de déplacement.

### Concepts de Polymorphisme :
Le programme utilise un tableau de type `Vehicule[]` contenant différents objets (Train, Bateau, etc.). Lors du parcours du tableau, Java appelle automatiquement la "bonne" version de la méthode `seDeplacer()` selon l'objet réel.

### Comment exécuter :
```bash
    javac TestVehiculeUML.java
    java TestVehiculeUML
```
```bash
    # Ou tous simplement avec :
    java TestVehiculeUML.java
```

------------------------------------
- **Application 5** : *Classe TestVehiculeUML*
    - Spécialisation des Voitures (*Polymorphisme 3/3*)

### Exercice : Héritage Avancé (Voitures Électriques et Carburant)

### Description :
Étude détaillée de l'héritage en Java avec gestion des constructeurs et spécialisation des attributs.

### Fonctionnalités :
- **Classe Mère `Voiture` :** Gère les propriétés communes (nom, puissance, vitesse).
- **Héritage :** 
    - `VoitureElectrique` ajoute l'attribut `typeChargeur`.
    - `VoitureCarburant` ajoute l'attribut `typeCarburant`.
- **Utilisation de `super` :** 
    - `super(...)` dans le constructeur pour initialiser les données de la classe parente.
    - `super.afficher()` pour réutiliser le code d'affichage de base avant d'ajouter les détails spécifiques.

### Apprentissage :
Cet exercice montre comment étendre une classe existante sans réécrire le code de base, respectant ainsi le principe de réutilisabilité de la POO.

### Comment exécuter :
```bash
    javac TestVoitureConcept.java
    java TestVoitureConcept
```
```bash
    # Ou tous simplement avec :
    java TestVoitureConcept.java
```
------------------------------------

- **Application 6** : Héritage et Polymorphisme en Java( Animals )
### Description :
Ce projet est une implémentation en Java d'un diagramme de classes UML portant sur les concepts fondamentaux de la Programmation Orientée Objet (POO) : l'héritage, l'encapsulation, la surcharge et la redéfinition de méthodes (polymorphisme).

### Fonctionnalités :
- **Animal** : Classe de base contenant le nom et les méthodes de cri génériques.
- **Pangolin** : Hérite d'Animal, possède un nombre d'écailles.
- **PangolinALongueQueue** : Spécialisation du Pangolin avec une longueur de queue spécifique.
- **Canard** : Hérite d'Animal, possède une couleur de plumes.
- **Prof** : Hérite d'Animal (par extension humoristique du modèle), possède un nombre d'étudiants et une méthode unique *endormir()*.

### Apprentissage :
- **Héritage** (extends) : Extension des fonctionnalités d'une classe parente vers des classes enfants.
- **Encapsulation** : Utilisation des modificateurs de visibilité :
*protected (#)* pour le nom (accessible aux enfants).
*private (-)* pour les attributs spécifiques.
*public (+)* pour les méthodes.
- **Surcharge** (Overloading) : La méthode crier() et *getNom()* sont présentes sous plusieurs signatures dans la classe Animal.
- **Redéfinition** (Overriding) : Chaque sous-classe réimplémente crier() et toString() pour un comportement spécifique.
- **Polymorphisme** : Capacité d'utiliser un objet de type Canard ou Prof là où un Animal est attendu.

### Comment exécuter :
```bash
    javac TestAnimal.java
    java TestAnimal
```
```bash
    # Ou tous simplement avec :
    java TestAnimal.java
```