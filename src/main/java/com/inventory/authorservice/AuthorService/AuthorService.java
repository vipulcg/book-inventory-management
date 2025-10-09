package com.inventory.authorservice.AuthorService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import jakarta.persistence.*;

@Service
public class AuthorService {

    @Autowired
    private AuthorRepository authorRepository;

    @Autowired
    private EntityManager entityManager;

    public Author saveAuthor(Author author) {
        // For new authors only — version will be initialized automatically
        return authorRepository.save(author);
    }


    public List<Author> getAllAuthors() {
        return authorRepository.findAll();
    }

    public Optional<Author> getAuthorById(Integer id) {
        return authorRepository.findByAuthorId(id);
    }

    public List<Author> getAuthorsByFirstName(String firstName) {
        return authorRepository.findByFirstNameContainingIgnoreCase(firstName);
    }

    public List<Author> getAuthorByLastName(String lastName) {
        return authorRepository.findByLastNameContainingIgnoreCase(lastName);
    }

    public List<Author> searchAuthorsByName(String name) {
        return authorRepository.findByNameContainingIgnoreCase(name);
    }

    public boolean existsById(Integer id) {
        return authorRepository.findByAuthorId(id).isPresent();
    }

    public void deleteAuthor(Integer id) {
        if (!authorRepository.existsById(id)) {
            throw new EntityNotFoundException("Author not found with ID: " + id);
        }
        authorRepository.deleteById(id);
    }
}