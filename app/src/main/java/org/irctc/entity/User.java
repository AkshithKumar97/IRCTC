package org.irctc.entity;

import org.mindrot.jbcrypt.BCrypt;

import java.util.List;

public class User {

    private Long userId;

    private String userName;

    private String password;

    private String hashPassword;

    private List<Ticket> bookedTickets;

    public User() {
    }

    public User(Long userId, String userName, String password, List<Ticket> bookedTickets) {
        this.userId = userId;
        this.userName = userName;
        this.password = password;
        this.hashPassword = BCrypt.hashpw(password,BCrypt.gensalt());
        this.bookedTickets = bookedTickets;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getHashPassword() {
        return hashPassword;
    }

    public void setHashPassword(String hashPassword) {
        this.hashPassword = hashPassword;
    }

    public List<Ticket> getBookedTickets() {
        return bookedTickets;
    }

    public void setBookedTickets(List<Ticket> bookedTickets) {
        this.bookedTickets = bookedTickets;
    }
}
