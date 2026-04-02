package com.innowise.task.exception;

public class CustomThreadException extends Exception {
  public CustomThreadException(String message) {
    super(message);
  }

  public CustomThreadException(String message, Throwable cause) {
    super(message, cause);
  }
}