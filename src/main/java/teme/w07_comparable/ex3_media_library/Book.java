package teme.w07_comparable.ex3_media_library;

import java.util.Objects;

class Book extends MediaEntity {
    private final MediaType type = MediaType.BOOK;
    private String title;
    private String author;
    private String publisher;
    private int noOfDownloads;


    Book(String title, String author, String publisher, int noOfDownloads) {
        super(MediaType.BOOK, title, noOfDownloads);
        this.author = author;
        this.publisher = publisher;
        this.title = title;
        this.noOfDownloads = noOfDownloads;
    }

    public String getAuthor() {
        return author;
    }

    public String getPublisher() {
        return publisher;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        Book book = (Book) o;
        return Objects.equals(author, book.author) &&
                Objects.equals(publisher, book.publisher);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), author, publisher);
    }

    @Override
    public String toString() {
        return "Book{" +
                "type=" + type +
                ", title='" + title + '\'' +
                ", author='" + author + '\'' +
                ", publisher='" + publisher + '\'' +
                ", noOfDownloads=" + noOfDownloads +
                '}';
    }
}
