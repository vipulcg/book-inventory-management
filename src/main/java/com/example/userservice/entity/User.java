package com.example.userservice.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "user")
public class User {

    @Id
    @Column(name = "UserID")
    private Integer userID;

    @Column(name = "LastName", nullable = false, length = 30)
    private String lastName;

    @Column(name = "FirstName", nullable = false, length = 20)
    private String firstName;

    @Column(name = "PhoneNumber", length = 14)
    private String phoneNumber;

    @Column(name = "UserName", nullable = false, unique = true, length = 30)
    private String userName;

    @Column(name = "Password", nullable = false, length = 30)
    private String password;

    @Column(name = "RoleNumber")
    private Integer roleNumber;

    // 🔧 No-arg constructor (required by JPA)
    public User() {
    }

    // 🔧 All-args constructor
    public User(Integer userID, String lastName, String firstName,
                String phoneNumber, String userName, String password,
                Integer roleNumber) {
        this.userID = userID;
        this.lastName = lastName;
        this.firstName = firstName;
        this.phoneNumber = phoneNumber;
        this.userName = userName;
        this.password = password;
        this.roleNumber = roleNumber;
    }

    // 🔧 Getters and Setters
    public Integer getUserID() {
        return userID;
    }

    public void setUserID(Integer userID) {
        this.userID = userID;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Integer getRoleNumber() {
        return roleNumber;
    }

    public void setRoleNumber(Integer roleNumber) {
        this.roleNumber = roleNumber;
    }
}