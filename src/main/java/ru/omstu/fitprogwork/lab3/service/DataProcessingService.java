package ru.omstu.fitprogwork.lab3.service;

import ru.omstu.fitprogwork.lab3.dto.ExtractRequest;
import org.springframework.stereotype.Service;
import java.util.Map;

@Service
public class DataProcessingService {

    // Ключами будут слова "json", "xml", "yaml", а значениями - сами классы
    private final Map<String, DataExtractorService> extractors;


    public DataProcessingService(Map<String, DataExtractorService> extractors) {
        this.extractors = extractors;
    }

    public String process(ExtractRequest request) throws Exception {
        DataExtractorService extractor = extractors.get(request.getType().toLowerCase());
        
        if (extractor == null) {
            throw new Exception("Неподдерживаемый тип: " + request.getType());
        }
        
        return extractor.extract(request.getData(), request.getPath());
    }
}
