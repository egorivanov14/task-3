package com.innowise.task.service;

import com.innowise.task.entity.OperationType;
import com.innowise.task.entity.User;
import com.innowise.task.exception.CustomThreadException;

import java.util.concurrent.Callable;

public class ConnectionService implements Callable<String> {
  private final User user;
  private final InternetServer server = InternetServer.getInternetServer();

  public ConnectionService(User user) {
    this.user = user;
  }

  @Override
  public String call() throws CustomThreadException {
    OperationType operationType = user.getOperationType();
    String result;
    try{
      switch (operationType){
        case UPLOAD -> server.upload();
        case DOWNLOAD -> server.download();
      }
      result = Thread.currentThread().getName() + " : success.";
    }catch (CustomThreadException e){
      result = Thread.currentThread().getName() + " : invalid. " + e;
    }
    return (result);
  }
}