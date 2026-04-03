package com.innowise.task.service;

import com.innowise.task.entity.OperationType;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

public class InternetServer {
  private static final Logger logger = LoggerFactory.getLogger(InternetServer.class);
  private final AtomicInteger warehouse;
  private final Semaphore semaphore;

  private static class Holder {
    private static final InternetServer internetServer = new InternetServer();
  }

  private InternetServer() {
    warehouse = new AtomicInteger(0);
    semaphore = new Semaphore(3);
  }

  public static InternetServer getInternetServer() {
    return Holder.internetServer;
  }

  public void connect(OperationType operation) {
    try {
      semaphore.acquire();
    } catch (InterruptedException e) {
      logger.error("{}: failed to connect.", Thread.currentThread().getName());
      return;
    }

    logger.info("{}: successful connection.", Thread.currentThread().getName());
    switch (operation) {
      case DOWNLOAD -> warehouse.decrementAndGet();
      case UPLOAD -> warehouse.incrementAndGet();
    }
    try {
      TimeUnit.SECONDS.sleep(3);
    } catch (InterruptedException e) {
      logger.error("{}: failed operation.", Thread.currentThread().getName());
    } finally {
      semaphore.release();
    }
  }
}