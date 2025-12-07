package org.collaborative.report;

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

@DisplayName("Tests du Générateur de Rapports")
public class ReportGeneratorTest {

    private ReportGenerator generator;

    @TempDir
    Path tempDir;

    @BeforeEach
    public void setUp() {
        generator = new ReportGenerator();
    }

    @Test
    @DisplayName("Générer rapport HTML valide")
    public void testGenerateHTMLReport() {
        String html = generator.generateHTMLReport("Rapport Financier", "<p>Contenu</p>");

        assertTrue(html.contains("<!DOCTYPE html>"));
        assertTrue(html.contains("Rapport Financier"));
        assertTrue(html.contains("<p>Contenu</p>"));
    }

    @Test
    @DisplayName("HTML avec caractères spéciaux")
    public void testGenerateHTMLReport_SpecialChars() {
        String html = generator.generateHTMLReport("Test <>&", "Content & data");

        assertTrue(html.contains("&lt;"));
        assertTrue(html.contains("&amp;"));
    }

    @Test
    @DisplayName("Titre null")
    public void testGenerateHTMLReport_NullTitle() {
        assertThrows(IllegalArgumentException.class, () -> {
            generator.generateHTMLReport(null, "Contenu");
        });
    }

    @Test
    @DisplayName("Générer rapport texte")
    public void testGenerateTextReport() {
        String text = generator.generateTextReport("Titre", "Contenu");

        assertTrue(text.contains("Titre"));
        assertTrue(text.contains("Contenu"));
    }

    @Test
    @DisplayName("Sauvegarder un rapport")
    public void testSaveReport() throws IOException {
        Path reportFile = tempDir.resolve("report.html");
        String content = "<h1>Rapport</h1>";

        generator.saveReport(reportFile.toString(), content);

        assertTrue(Files.exists(reportFile));
        String saved = Files.readString(reportFile);
        assertEquals(content, saved);
    }

    @Test
    @DisplayName("Générer tableau HTML")
    public void testGenerateHTMLTable() {
        List<String> headers = Arrays.asList("Nom", "Montant");
        List<List<String>> data = Arrays.asList(
                Arrays.asList("Alice", "100"),
                Arrays.asList("Bob", "200")
        );

        String html = generator.generateHTMLTable(headers, data);

        assertTrue(html.contains("<table>"));
        assertTrue(html.contains("<th>Nom</th>"));
        assertTrue(html.contains("<td>Alice</td>"));
    }
}