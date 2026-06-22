// package com.library.main;
// import com.library.gui.DashboardFrame;


// import com.library.util.DatabaseConnection;

// public class Main {

//     public static void main(String[] args) {
//         new DashboardFrame();
//         DatabaseConnection.getConnection();
//     }
// }

package com.library.main;

import java.util.ArrayList;
import java.util.List;

import com.library.dao.BookDAO;
import com.library.dao.TransactionDAO;
import com.library.dao.UserDAO;
import com.library.model.Book;
import com.library.model.BorrowTransaction;
import com.library.model.Librarian;
import com.library.model.Library;
import com.library.model.User;

public class Main {

    public static void main(String[] args) {

        // =========================
        // BOOK TESTING
        // =========================

        Book book = new Book(
                104,
                "Java Basics",
                "James Gosling",
                "ISBN1012",
                "Programming",
                "Available"
        );

        BookDAO bookDao = new BookDAO();

        boolean bookResult =
                bookDao.addBook(book);

        if (bookResult) {

            System.out.println(
                    "Book Added Successfully"
            );

        } else {

            System.out.println(
                    "Book Not Added"
            );
        }

        // =========================
        // USER TESTING
        // =========================

        UserDAO userDao =
                new UserDAO();

        User user = new User(
                11,
                "Athulya",
                "athulyaa@gmail.com",
                "9876543220"
        );

        boolean userResult =
                userDao.addUser(user);

        if (userResult) {

            System.out.println(
                    "User Added Successfully"
            );

        } else {

            System.out.println(
                    "User Not Added"
            );
        }

        // =========================
        // GET USER TEST
        // =========================

        User foundUser =
                userDao.getUserById(1);

        if (foundUser != null) {

            System.out.println(
                    "\nUser Found:"
            );

            System.out.println(
                    foundUser
            );

        } else {

            System.out.println(
                    "User Not Found"
            );
        }

        // =========================
        // BORROW BOOK TEST
        // =========================

        TransactionDAO transactionDao =
                new TransactionDAO();

        boolean borrowResult =
                transactionDao.borrowBook(
                        11,
                        11,
                        104
                );

        if (borrowResult) {

            System.out.println(
                    "Book Borrowed Successfully"
            );

        } else {

            System.out.println(
                    "Borrow Failed"
            );
        }

        // =========================
        // VIEW TRANSACTIONS
        // =========================

        List<BorrowTransaction> transactions =
                transactionDao.getAllTransactions();

        for (BorrowTransaction t : transactions) {

            System.out.println(
                    "Transaction ID : "
                            + t.getTransactionId());

            System.out.println(
                    "User ID : "
                            + t.getUserId());

            System.out.println(
                    "Book ID : "
                            + t.getBookId());

            System.out.println(
                    "Borrow Date : "
                            + t.getBorrowDate());

            System.out.println(
                    "Return Date : "
                            + t.getReturnDate());

            System.out.println(
                    "Status : "
                            + t.getStatus());

            System.out.println(
                    "--------------------");
        }

        // =========================
        // RETURN BOOK TEST
        // =========================

        boolean returnResult =
                transactionDao.returnBook(1);

        if (returnResult) {

            System.out.println(
                    "Book Returned Successfully"
            );

        } else {

            System.out.println(
                    "Return Failed"
            );
        }

        // =========================
        // VIEW TRANSACTIONS AGAIN
        // =========================

        System.out.println(
                "\nAfter Return:"
        );

        transactions =
                transactionDao.getAllTransactions();

        for (BorrowTransaction t : transactions) {

            System.out.println(
                    "Transaction ID : "
                            + t.getTransactionId());

            System.out.println(
                    "User ID : "
                            + t.getUserId());

            System.out.println(
                    "Book ID : "
                            + t.getBookId());

            System.out.println(
                    "Borrow Date : "
                            + t.getBorrowDate());

            System.out.println(
                    "Return Date : "
                            + t.getReturnDate());

            System.out.println(
                    "Status : "
                            + t.getStatus());

            System.out.println(
                    "--------------------");
        }
        Librarian librarian =
        new Librarian(
                100,
                "Admin",
                "admin@library.com",
                "9999999999"
                );

        System.out.println(
                librarian.getName()
        );

        librarian.addBook();
        librarian.removeBook();
        librarian.manageUsers();
        librarian.viewTransactions();

        List<Book> books = new ArrayList<>();
        books.add(book);

        List<User> users = new ArrayList<>();
        users.add(user);

        Library library =
                new Library(
                        books,
                        users
                );

        System.out.println(
                "Books Count : "
                + library.getBooks().size()
        );

        System.out.println(
                "Users Count : "
                + library.getUsers().size()
        );


    }

    
}

