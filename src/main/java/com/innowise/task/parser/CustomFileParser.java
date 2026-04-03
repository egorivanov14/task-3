package com.innowise.task.parser;

import com.innowise.task.entity.Connection;

public interface CustomFileParser {
  Connection parseToUser(String line);
}