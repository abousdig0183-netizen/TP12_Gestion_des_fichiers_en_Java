
# TP 12 : Gestion des fichiers en Java

## 1. Objectif

Ce TP a pour objectif de maîtriser les opérations de gestion des fichiers en Java :
lecture, écriture, copie, déplacement, suppression et consultation des métadonnées.

## 2. Environnement de travail

- Langage : Java
- JDK : 11 ou supérieur
- IDE : Eclipse
- API utilisées : java.io et java.nio.file

## 3. Structure du projet

```text
FileManagementTP/
│
├── src/
│   └── com/example/filemanagement/
│       └── Main.java
│
├── data/
│   ├── employees.txt
│   ├── output.txt
│   ├── report.txt
│   ├── nio_output.txt
│   ├── employees_backup.txt
│   ├── test.jpg
│   └── copy_binary.bin
│
└── README.md
```

## 4. Exercices réalisés

### Exercice 1 : Configuration du projet
Création du projet Java, du package et du dossier data.

### Exercice 2 : Lecture avec BufferedReader
Lecture d'un fichier texte avec FileReader et BufferedReader.

### Exercice 3 : Écriture avec BufferedWriter
Écriture de contenu dans un fichier texte avec FileWriter et BufferedWriter.

### Exercice 4 : Écriture avec PrintWriter
Création d'un rapport formaté avec PrintWriter et FileOutputStream.

### Exercice 5 : API Files
Lecture et écriture de fichiers avec java.nio.file.Files.

### Exercice 6 : Copie et déplacement
Utilisation de Files.copy() et Files.move().

### Exercice 7 : Suppression
Suppression de fichiers avec Files.delete() et vérification de leur existence.

### Exercice 8 : Lecture binaire
Lecture d'un fichier binaire avec BufferedInputStream.

### Exercice 9 : Écriture binaire
Écriture des données binaires avec BufferedOutputStream.

### Exercice 10 : Métadonnées
Récupération des informations d'un fichier avec BasicFileAttributes.

## 5. Concepts utilisés

- FileReader et FileWriter
- BufferedReader et BufferedWriter
- PrintWriter
- FileInputStream et FileOutputStream
- BufferedInputStream et BufferedOutputStream
- Files et Paths
- try-with-resources
- Gestion des exceptions avec IOException
- BasicFileAttributes

## 6. Conclusion

Ce TP m'a permis de découvrir et de pratiquer les différentes opérations
de gestion des fichiers en Java, en utilisant les flux classiques et
l'API moderne java.nio.file.
