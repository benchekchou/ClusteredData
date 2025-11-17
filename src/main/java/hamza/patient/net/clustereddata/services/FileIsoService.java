package hamza.patient.net.clustereddata.services;

import hamza.patient.net.clustereddata.models.CodeIso;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

@Service
public class FileIsoService {

    private static final Logger log = LoggerFactory.getLogger(FileIsoService.class);
    private static final String CSV_PATH = "static/devises.csv";

    public List<CodeIso> loadCodeIsos() {
        List<CodeIso> codeIsos = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(
                        new ClassPathResource(CSV_PATH).getInputStream(),
                        StandardCharsets.UTF_8))) {
            
            String line;
            boolean isFirstLine = true;
            
            while ((line = reader.readLine()) != null) {
                // Skip header
                if (isFirstLine) {
                    isFirstLine = false;
                    continue;
                }
                
                // Skip empty lines
                if (line.trim().isEmpty()) {
                    continue;
                }
                
                try {
                    CodeIso codeIso = csvToCodeIso(line);
                    if (codeIso != null) {
                        codeIsos.add(codeIso);
                    }
                } catch (Exception e) {
                    log.warn("Failed to parse CSV line: {}", line, e);
                }
            }
            
            log.info("Successfully loaded {} ISO codes from {}", codeIsos.size(), CSV_PATH);
            
        } catch (IOException e) {
            log.error("Error reading CSV file: {}", CSV_PATH, e);
        }

        return codeIsos;
    }

    private CodeIso csvToCodeIso(String line) {
        if (line == null || line.trim().isEmpty()) {
            return null;
        }
        
        String[] parts = line.split(",", 4);
        
        if (parts.length < 4) {
            log.warn("Invalid CSV line format (expected 4 columns): {}", line);
            return null;
        }
        
        // Validate that all fields are non-empty
        for (String part : parts) {
            if (part == null || part.trim().isEmpty()) {
                log.warn("CSV line contains empty field: {}", line);
                return null;
            }
        }
        
        return new CodeIso(
            parts[0].trim(),
            parts[1].trim(),
            parts[2].trim(),
            parts[3].trim()
        );
    }
}
