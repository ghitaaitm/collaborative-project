package org.collaborative.report;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.*;

/**
 * Générateur de rapports financiers.
 */
public class ReportGenerator {

    /**
     * Génère un rapport HTML.
     */
    public String generateHTMLReport(String title, String content) {
        if (title == null || content == null) {
            throw new IllegalArgumentException("Paramètres invalides");
        }

        StringBuilder html = new StringBuilder();
        html.append("<!DOCTYPE html>\n");
        html.append("<html>\n");
        html.append("<head>\n");
        html.append("<meta charset=\"UTF-8\">\n");
        html.append("<title>").append(escapeHTML(title)).append("</title>\n");
        html.append("<style>\n");
        html.append("body { font-family: Arial, sans-serif; margin: 20px; }\n");
        html.append("h1 { color: #333; }\n");
        html.append("table { border-collapse: collapse; width: 100%; }\n");
        html.append("th, td { border: 1px solid #ddd; padding: 8px; text-align: left; }\n");
        html.append("th { background-color: #4CAF50; color: white; }\n");
        html.append("</style>\n");
        html.append("</head>\n");
        html.append("<body>\n");
        html.append("<h1>").append(escapeHTML(title)).append("</h1>\n");
        html.append(content).append("\n");
        html.append("</body>\n");
        html.append("</html>\n");

        return html.toString();
    }

    /**
     * Génère un rapport texte simple.
     */
    public String generateTextReport(String title, String content) {
        if (title == null || content == null) {
            throw new IllegalArgumentException("Paramètres invalides");
        }

        StringBuilder text = new StringBuilder();
        text.append("=".repeat(50)).append("\n");
        text.append(title).append("\n");
        text.append("=".repeat(50)).append("\n");
        text.append(content).append("\n");
        text.append("=".repeat(50)).append("\n");

        return text.toString();
    }

    /**
     * Sauvegarde un rapport.
     */
    public void saveReport(String filePath, String content) throws IOException {
        if (filePath == null || content == null) {
            throw new IllegalArgumentException("Paramètres invalides");
        }

        Files.write(
                Paths.get(filePath),
                content.getBytes(StandardCharsets.UTF_8)
        );
    }

    /**
     * Échappe les caractères HTML.
     */
    private String escapeHTML(String text) {
        return text.replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;")
                .replace("'", "&#39;");
    }

    /**
     * Génère un tableau HTML.
     */
    public String generateHTMLTable(List<String> headers, List<List<String>> data) {
        if (headers == null || headers.isEmpty() || data == null) {
            throw new IllegalArgumentException("Données invalides");
        }

        StringBuilder html = new StringBuilder();
        html.append("<table>\n");

        html.append("<tr>\n");
        for (String header : headers) {
            html.append("<th>").append(escapeHTML(header)).append("</th>\n");
        }
        html.append("</tr>\n");

        for (List<String> row : data) {
            html.append("<tr>\n");
            for (String cell : row) {
                html.append("<td>").append(escapeHTML(cell)).append("</td>\n");
            }
            html.append("</tr>\n");
        }

        html.append("</table>\n");

        return html.toString();
    }
}