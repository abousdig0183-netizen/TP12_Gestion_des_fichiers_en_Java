
package com.example.filemanagement;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.FileOutputStream;
import java.io.FileInputStream;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.nio.file.NoSuchFileException;
import java.nio.charset.StandardCharsets;

import java.nio.file.attribute.BasicFileAttributes;

public class Main {

    // EXERCICE 2 : Lecture avec FileReader et BufferedReader
    public static void readFileWithBufferedReader(String filePath) {

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {

            String line;

            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }

        } catch (IOException e) {
            System.err.println("Erreur lors de la lecture du fichier : "
                    + e.getMessage());
        }
    }

    // EXERCICE 3 : Ecriture avec FileWriter et BufferedWriter
    public static void writeFileWithBufferedWriter(
            String filePath, String content) {

        try (BufferedWriter bw =
                new BufferedWriter(new FileWriter(filePath))) {

            bw.write(content);
            bw.newLine();
            bw.write("Ligne ajoutee avec succes.");

            System.out.println("Ecriture avec BufferedWriter reussie.");

        } catch (IOException e) {
            System.err.println("Erreur lors de l'ecriture du fichier : "
                    + e.getMessage());
        }
    }

    // EXERCICE 4 : Ecriture avec PrintWriter
    public static void writeWithPrintWriter(String filePath) {

        try (PrintWriter pw =
                new PrintWriter(new FileOutputStream(filePath))) {

            pw.println("=== Rapport des employes ===");

            pw.printf("Nom: %s, Age: %d, Poste: %s%n",
                    "Alice", 25, "Engineer");

            pw.printf("Nom: %s, Age: %d, Poste: %s%n",
                    "Bob", 30, "Manager");

            pw.println("Fin du rapport.");

            if (pw.checkError()) {
                System.err.println("Erreur pendant l'ecriture.");
            } else {
                System.out.println("Rapport cree avec succes.");
            }

        } catch (IOException e) {
            System.err.println("Erreur lors de l'ecriture : "
                    + e.getMessage());
        }
    }

    // EXERCICE 5 : Lecture avec l'API Files
    public static void readWithFilesApi(String filePath) {

        Path path = Paths.get(filePath);

        try {

            java.util.List<String> lines =
                    Files.readAllLines(path, StandardCharsets.UTF_8);

            for (String line : lines) {
                System.out.println(line);
            }

        } catch (IOException e) {
            System.err.println("Erreur de lecture : " + e.getMessage());
        }
    }

    // EXERCICE 5 : Ecriture avec l'API Files
    public static void writeWithFilesApi(
            String filePath, String content) {

        Path path = Paths.get(filePath);

        try {

            Files.write(path, content.getBytes(StandardCharsets.UTF_8));

            System.out.println("Fichier ecrit avec Files API.");

        } catch (IOException e) {
            System.err.println("Erreur d'ecriture : " + e.getMessage());
        }
    }

    // EXERCICE 6 : Copier un fichier
    public static void copyFile(String source, String destination) {

        Path sourcePath = Paths.get(source);
        Path destinationPath = Paths.get(destination);

        try {

            Files.copy(sourcePath, destinationPath,
                    StandardCopyOption.REPLACE_EXISTING);

            System.out.println("Copie effectuee avec succes.");

        } catch (IOException e) {
            System.err.println("Erreur de copie : " + e.getMessage());
        }
    }

    // EXERCICE 6 : Deplacer un fichier
    public static void moveFile(String source, String destination) {

        Path sourcePath = Paths.get(source);
        Path destinationPath = Paths.get(destination);

        try {

            Files.move(sourcePath, destinationPath,
                    StandardCopyOption.REPLACE_EXISTING);

            System.out.println("Deplacement effectue avec succes.");

        } catch (IOException e) {
            System.err.println("Erreur de deplacement : " + e.getMessage());
        }
    }

    // EXERCICE 7 : Supprimer un fichier
    public static void deleteFile(String filePath) {

        Path path = Paths.get(filePath);

        try {

            if (Files.exists(path)) {

                Files.delete(path);
                System.out.println("Fichier supprime avec succes.");

            } else {

                System.out.println("Le fichier n'existe pas.");

            }

        } catch (NoSuchFileException e) {

            System.err.println("Fichier introuvable.");

        } catch (IOException e) {

            System.err.println("Erreur de suppression : " + e.getMessage());

        }
    }

    // EXERCICE 8 : Lecture d'un fichier binaire
    public static void readBinaryFile(String filePath) {

        try (BufferedInputStream bis =
                new BufferedInputStream(new FileInputStream(filePath))) {

            byte[] buffer = new byte[1024];

            int bytesRead;
            long totalBytes = 0;

            while ((bytesRead = bis.read(buffer)) != -1) {
                totalBytes += bytesRead;
            }

            System.out.println("Taille du fichier binaire : "
                    + totalBytes + " octets.");

        } catch (IOException e) {
            System.err.println("Erreur de lecture binaire : "
                    + e.getMessage());
        }
    }

    // EXERCICE 9 : Ecriture d'un fichier binaire
    public static void writeBinaryFile(String filePath, byte[] data) {

        try (BufferedOutputStream bos =
                new BufferedOutputStream(new FileOutputStream(filePath))) {

            bos.write(data);
            bos.flush();

            System.out.println("Fichier binaire cree avec succes.");
            System.out.println("Taille ecrite : " + data.length + " octets.");

        } catch (IOException e) {
            System.err.println("Erreur d'ecriture binaire : "
                    + e.getMessage());
        }
    }

    // EXERCICE 10 : Informations sur un fichier
    public static void getFileMetadata(String filePath) {

        Path path = Paths.get(filePath);

        try {

            BasicFileAttributes attributes =
                    Files.readAttributes(path, BasicFileAttributes.class);

            System.out.println("===== METADONNEES DU FICHIER =====");

            System.out.println("Chemin : " + path);
            System.out.println("Taille : "
                    + attributes.size() + " octets");

            System.out.println("Derniere modification : "
                    + attributes.lastModifiedTime());

            System.out.println("Est un dossier : "
                    + attributes.isDirectory());

            System.out.println("Est un fichier normal : "
                    + attributes.isRegularFile());

        } catch (IOException e) {

            System.err.println("Erreur de lecture des metadonnees : "
                    + e.getMessage());

        }
    }

    // METHODE PRINCIPALE
    public static void main(String[] args) {

        System.out.println("TP 12 : Gestion des fichiers en Java");
        System.out.println("====================================");

        // EXERCICE 2
        System.out.println("\n===== EXERCICE 2 : BUFFEREDREADER =====");
        readFileWithBufferedReader("data/employees.txt");

        // EXERCICE 3
        System.out.println("\n===== EXERCICE 3 : BUFFEREDWRITER =====");
        writeFileWithBufferedWriter(
                "data/output.txt",
                "Bienvenue dans le TP 12 !"
        );

        // EXERCICE 4
        System.out.println("\n===== EXERCICE 4 : PRINTWRITER =====");
        writeWithPrintWriter("data/report.txt");

        // EXERCICE 5 : Lecture
        System.out.println("\n===== EXERCICE 5 : FILES READ =====");
        readWithFilesApi("data/employees.txt");

        // EXERCICE 5 : Ecriture
        System.out.println("\n===== EXERCICE 5 : FILES WRITE =====");
        writeWithFilesApi(
                "data/nio_output.txt",
                "Premiere ligne avec Files API.\nDeuxieme ligne."
        );

        // EXERCICE 6 : Copie
        System.out.println("\n===== EXERCICE 6 : COPY =====");
        copyFile(
                "data/employees.txt",
                "data/employees_backup.txt"
        );

        // EXERCICE 6 : Deplacement
        System.out.println("\n===== EXERCICE 6 : MOVE =====");
        moveFile(
                "data/nio_output.txt",
                "data/moved_output.txt"
        );

        // EXERCICE 7 : Suppression
        System.out.println("\n===== EXERCICE 7 : DELETE =====");
        deleteFile("data/moved_output.txt");

        // Test d'un fichier inexistant
        deleteFile("data/inexistant.txt");

        // EXERCICE 8 : Lecture binaire
        System.out.println("\n===== EXERCICE 8 : BINARY READ =====");
        readBinaryFile("data/test.jpg");

        // EXERCICE 9 : Ecriture binaire
        System.out.println("\n===== EXERCICE 9 : BINARY WRITE =====");

        try {

            byte[] imageData =
                    Files.readAllBytes(Paths.get("data/test.jpg"));

            writeBinaryFile("data/copy_binary.bin", imageData);

        } catch (IOException e) {

            System.err.println("Impossible de copier le fichier binaire : "
                    + e.getMessage());

        }

        // EXERCICE 10 : Metadonnees
        System.out.println("\n===== EXERCICE 10 : METADATA =====");
        getFileMetadata("data/employees.txt");

        System.out.println("\n===== FIN DU TP 12 =====");
    }
}
