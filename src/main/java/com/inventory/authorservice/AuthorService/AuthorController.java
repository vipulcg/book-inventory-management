package com.inventory.authorservice.AuthorService;
import java.util.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/author")
public class AuthorController {

    @Autowired
    private AuthorService authorService;

    @PostMapping("/post")
    public ResponseEntity<?> createAuthor(@RequestBody Author author){
        try{
            Author savedAuthor = authorService.saveAuthor(author);
            String message = "Author is saved successfully ";
            return new ResponseEntity<>(message, HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>("An error occurred: " + e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping
    public ResponseEntity<?> getAllAuthors(){
        try{
            List<Author> authors = authorService.getAllAuthors();
            Map<String, Object> response = new HashMap<>();

            if (authors.isEmpty()) {
                response.put("message", "No authors found.");
                response.put("data", authors);
                return new ResponseEntity<>(response, HttpStatus.OK); // Still OK, but with empty data
            }

            response.put("message", "Authors retrieved successfully.");
            response.put("data", authors);
            return new ResponseEntity<>(response, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>("An error occurred: " + e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getAuthorById(@PathVariable Integer id){
        try{
            Optional<Author> optionalAuthor = authorService.getAuthorById(id);
            Map<String, Object> response = new HashMap<>();

            if (optionalAuthor.isPresent()) {
                Author author = optionalAuthor.get();
                response.put("message", "Author retrieved successfully.");
                response.put("data", author);
                return new ResponseEntity<>(response, HttpStatus.OK);
            } else {
                response.put("message", "Author with ID " + id + " not found.");
                response.put("data", null);
                return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
            }
        } catch (Exception e) {
            return new ResponseEntity<>("An error occurred: " + e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/firstname/{firstName}")
    public ResponseEntity<?> getAuthorsByFirstName(@PathVariable String firstName){
        try{
            List<Author> authors = authorService.getAuthorsByFirstName(firstName);
            Map<String, Object> response = new HashMap<>();

            if (authors.isEmpty()) {
                response.put("message", "No authors found.");
                response.put("data", authors);
                return new ResponseEntity<>(response, HttpStatus.OK); // Still OK, but with empty data
            }

            response.put("message", "Authors retrieved successfully.");
            response.put("data", authors);
            return new ResponseEntity<>(response, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>("An error occurred: " + e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/lastname/{lastName}")
    public ResponseEntity<?> getAuthorByLastName(@PathVariable String lastName){
        try{
            List<Author> authors = authorService.getAuthorByLastName(lastName);
            Map<String, Object> response = new HashMap<>();

            if (authors.isEmpty()) {
                response.put("message", "No authors found.");
                response.put("data", authors);
                return new ResponseEntity<>(response, HttpStatus.OK); // Still OK, but with empty data
            }

            response.put("message", "Authors retrieved successfully.");
            response.put("data", authors);
            return new ResponseEntity<>(response, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>("An error occurred: " + e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PutMapping("/update/firstname/{id}")
    public ResponseEntity<?> updateFirstName(@PathVariable Integer id, @RequestBody Map<String, String> body) {
        try {
            Optional<Author> author = authorService.getAuthorById(id);
            String message = "";
            if (author.isPresent()) {
                Author existingAuthor = author.get();
                String firstName = body.get("firstName");
                existingAuthor.setFirstName(firstName);

                Author updatedAuthor = authorService.saveAuthor(existingAuthor);
                message += "Author's firstname updated successfully";
            }
            else{
                message += "Author not present";
            }

            return new ResponseEntity<>(message, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>("An error occurred: " + e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PutMapping("/update/lastname/{id}")
    public ResponseEntity<?> updateLastName(@PathVariable Integer id, @RequestBody Map<String, String> body) {
        try {
            Optional<Author> author = authorService.getAuthorById(id);
            String message = "";
            if (author.isPresent()) {
                Author existingAuthor = author.get();
                String lastName = body.get("lastName");
                existingAuthor.setLastName(lastName);

                Author updatedAuthor = authorService.saveAuthor(existingAuthor);
                message += "Author's lastname updated successfully";
            }
            else{
                message += "Author not present";
            }

            return new ResponseEntity<>(message, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>("An error occurred: " + e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteAuthor(@PathVariable Integer id){
        String message = "";
        try{
            if(authorService.existsById(id)){
                authorService.deleteAuthor(id);

                message += "Author deleted successfully";
            }
            else{
                message += "Author does not exist";
            }
            return new ResponseEntity<>(message, HttpStatus.OK);

        }  catch (Exception e) {
            return new ResponseEntity<>("An error occurred: " + e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }


}
