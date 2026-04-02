package com.innowise.task;

import com.innowise.task.exception.CustomFileReaderException;
import com.innowise.task.parser.CustomFileParser;
import com.innowise.task.parser.impl.CustomFileParserImpl;
import com.innowise.task.reader.CustomFileReader;
import com.innowise.task.reader.impl.CustomFileReaderImpl;
import com.innowise.task.service.ConnectionService;
import com.innowise.task.warehouse.FileWarehouse;

import java.nio.file.Path;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class Main {
  public static void main(String[] args) throws CustomFileReaderException, ExecutionException, InterruptedException {
    ExecutorService executorService = Executors.newFixedThreadPool(3);

    CustomFileReader reader = new CustomFileReaderImpl();
    List<String> fileContent = reader.readAllFromFile(Path.of("data/input"));

    CustomFileParser parser = new CustomFileParserImpl();
    List<ConnectionService> connections = fileContent.stream()
            .map(parser::parseToUser)
            .map(ConnectionService::new)
            .toList();

    List<Future<String>> futures = connections.stream()
            .map(executorService::submit)
            .toList();

    for (Future<String> future : futures) {
      String result = future.get();
      System.out.println(result);
    }

    FileWarehouse warehouse = FileWarehouse.getFileWarehouse();
    System.out.println(warehouse.getRemainder());
    executorService.shutdown();
  }
}