# 🧠 Traitement d'Images avec Java 2D

**Projet académique – Vision Artificielle**  
Préparé par **AMINE BELKESSA** et **Salim MABED**  
Encadré par **M. Soualah**

---

## 🎯 Objectif du Projet
Ce projet a pour objectif d’explorer les bases du **traitement d’images numériques en Java** à l’aide de la bibliothèque **Java 2D**.  
Les opérations principales incluent :
- Le chargement et l’affichage d’images,
- L’application de filtres (moyen, gaussien, Sobel),
- La comparaison entre deux images,
- La mise en place d’une interface graphique interactive.

---

## 🧩 Structure du Projet

```
TraitementImages/
│
├── src/
│   ├── GaussianFilter.java
│   ├── ImageComparator.java
│   ├── ImageDisplayer.java
│   ├── ImageFilter.java
│   ├── ImageLoader.java
│   ├── ImageProcessor.java
│   ├── ImageViewer.java
│   ├── SobelFilter.java
│   └── UserInterface.java
│
├── image/        # Contient les images d’entrée/sortie
├── bin/          # Dossier de compilation
└── .project / .classpath
```

---

## ⚙️ Fonctionnalités Principales

| Classe | Objectif | Description |
|--------|-----------|-------------|
| `ImageLoader` | Chargement d’image | Lit une image via `ImageIO` et retourne un `BufferedImage`. |
| `ImageViewer` | Visualisation | Affiche une image dans une fenêtre Swing. |
| `ImageDisplayer` | Comparaison | Permet de visualiser et comparer deux images. |
| `ImageComparator` | Évaluation | Compare deux images pixel par pixel et calcule un pourcentage de différence. |
| `ImageFilter` | Filtre moyen | Applique un lissage 3x3 sur l’image. |
| `GaussianFilter` | Filtre gaussien | Applique un lissage basé sur une matrice gaussienne 5x5. |
| `SobelFilter` | Détection de contours | Détecte les contours horizontaux et verticaux d’une image. |
| `ImageProcessor` | Coordination | Gère le chargement, la comparaison et l’application des filtres. |
| `UserInterface` | Interface utilisateur | Interface Swing avec boutons pour charger une image et appliquer les filtres. |

---

## 🧪 Exécution du Projet

### 1️⃣ Compilation
Depuis la racine du projet :
```bash
javac -d bin src/traitementimage/*.java
```

### 2️⃣ Lancement
```bash
java -cp bin traitementimage.UserInterface
```

L’application s’ouvrira avec une **interface graphique Swing** où tu peux :
- Charger une image,
- Appliquer un **filtre moyen**, **gaussien**, ou **Sobel**,
- Observer les résultats en temps réel.

---

## 🖼️ Exemple de Résultats

| Filtre | Effet |
|--------|-------|
| Filtre Moyen | Réduction du bruit et lissage global |
| Filtre Gaussien | Lissage progressif et atténuation douce |
| Filtre Sobel | Détection des contours |

---

## 🔮 Perspectives
- Ajout d’un filtre de **médiane** pour la réduction du bruit impulsionnel.  
- Intégration de la **binarisation automatique** (seuil d’Otsu).  
- Exportation automatique des résultats dans un dossier dédié.  

---

## 📚 Technologies
- **Langage :** Java  
- **Librairies :** Java 2D, Swing, ImageIO  
- **IDE conseillé :** Eclipse ou IntelliJ IDEA  

---

## 👨‍💻 Auteurs
- **AMINE BELKESSA**  
- **Salim MABED**

Université : *Faculté du Génie Électrique et Informatique – Département Informatique*  
Encadré par *M. Soualah*
