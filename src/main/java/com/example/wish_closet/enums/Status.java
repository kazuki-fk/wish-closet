package com.example.wish_closet.enums;

public enum Status {
  WANT("欲しい"),
  BOUGHT("購入済み"),
  PASS("見送り");

  private final String displayName;

  Status(String displayName) {
    this.displayName = displayName;
  }

  public String getDisplayName() {
    return displayName;
  }
}
