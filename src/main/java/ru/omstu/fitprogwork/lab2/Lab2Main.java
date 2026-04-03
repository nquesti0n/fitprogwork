package ru.omstu.fitprogwork.lab2;

public class Lab2Main {
    public static void main(String[] args) {
        try {
            // Тест 1: JSON
            String jsonFile = "data.json";
            DataExtractor jsonExtractor = ExtractorFactory.getExtractor(jsonFile);
            
            System.out.println("--- Проверка JSON ---");
            System.out.println("Имя: " + jsonExtractor.extractValue(jsonFile, "/name"));
            System.out.println("Сестра: " + jsonExtractor.extractValue(jsonFile, "/relation/[1]/name"));

            // Тест 2: XML
            String xmlFile = "data.xml";
            DataExtractor xmlExtractor = ExtractorFactory.getExtractor(xmlFile);
            
            System.out.println("\n--- Проверка XML ---");
            System.out.println("Имя: " + xmlExtractor.extractValue(xmlFile, "/name"));
            System.out.println("Сестра: " + xmlExtractor.extractValue(xmlFile, "/relation/[1]/name"));

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
