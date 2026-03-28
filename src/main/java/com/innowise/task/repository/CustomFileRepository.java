package com.innowise.task.repository;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

public class CustomFileRepository {
  private static CustomFileRepository repository;
  private final Map<UUID, List<String>> content;

  private CustomFileRepository() {
    content = new HashMap<>();
  }

  public static CustomFileRepository getRepository() {
    if (repository == null) {
      repository = new CustomFileRepository();
    }
    return repository;
  }
}