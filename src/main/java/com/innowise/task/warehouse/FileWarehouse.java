package com.innowise.task.warehouse;


public class FileWarehouse {
  private int warehouse;

  private static class Holder {
    private static final FileWarehouse fileWarehouse = new FileWarehouse();
  }

  private FileWarehouse() {
    warehouse = 0;
  }

  public static FileWarehouse getFileWarehouse() {
    return Holder.fileWarehouse;
  }

  public int getRemainder(){
    return warehouse;
  }

  public void addFile(){
    warehouse++;
  }

  public void removeFile(){
    warehouse--;
  }
}