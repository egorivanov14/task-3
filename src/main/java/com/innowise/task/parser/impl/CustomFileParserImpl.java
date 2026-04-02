package com.innowise.task.parser.impl;

import com.innowise.task.entity.OperationType;
import com.innowise.task.entity.User;
import com.innowise.task.parser.CustomFileParser;

public class CustomFileParserImpl implements CustomFileParser {
  @Override
  public User parseToUser(String line) {
    OperationType operationType = OperationType.valueOf(line);
    return new User(operationType);
  }
}