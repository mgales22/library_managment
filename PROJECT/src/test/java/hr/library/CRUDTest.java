package hr.library;

import hr.library.model.*;
import hr.library.repository.*;
import hr.library.service.*;
import hr.library.util.JPAUtil;
import jakarta.persistence.EntityManager;
import java.time.LocalDate;
import java.util.List;

public class CRUDTest {
    public static void main(String[] args) {
        cleanupDatabase();
        try {
            testCRUDOperations();
        } finally {
            JPAUtil.closeEntityManagerFactory();
        }
    }

    private static void cleanupDatabase() {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            em.createQuery("DELETE FROM Loan").executeUpdate();
            em.createQuery("DELETE FROM Book").executeUpdate();
            em.createQuery("DELETE FROM Member").executeUpdate();
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
        } finally {
            em.close();
        }
    }

    private static void testCRUDOperations() {
        testBooks();
        testMembers();
        testLoans();
    }

    private static void testBooks() {
        EntityManager em = JPAUtil.getEntityManager();
        BookService bookService = new BookService(new BookRepositoryImpl(em));

        try {
            em.getTransaction().begin();

            System.out.println("\n--- Dodavanje knjiga ---");
            Book book1 = new Book("123456789", "The Great Gatsby", "F. Scott Fitzgerald", 1925, "Scribner", 5);
            Book book2 = new Book("987654321", "1984", "George Orwell", 1949, "Secker & Warburg", 10);

            book1 = bookService.addBook(book1);
            book2 = bookService.addBook(book2);

            em.getTransaction().commit();

            System.out.println("\n--- Dohvat svih knjiga ---");
            List<Book> books = bookService.findAll();
            books.forEach(book -> System.out.println(book.getTitle() + " - " + book.getAuthor()));

        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            e.printStackTrace();
        } finally {
            em.close();
        }
    }

    private static void testMembers() {
        EntityManager em = JPAUtil.getEntityManager();
        AdminService adminService = new AdminService(
                new AdminRepositoryImpl(em),
                new MemberRepositoryImpl(em)
        );

        try {
            em.getTransaction().begin(); // Dodano

            System.out.println("\n--- Dodavanje člana ---");
            Member member = new Member("johndoe", "password123", "johndoe@example.com", "John", "Doe", "M001");

            adminService.registerMember(member);
            System.out.println("Član dodan: " + member.getUsername());

            System.out.println("\n--- Dohvat svih članova ---");
            List<Member> members = adminService.findAllMembers();
            members.forEach(m -> System.out.println(m.getUsername() + " - " + m.getMemberNumber()));

            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            e.printStackTrace();
        } finally {
            em.close();
        }
    }

    private static void testLoans() {
        EntityManager em = JPAUtil.getEntityManager();
        BookService bookService = new BookService(new BookRepositoryImpl(em));
        MemberService memberService = new MemberService(new MemberRepositoryImpl(em));
        LoanService loanService = new LoanService(
                new LoanRepositoryImpl(em),
                new BookRepositoryImpl(em),
                new MemberRepositoryImpl(em),
                em
        );

        try {
            System.out.println("\n--- Kreiranje posudbe ---");
            Member member = memberService.findMemberByUsername("johndoe");
            Book book = bookService.findBookByIsbn("123456789");

            em.getTransaction().begin();
            Loan loan = loanService.createLoan(member.getId(), book.getId(), LocalDate.now().plusDays(14));
            em.getTransaction().commit();

            System.out.println("Kreirana posudba za knjigu: " + loan.getBook().getTitle() + " (ID: " + loan.getId() + ")");

            System.out.println("\n--- Dohvat posudbi člana ---");
            List<Loan> loans = loanService.findByMember(member);
            loans.forEach(l -> System.out.println("Posuđena knjiga: " + l.getBook().getTitle() +
                    ", Status: " + l.getStatus() + ", ID: " + l.getId()));

            if (!loans.isEmpty()) {
                System.out.println("\n--- Vraćanje knjige ---");
                loanService.returnBook(loans.get(0).getId());
                System.out.println("Knjiga vraćena: " + loans.get(0).getBook().getTitle());
            }

        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            e.printStackTrace();
        } finally {
            em.close();
        }
    }
}