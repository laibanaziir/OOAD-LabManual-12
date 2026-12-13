import java.util.*;

class Book {
    private String isbn;
    private boolean available = true;

    Book(String isbn) {
        this.isbn = isbn;
    }

    String getIsbn() {
        return isbn;
    }

    boolean isAvailable() {
        return available;
    }

    void setAvailable(boolean available) {
        this.available = available;
    }
}

class Member {
    private String name;
    private int maxBooks;
    private List<Loan> loans = new ArrayList<>();

    Member(String name, int maxBooks) {
        this.name = name;
        this.maxBooks = maxBooks;
    }

    String getName() {
        return name;
    }

    boolean canBorrow() {
        return loans.size() < maxBooks;
    }

    void addLoan(Loan loan) {
        loans.add(loan);
    }

    void removeLoan(Loan loan) {
        loans.remove(loan);
    }
}

class Loan {
    private Book book;
    private Member member;

    Loan(Book book, Member member) {
        this.book = book;
        this.member = member;
        book.setAvailable(false);
        member.addLoan(this);
    }

    Book getBook() {
        return book;
    }

    Member getMember() {
        return member;
    }

    void closeLoan() {
        book.setAvailable(true);
        member.removeLoan(this);
    }
}

class Library {
    Loan issue(Book book, Member member) {
        if (!book.isAvailable() || !member.canBorrow()) {
            return null;
        }

        return new Loan(book, member);
    }

    void returnBook(Loan loan) {
        loan.closeLoan();
    }
}

public class LibraryTest {
    static void check(String id, boolean ok) {
        System.out.println(id + (ok ? " PASS" : " FAIL"));
    }

    public static void main(String[] args) {
        Library lib = new Library();

        Book b1 = new Book("111");
        Book b2 = new Book("222");

        Member m = new Member("Ali", 1);
        Member m2 = new Member("Sara", 2);

        Loan l1 = lib.issue(b1, m);

        check("T1", l1 != null);
        check("T2", !b1.isAvailable());
        check("T3", lib.issue(b1, m2) == null);
        check("T4", lib.issue(b2, m) == null);

        lib.returnBook(l1);

        check("T5", b1.isAvailable());
    }
}