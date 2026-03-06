// LibraryRepository.java
package ru.library.repository;

import ru.library.model.Author;
import ru.library.model.Book;
import ru.library.model.Genre;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class LibraryRepository {

    @Autowired
    private JdbcTemplate jdbc;

    // Авторы
    public List<Author> getAllAuthors() {
        return jdbc.query("SELECT * FROM authors",
                (rs, row) -> new Author(rs.getInt("id"),
                        rs.getString("name"), rs.getInt("birth_year")));
    }

    public void saveAuthor(Author author) {
        if (author.getId() == 0) {
            jdbc.update("INSERT INTO authors (name, birth_year) VALUES (?, ?)",
                    author.getName(), author.getBirthYear());
        } else {
            jdbc.update("UPDATE authors SET name=?, birth_year=? WHERE id=?",
                    author.getName(), author.getBirthYear(), author.getId());
        }
    }

    public void deleteAuthor(int id) {
        jdbc.update("DELETE FROM authors WHERE id=?", id);
    }

    public Author getAuthor(int id) {
        return jdbc.queryForObject("SELECT * FROM authors WHERE id=?",
                (rs, row) -> new Author(rs.getInt("id"),
                        rs.getString("name"), rs.getInt("birth_year")), id);
    }

    // Жанры
    public List<Genre> getAllGenres() {
        return jdbc.query("SELECT * FROM genres",
                (rs, row) -> new Genre(rs.getInt("id"), rs.getString("name")));
    }

    public void saveGenre(Genre genre) {
        if (genre.getId() == 0) {
            jdbc.update("INSERT INTO genres (name) VALUES (?)", genre.getName());
        } else {
            jdbc.update("UPDATE genres SET name=? WHERE id=?", genre.getName(), genre.getId());
        }
    }

    public void deleteGenre(int id) {
        jdbc.update("DELETE FROM genres WHERE id=?", id);
    }

    public Genre getGenre(int id) {
        return jdbc.queryForObject("SELECT * FROM genres WHERE id=?",
                (rs, row) -> new Genre(rs.getInt("id"), rs.getString("name")), id);
    }

    // Книги
    public List<Book> getAllBooks() {
        String sql = "SELECT b.*, a.name as author_name, g.name as genre_name " +
                "FROM books b " +
                "JOIN authors a ON b.author_id = a.id " +
                "JOIN genres g ON b.genre_id = g.id";
        return jdbc.query(sql, (rs, row) -> {
            Book b = new Book();
            b.setId(rs.getInt("id"));
            b.setTitle(rs.getString("title"));
            b.setAuthorId(rs.getInt("author_id"));
            b.setGenreId(rs.getInt("genre_id"));
            b.setPublicationYear(rs.getInt("publication_year"));
            b.setAuthorName(rs.getString("author_name"));
            b.setGenreName(rs.getString("genre_name"));
            return b;
        });
    }

    public void saveBook(Book book) {
        if (book.getId() == 0) {
            jdbc.update("INSERT INTO books (title, author_id, genre_id, publication_year) VALUES (?, ?, ?, ?)",
                    book.getTitle(), book.getAuthorId(), book.getGenreId(), book.getPublicationYear());
        } else {
            jdbc.update("UPDATE books SET title=?, author_id=?, genre_id=?, publication_year=? WHERE id=?",
                    book.getTitle(), book.getAuthorId(), book.getGenreId(), book.getPublicationYear(), book.getId());
        }
    }

    public void deleteBook(int id) {
        jdbc.update("DELETE FROM books WHERE id=?", id);
    }

    public Book getBook(int id) {
        String sql = "SELECT b.*, a.name as author_name, g.name as genre_name " +
                "FROM books b " +
                "JOIN authors a ON b.author_id = a.id " +
                "JOIN genres g ON b.genre_id = g.id " +
                "WHERE b.id=?";
        return jdbc.queryForObject(sql, (rs, row) -> {
            Book b = new Book();
            b.setId(rs.getInt("id"));
            b.setTitle(rs.getString("title"));
            b.setAuthorId(rs.getInt("author_id"));
            b.setGenreId(rs.getInt("genre_id"));
            b.setPublicationYear(rs.getInt("publication_year"));  // ИСПРАВЛЕНО
            b.setAuthorName(rs.getString("author_name"));
            b.setGenreName(rs.getString("genre_name"));
            return b;
        }, id);
    }
}