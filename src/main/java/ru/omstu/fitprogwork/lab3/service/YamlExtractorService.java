package ru.omstu.fitprogwork.lab3.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.dataformat.yaml.YAMLMapper;
import org.springframework.stereotype.Component;

@Component("yaml") 
public class YamlExtractorService implements DataExtractorService {
    @Override
    public String extract(String data, String path) throws Exception {
        YAMLMapper mapper = new YAMLMapper();
        JsonNode rootNode = mapper.readTree(data);
        String cleanPath = path.replace("[", "").replace("]", "");
        JsonNode targetNode = rootNode.at(cleanPath);
        if (targetNode.isMissingNode()) throw new Exception("Путь не найден");
        return targetNode.asText();
    }
}
