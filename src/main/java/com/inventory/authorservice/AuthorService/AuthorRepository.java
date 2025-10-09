package com.inventory.authorservice.AuthorService;

import org.springframework.data.jpa.repository.JpaRepository;
import com.inventory.authorservice.AuthorService.Author;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AuthorRepository extends JpaRepository<Author, Integer> {

    List<Author> findByFirstNameContainingIgnoreCase(String firstName);
    List<Author> findByLastNameContainingIgnoreCase(String lastName);


    @Query("SELECT a FROM Author a WHERE LOWER(a.firstName) LIKE LOWER(CONCAT('%',:name,'%')) OR LOWER(a.lastName) LIKE LOWER(CONCAT('%',:name,'%'))")

    List<Author> findByNameContainingIgnoreCase(@Param("name") String name);

    Optional<Author> findByAuthorId(Integer authorId);
}
