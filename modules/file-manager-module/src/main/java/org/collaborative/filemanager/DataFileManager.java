package org.collaborative.filemanager;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.*;

/**
 * Gestionnaire de fichiers de données financières.
 */
public class DataFileManager {

    /**
     * Lit un fichier de données CSV.
     */
    public List<String> readCSVFile(String filePath) throws IOException {
        if (filePath == null || filePath.trim().isEmpty()) {
            throw new IllegalArgumentException("Chemin invalide");
        }

        List<String> lines = Files.readAllLines(
                Paths.get(filePath),
                StandardCharsets.UTF_8
        );

        if (lines.isEmpty()) {
            throw new IOException("Fichier vide");
        }

        return lines;
    }

    /**
     * Exporte les données au format CSV.
     */
    public void writeCSVFile(String filePath, List<String> headers, List<List<String>> data) throws IOException {
        if (filePath == null || headers == null || data == null) {
            throw new IllegalArgumentException("Paramètres invalides");
        }

        StringBuilder content = new StringBuilder();

        content.append(String.join(";", headers)).append("\n");

        for (List<String> row : data) {
            content.append(String.join(";", row)).append("\n");
        }

        Files.write(
                Paths.get(filePath),
                content.toString().getBytes(StandardCharsets.UTF_8)
        );
    }

    /**
     * Parse une ligne CSV.
     */
    public String[] parseCSVLine(String line) {
        if (line == null || line.trim().isEmpty()) {
            throw new IllegalArgumentException("Ligne invalide");
        }

        return line.split(";");
    }

    /**
     * Valide un fichier CSV.
     */
    public boolean validateCSVFile(String filePath, int expectedColumns) throws IOException {
        List<String> lines = readCSVFile(filePath);

        for (String line : lines) {
            String[] parts = parseCSVLine(line);
            if (parts.length != expectedColumns) {
                return false;
            }
        }

        return true;
    }
}