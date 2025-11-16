
package controller;

import java.util.ArrayList;
import model.Barang;
/**
 * Kelas BarangController menangani logika bisnis aplikasi Inventaris Barang,
 * termasuk penyimpanan data dan operasi CRUD.
 */

public class BarangController {
    private ArrayList<Barang> daftarBarang = new ArrayList<>();

    public void tambahBarang(Barang b) {
        daftarBarang.add(b);
    }

    public void hapusBarang(int index) {
        daftarBarang.remove(index);
    }

    public void ubahBarang(int index, Barang b) {
        daftarBarang.set(index, b);
    }

    public ArrayList<Barang> getDaftarBarang() {
        return daftarBarang;
    }

    // Simpan ke file .txt (Challenge)
    public void simpanKeFile(String filePath) throws Exception {
        java.io.FileWriter fw = new java.io.FileWriter(filePath);
        for (Barang b : daftarBarang) {
            fw.write(b.getKode() + ";" + b.getNama() + ";" + b.getJumlah() + ";" + b.getKeterangan() + "\n");
        }
        fw.close();
    }

    // Baca dari file .txt
    public void muatDariFile(String filePath) throws Exception {
        java.io.BufferedReader br = new java.io.BufferedReader(new java.io.FileReader(filePath));
        String line;
        daftarBarang.clear();
        while ((line = br.readLine()) != null) {
            String[] data = line.split(";");
            if (data.length >= 4) {
                Barang b = new Barang(data[0], data[1], Integer.parseInt(data[2]), data[3]);
                daftarBarang.add(b);
            }
        }
        br.close();
    }

    
}
