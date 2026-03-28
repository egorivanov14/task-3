package com.innowise.task.reader;

import com.innowise.task.exception.CustomFileReaderException;

import java.nio.file.Path;
import java.util.List;

public interface CustomFileReader {
  List<String> readAllFromFile(Path path) throws CustomFileReaderException;
}