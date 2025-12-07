package org.collaborative.filemanager;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.io.TempDir;
import static org.junit.jupiter.api.Assertions.*;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.List;

@DisplayName("Tests du Gestionnaire de Fichiers")
public class DataFileManagerTest {

    private DataFileManager fileManager;

    @TempDir
    Path tempDir;

    @BeforeEach
    public void setUp() {
        fileManager = new DataFileManager();
    }

    @Test
    @DisplayName("Lire fichier CSV valide")
    public void testReadCSVFile_Valid() throws IOException {
        Path csvFile = tempDir.resolve("data.csv");
        Files.write(csvFile, "nom;montant;date\nAlice;100;2025-01-01\n".getBytes());

        List<String> lines = fileManager.readCSVFile(csvFile.toString());

        assertEquals(2, lines.size());
    }

    @Test
    @DisplayName("Lire fichier CSV vide")
    public void testReadCSVFile_Empty() throws IOException {
        Path csvFile = tempDir.resolve("empty.csv");
        Files.createFile(csvFile);

        assertThrows(IOException.class, () -> {
            fileManager.readCSVFile(csvFile.toString());
        });
    }

    @Test
    @DisplayName("Chemin null")
    public void testReadCSVFile_NullPath() {
        assertThrows(IllegalArgumentException.class, () -> {
            fileManager.readCSVFile(null);
        });
    }

    @Test
    @DisplayName("Écrire fichier CSV")
    public void testWriteCSVFile() throws IOException {
        Path csvFile = tempDir.resolve("output.csv");
        List<String> headers = Arrays.asList("nom", "montant");
        List<List<String>> data = Arrays.asList(
                Arrays.asList("Alice", "100"),
                Arrays.asList("Bob", "200")
        );

        fileManager.writeCSVFile(csvFile.toString(), headers, data);

        assertTrue(Files.exists(csvFile));
        List<String> lines = Files.readAllLines(csvFile);
        assertEquals(3, lines.size());
    }

    @Test
    @DisplayName("Parser ligne CSV")
    public void testParseCSVLine() {
        String[] parts = fileManager.parseCSVLine("nom;montant;date");
        assertEquals(3, parts.length);
        assertEquals("nom", parts[0]);
    }

    @Test
    @DisplayName("Valider CSV avec bonnes colonnes")
    public void testValidateCSVFile_Valid() throws IOException {
        Path csvFile = tempDir.resolve("valid.csv");
        Files.write(csvFile, "nom;montant\nAlice;100\nBob;200\n".getBytes());

        boolean isValid = fileManager.validateCSVFile(csvFile.toString(), 2);
        assertTrue(isValid);
    }
}