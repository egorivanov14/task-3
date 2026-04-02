package com.innowise.task.service;

import com.innowise.task.exception.CustomThreadException;
import com.innowise.task.warehouse.FileWarehouse;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

import static com.innowise.task.warehouse.FileWarehouse.getFileWarehouse;

public class InternetServer {
  private final Lock lock;
  private final FileWarehouse warehouse;

  private static class Holder {
    private static final InternetServer internetServer = new InternetServer();
  }

  private InternetServer(){
    lock  = new ReentrantLock(true);
    warehouse = getFileWarehouse();
  }

  public static InternetServer getInternetServer(){
    return Holder.internetServer;
  }

  public void download() throws CustomThreadException {
    System.out.println(Thread.currentThread().getName() + " : start of downloading.");
    lock.lock();
    try {
      warehouse.removeFile();
    } finally {
      lock.unlock();
    }
    try {
      TimeUnit.SECONDS.sleep(3);
    } catch (InterruptedException e) {
      throw new CustomThreadException(Thread.currentThread().getName() + " : failed to download the file.", e);
    }
    System.out.println(Thread.currentThread().getName() + " : file is downloaded.");
  }

  public void upload() throws CustomThreadException {
    System.out.println(Thread.currentThread().getName() + " : start of uploading.");
    lock.lock();
    try {
      warehouse.addFile();
    } finally {
      lock.unlock();
    }
    try {
      TimeUnit.SECONDS.sleep(3);
    } catch (InterruptedException e) {
      throw new CustomThreadException(Thread.currentThread().getName() + " : failed to upload the file.", e);
    }
    System.out.println(Thread.currentThread().getName() + " : file is uploaded.");
  }
}