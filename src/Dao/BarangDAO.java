package dao;

import database.DatabaseConnection;
import model.Barang;

import java.sql.*;
import java.util.ArrayList;

public class BarangDAO {

    private Connection conn = DatabaseConnection.getConnection();

    public void insert(Barang b) {
        try {
            String sql = "INSERT INTO barang (kode, nama, jumlah, keterangan) VALUES (?, ?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, b.getKode());
            ps.setString(2, b.getNama());
            ps.setInt(3, b.getJumlah());
            ps.setString(4, b.getKeterangan());
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void update(Barang b, int id) {
        try {
            String sql = "UPDATE barang SET kode=?, nama=?, jumlah=?, keterangan=? WHERE id=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, b.getKode());
            ps.setString(2, b.getNama());
            ps.setInt(3, b.getJumlah());
            ps.setString(4, b.getKeterangan());
            ps.setInt(5, id);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void delete(int id) {
        try {
            String sql = "DELETE FROM barang WHERE id=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public ArrayList<Barang> getAll() {
        ArrayList<Barang> list = new ArrayList<>();
        try {
            String sql = "SELECT * FROM barang";
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {
                Barang b = new Barang(
                        rs.getString("kode"),
                        rs.getString("nama"),
                        rs.getInt("jumlah"),
                        rs.getString("keterangan")
                );
                b.setId(rs.getInt("id"));
                list.add(b);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
}
