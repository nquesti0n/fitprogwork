package ru.omstu.fitprogwork.lab3.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Component;

@Component("json")
public class JsonExtractorService implements DataExtractorService {
    @Override
    public String extract(String data, String path) throws Exception {
        ObjectMapper mapper = new ObjectMapper();
        JsonNode rootNode = mapper.readTree(data); // Читаем из строки
        String cleanPath = path.replace("[", "").replace("]", "");
        JsonNode targetNode = rootNode.at(cleanPath);
        if (targetNode.isMissingNode()) throw new Exception("Путь не найден");
        return targetNode.asText();
    }
}
