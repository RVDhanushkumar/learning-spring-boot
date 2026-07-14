package com.codewithd.demo;

public class User {
    private String name;
    private String password;

    // Getters and setters — Jackson (Spring's JSON library) needs these
    // to convert incoming JSON into this object
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
}