package books;


public class BookService {

    public Book[] filterBooksByAuthor(Author author, Book[] books) {
        if (author == null || books == null) return new Book[0];
        
        int count = 0;
        for (Book book : books) {
            for (Author a : book.authors) {
                if (a.equals(author)) {
                    count++;
                    break;
                }
            }
        }

        Book[] result = new Book[count];
        int index = 0;
        for (Book book : books) {
            for (Author a : book.authors) {
                if (a.equals(author)) {
                    result[index++] = book;
                    break;
                }
            }
        }
        return result;
    }

    public Book[] filterBooksByPublisher(Publisher publisher, Book[] books) {
        if (publisher == null || books == null) return new Book[0];

        int count = 0;
        for (Book book : books) {
            if (book.publisher.equals(publisher)) count++;
        }

        Book[] result = new Book[count];
        int index = 0;
        for (Book book : books) {
            if (book.publisher.equals(publisher)) {
                result[index++] = book;
            }
        }
        return result;
    }

    public Book[] filterBooksAfterSpecifiedYear(int yearFromInclusively, Book[] books) {
        if (books == null) return new Book[0];

        int count = 0;
        for (Book book : books) {
            if (book.publishingYear >= yearFromInclusively) count++;
        }

        Book[] result = new Book[count];
        int index = 0;
        for (Book book : books) {
            if (book.publishingYear >= yearFromInclusively) {
                result[index++] = book;
            }
        }
        return result;
    }
}