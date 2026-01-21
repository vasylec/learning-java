package com.example.service;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;

import com.example.model.LearningResource;

public class ResourceLoader {

    public static ObservableList<LearningResource> loadResourcesJSON(){
        ObservableList<LearningResource> list = FXCollections.observableArrayList();
        JSONParser parser = new JSONParser();

        try (InputStream is = ResourceLoader.class.getResourceAsStream("/data/resources.json");
            BufferedReader br = new BufferedReader(new InputStreamReader(is))) {

            Object obj = parser.parse(br);
            JSONArray array = (JSONArray) obj;

            for (Object o : array) {
                JSONObject item = (JSONObject) o;

                String titlu = (String) item.get("titlu");
                String tip = (String) item.get("tip");
                String level = (String) item.get("level");
                String link = (String) item.get("link");


                list.add(new LearningResource(titlu, tip, level, link));
                System.out.println(titlu + " | " + tip + " | " + level + " | " + link);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }


        return list;
    }

    public static ObservableList<LearningResource> loadResourcesCSV() {
        ObservableList<LearningResource> list = FXCollections.observableArrayList();

        try (InputStream is = ResourceLoader.class.getResourceAsStream("/data/resources.csv");
            BufferedReader br = new BufferedReader(new InputStreamReader(is))) {

            String line;
            boolean firstLine = true;
            while ((line = br.readLine()) != null) {
                if (firstLine) { // sar peste antet
                    firstLine = false;
                    continue;
                }
                String[] parts = line.split(",");
                if (parts.length == 4) {
                    LearningResource lr = new LearningResource(
                            parts[0].trim(),
                            parts[1].trim(),
                            parts[2].trim(),
                            parts[3].trim()
                    );
                    list.add(lr);
                }
            }
        } catch (IOException | NullPointerException e) {
            e.printStackTrace();
        }
        return list;
    }
}
