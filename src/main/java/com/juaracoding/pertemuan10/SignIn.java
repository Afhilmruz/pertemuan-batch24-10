package com.juaracoding.pertemuan10;

public class SignIn {
  private String username;
  private String password;

  public SignIn() {
    username = "andibudiman";
    password = "123qwe";
  }

  public String getUsername() {
    return username;
  }

  public String getPassword() {
    return password;
  }

  private boolean isUsernameValid(String username) throws Exception {
    if (username.isBlank() || username.isEmpty() || !getUsername().equals(username)) {
      throw new Exception("Data tidak boleh kosong");
    }
    return getUsername().equals(username);
  }

  private boolean isPasswordValid(String password) throws Exception {
    if (password.isBlank() || password.isEmpty() || !getPassword().equals(password)) {
      throw new Exception("Data tidak boleh kosong");
    }

    return getPassword().equals(password);
  }

  public boolean auth(String username, String password) throws Exception {
    return isUsernameValid(username) && isPasswordValid(password);
  }

}
