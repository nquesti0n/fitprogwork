package ru.omstu.fitprogwork.lab2;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.InputStream;

public class JsonExtractor implements DataExtractor {
    @Override
    public String extractValue(String fileName, String fieldPath) throws Exception {
        ObjectMapper mapper = new ObjectMapper(); 
        
        // Читаем файл из папки resources
        InputStream inputStream = getClass().getClassLoader().getResourceAsStream(fileName);
        JsonNode rootNode = mapper.readTree(inputStream); // Превращаем файл в дерево
        
        String jacksonPath = fieldPath.replace("[", "").replace("]", "");
        
        // Ищем узел по пути и возвращаем текст
        JsonNode targetNode = rootNode.at(jacksonPath);
        return targetNode.asText();
    }
}
