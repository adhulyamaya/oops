package com.library.dao;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.library.model.BorrowTransaction;
import com.library.util.DatabaseConnection;

public class TransactionDAO {

    public boolean borrowBook(int transactionId,
                              int userId,
                              int bookId) {

        String sql =
        "INSERT INTO transactions(transaction_id,user_id,book_id,borrow_date,status) VALUES(?,?,?,?,?)";

        try {

            Connection conn =
                    DatabaseConnection.getConnection();

            PreparedStatement pstmt =
                    conn.prepareStatement(sql);

            pstmt.setInt(1, transactionId);
            pstmt.setInt(2, userId);
            pstmt.setInt(3, bookId);

            pstmt.setDate(
                    4,
                    new Date(System.currentTimeMillis())
            );

            pstmt.setString(5, "Borrowed");

            int rowsAffected =
                    pstmt.executeUpdate();

            return rowsAffected > 0;

        } catch (Exception e) {

            e.printStackTrace();
            return false;
        }
    }

    public boolean returnBook(int transactionId) {

        String sql =
                "UPDATE transactions SET return_date=?, status=? WHERE transaction_id=?";

        try {

            Connection conn =
                    DatabaseConnection.getConnection();

            PreparedStatement pstmt =
                    conn.prepareStatement(sql);

            pstmt.setDate(
                    1,
                    new Date(System.currentTimeMillis())
            );

            pstmt.setString(2, "Returned");

            pstmt.setInt(3, transactionId);

            int rowsAffected =
                    pstmt.executeUpdate();

            return rowsAffected > 0;

        } catch (Exception e) {

            e.printStackTrace();
            return false;
        }

        
    }
    public List<BorrowTransaction> getAllTransactions() {

        List<BorrowTransaction> transactions =
                new ArrayList<>();

        String sql =
                "SELECT * FROM transactions";

        try {

            Connection conn =
                    DatabaseConnection.getConnection();

            PreparedStatement pstmt =
                    conn.prepareStatement(sql);

            ResultSet rs =
                    pstmt.executeQuery();

            while(rs.next()) {

                BorrowTransaction transaction =
                        new BorrowTransaction();

                transaction.setTransactionId(
                        rs.getInt("transaction_id"));

                transaction.setUserId(
                        rs.getInt("user_id"));

                transaction.setBookId(
                        rs.getInt("book_id"));

                transaction.setBorrowDate(
                        rs.getDate("borrow_date"));

                transaction.setReturnDate(
                        rs.getDate("return_date"));

                transaction.setStatus(
                        rs.getString("status"));

                transactions.add(transaction);
            }

        } catch(Exception e) {

            e.printStackTrace();
        }

        return transactions;
    }
}
