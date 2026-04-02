package com.innowise.task.entity;

import java.util.UUID;

public class User {
  private final UUID uuid;
  private final OperationType operationType;

  public User(OperationType operationType) {
    this.uuid = UUID.randomUUID();
    this.operationType = operationType;
  }

  public UUID getUuid() {
    return uuid;
  }

  public OperationType getOperationType() {
    return operationType;
  }

  @Override
  public boolean equals(Object obj) {
    if (this == obj) {
      return true;
    }
    if (obj != null) {
      if (obj.getClass().equals(this.getClass())) {
        User o = (User) obj;
        return o.uuid.equals(this.uuid) &&
                o.operationType.equals(this.operationType);
      }
    }
    return false;
  }

  @Override
  public int hashCode() {
    int hash = 0;
    hash += (uuid != null) ? uuid.hashCode() * 17 : 0;
    hash += (operationType != null) ? operationType.hashCode() : 0;
    return hash;
  }
}