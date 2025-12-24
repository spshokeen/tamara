package utils;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.InputStream;

public final class JsonDataReader {
    private static final ObjectMapper MAPPER = new ObjectMapper();


    public static JsonNode read(String resourcePath) {
        try (InputStream is = JsonDataReader.class.getClassLoader().getResourceAsStream(resourcePath)) {
            if (is == null) throw new RuntimeException("JSON not found: " + resourcePath);
            return MAPPER.readTree(is);
        } catch (Exception e) {
            throw new RuntimeException("Failed reading JSON: " + resourcePath, e);
        }
    }
}