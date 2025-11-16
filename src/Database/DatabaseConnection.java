package database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class DatabaseConnection {

    private static Connection connection;

    public static Connection getConnection() {

        try {
            if (connection == null || connection.isClosed()) {

                String path = System.getProperty("user.dir") + "/src/database/inventaris.db";

                connection = DriverManager.getConnection("jdbc:sqlite:" + path);

                String sql =
                    "CREATE TABLE IF NOT EXISTS barang (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "kode TEXT," +
                    "nama TEXT," +
                    "jumlah INTEGER," +
                    "keterangan TEXT" +
                    ");";

                Statement stmt = connection.createStatement();
                stmt.execute(sql);

                System.out.println("Database loaded from: " + path);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return connection;
    }
}
