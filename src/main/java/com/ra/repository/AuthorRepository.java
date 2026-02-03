package com.ra.repository;

import com.ra.model.entity.Author;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
@Repository
public class AuthorRepository {
    private List<Author> authors = new ArrayList<>();
    public AuthorRepository(){
        Author author = new Author(1, "Vu a","vua@gmail.com");
        Author author1 = new Author(2, "Vu b","vub@gmail.com");
        Author author2 = new Author(3, "Vu b","vuc@gmail.com");
        this.authors.add(author);
        this.authors.add(author1);
        this.authors.add(author2);

    }

    public List<Author> findAll() {
        return this.authors;
    }
    public Author create(Author author) {
        this.authors.add(author);
        return author;
    }
    public Author findById(int id) {
        for (Author author : this.authors) {
            if (author.getId() == id) {
                return author;
            }
        }
        return null;
    }
    public Author update(Author author, int id) {
      for (Author author1 : this.authors) {
          if (author1.getId() == id) {
              author1.setName(author.getName());
              author1.setEmail(author.getEmail());
              return author1;
          }
        }
      return null;
    }
    public void delete( int id) {
        authors.removeIf(author -> author.getId() == id);
        }
}
