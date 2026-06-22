package com.nag.utils;

import org.json.JSONArray;
import org.json.JSONObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public class JsonUtil {

    private static final Logger log = LoggerFactory.getLogger(JsonUtil.class);

    public static JSONArray getTestData(String filePath) {
        try {
            String content = Files.readString(Paths.get(filePath));
            JSONObject jsonObject = new JSONObject(content);

            return jsonObject.getJSONArray("products");
        }
        catch (IOException e) {
            log.error("An error occurred: {}", e.getMessage());
            throw new RuntimeException(e);
        }
    }
}

