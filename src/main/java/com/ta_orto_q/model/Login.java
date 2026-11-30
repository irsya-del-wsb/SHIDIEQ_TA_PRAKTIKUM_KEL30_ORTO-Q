package com.ta_orto_q.model;
public class Login {

    private String username;
    private String password;
    private String level;

    public Login(String username, String password, String level) {
        this.username = username;
        this.password = password;
        this.level = level;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {

        return password;
    }

    public String getLevel() {

        return level;
    }

    public void setUsername(String username) {

        this.username = username;
    }

    public void setPassword(String password) {

        this.password = password;
    }

    public void setLevel(String level) {
        this.level = level;
    }
}

