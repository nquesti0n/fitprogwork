package ru.omstu.fitprogwork.lab2;

public class ExtractorFactory {
    public static DataExtractor getExtractor(String fileName) {
        if (fileName.endsWith(".json")) {
            return new JsonExtractor();
        } else if (fileName.endsWith(".xml")) {
            return new XmlExtractor();
        } else {
            throw new IllegalArgumentException("Неизвестный формат файла: " + fileName);
        }
    }
}
