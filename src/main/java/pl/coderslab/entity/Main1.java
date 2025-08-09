package pl.coderslab.entity;


import pl.coderslab.entity.DBUtil;



import java.sql.Connection;
import java.sql.SQLException;

public class Main1 {
    public static void main(String[] args) {
        try (Connection conn = DBUtil.connect()) {
            System.out.println("Připojení k databázi bylo úspěšné!");
        } catch (SQLException e) {
            System.err.println("Chyba při připojování k databázi:");
            e.printStackTrace();
        }
    }
}
