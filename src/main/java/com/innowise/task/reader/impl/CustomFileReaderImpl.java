package com.innowise.task.reader.impl;

import com.innowise.task.exception.CustomFileReaderException;
import com.innowise.task.reader.CustomFileReader;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class CustomFileReaderImpl implements CustomFileReader {
  @Override
  public List<String> readAllFromFile(Path path) throws CustomFileReaderException {
    List<String> content;
    try {
      content = Files.readAllLines(path);
    } catch (IOException e) {
      throw new CustomFileReaderException("Failed to read file.", e);
    }
    return content;
  }
}