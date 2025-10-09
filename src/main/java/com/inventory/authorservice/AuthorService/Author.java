package com.inventory.authorservice.AuthorService;

import jakarta.persistence.*;

@Entity
@Table(name = "author")
public class Author {

    @Id
    @Column(name = "authorID")
    private Integer authorId;

    @Column(name = "LastName", length = 50)
    private String lastName;

    @Column(name = "FirstName", length = 50)
    private String firstName;

    @Column(name = "Photo", length = 1)
    private String photo;


    // Constructors
    public Author() {}

    public Author(String lastName, String firstName, String photo) {
        this.lastName = lastName;
        this.firstName = firstName;
        this.photo = photo;
    }

    // Getters and Setters
    public Integer getAuthorId() {
        return authorId;
    }

    public void setAuthorId(Integer authorId) {
        this.authorId = authorId;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) { // ✅ Fixed typo
        this.lastName = lastName;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getPhoto() {
        return photo;
    }

    public void setPhoto(String photo) {
        this.photo = photo;
    }
}