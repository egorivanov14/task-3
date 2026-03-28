package com.innowise.task.entity;

import java.util.UUID;

public class User {
  private final UUID id;
  private final String userName;

  public User(String userName) {
    id = UUID.randomUUID();
    this.userName = userName;
  }
}