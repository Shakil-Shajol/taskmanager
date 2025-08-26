package com.taskmanager.util;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

import com.google.gson.*;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.time.LocalDateTime;
import java.util.List;

import com.taskmanager.model.Task;

public class JsonUtil {
  private static final Gson gson = new GsonBuilder()
      .registerTypeAdapter(LocalDateTime.class,
          (JsonSerializer<LocalDateTime>) (src, typeOfSrc, context) -> new JsonPrimitive(src.toString()))
      .registerTypeAdapter(LocalDateTime.class,
          (JsonDeserializer<LocalDateTime>) (json, type, context) -> LocalDateTime.parse(json.getAsString()))
      .setPrettyPrinting()
      .create();

  public static List<Task> readTasksFromFile(String filename) throws IOException {
    File file = new File(filename);
    if (!file.exists()) {
      return new java.util.ArrayList<>();
    }

    try (FileReader reader = new FileReader(file)) {
      Type listType = new TypeToken<List<Task>>() {
      }.getType();
      return gson.fromJson(reader, listType);
    }
  }

  public static void writeTasksToFile(List<Task> tasks, String filename) throws IOException {
    File file = new File(filename);
    file.getParentFile().mkdirs(); // Create directories if needed

    try (FileWriter writer = new FileWriter(file)) {
      gson.toJson(tasks, writer);
    }
  }
}
