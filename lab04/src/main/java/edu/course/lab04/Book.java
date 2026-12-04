package edu.course.lab04;

import java.util.Objects;

public final class Book {
  private final String isbn, title;

  public Book(String isbn, String title) {
    this.isbn = Objects.requireNonNull(isbn);
    this.title = Objects.requireNonNull(title);
  }

  public String isbn() {
    return isbn;
  }

  public String title() {
    return title;
  }

  public boolean equals(Object other) {
    return other instanceof Book b && isbn.equals(b.isbn);
  }

  public int hashCode() {
    return isbn.hashCode();
  }
}
