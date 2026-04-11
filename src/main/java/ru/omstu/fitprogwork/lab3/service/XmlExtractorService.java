package ru.omstu.fitprogwork.lab3.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.dataformat.xml.XmlMapper;
import org.springframework.stereotype.Component;

@Component("xml") 
public class XmlExtractorService implements DataExtractorService {
    @Override
    public String extract(String data, String path) throws Exception {
        XmlMapper mapper = new XmlMapper();
        JsonNode rootNode = mapper.readTree(data);
        String cleanPath = path.replace("[", "").replace("]", "");
        JsonNode targetNode = rootNode.at(cleanPath);
        if (targetNode.isMissingNode()) throw new Exception("Путь не найден");
        return targetNode.asText();
    }
}
