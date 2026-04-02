package com.innowise.task.parser;

import com.innowise.task.entity.User;

public interface CustomFileParser {
  User parseToUser(String line);
}