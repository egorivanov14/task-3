package com.innowise.task.parser.impl;

import com.innowise.task.entity.OperationType;
import com.innowise.task.entity.Connection;
import com.innowise.task.parser.CustomFileParser;

public class CustomFileParserImpl implements CustomFileParser {
  @Override
  public Connection parseToUser(String line) {
    OperationType operationType = OperationType.valueOf(line);
    return new Connection(operationType);
  }
}