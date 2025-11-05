package com.ecommerce.qa.utils;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.io.IOException;

public class JsonDataReader {

    private static JsonNode readJsonFile(String filePath) throws IOException {
        ObjectMapper objectMapper = new ObjectMapper();
        return objectMapper.readTree(new File(filePath));
    }

    public static JsonNode getTestData(String fileName) throws IOException {
        String filePath = System.getProperty("user.dir") + File.separator + "resources" + File.separator + fileName;
        return readJsonFile(filePath);
    }

    public static JsonNode getTestData(String fileName, String nodeName) throws IOException {
        String filePath = System.getProperty("user.dir") + File.separator + "resources" + File.separator + fileName;
        JsonNode rootNode = readJsonFile(filePath);
        return rootNode.get(nodeName);
    }
}