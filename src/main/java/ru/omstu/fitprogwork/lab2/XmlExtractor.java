package ru.omstu.fitprogwork.lab2;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.dataformat.xml.XmlMapper;
import java.io.InputStream;

public class XmlExtractor implements DataExtractor {
    @Override
    public String extractValue(String fileName, String fieldPath) throws Exception {
        XmlMapper mapper = new XmlMapper(); // Инструмент для чтения XML
        
        InputStream inputStream = getClass().getClassLoader().getResourceAsStream(fileName);
        JsonNode rootNode = mapper.readTree(inputStream);
        
        String jacksonPath = fieldPath.replace("[", "").replace("]", "");
        
        JsonNode targetNode = rootNode.at(jacksonPath);
        return targetNode.asText();
    }
}
