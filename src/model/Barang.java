package model;

public class Barang {

    private int id;
    private String kode;
    private String nama;
    private int jumlah;
    private String keterangan;

    public Barang(String kode, String nama, int jumlah, String keterangan) {
        this.kode = kode;
        this.nama = nama;
        this.jumlah = jumlah;
        this.keterangan = keterangan;
    }

    // GETTER SETTER
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getKode() { return kode; }
    public void setKode(String kode) { this.kode = kode; }

    public String getNama() { return nama; }
    public void setNama(String nama) { this.nama = nama; }

    public int getJumlah() { return jumlah; }
    public void setJumlah(int jumlah) { this.jumlah = jumlah; }

    public String getKeterangan() { return keterangan; }
    public void setKeterangan(String keterangan) { this.keterangan = keterangan; }
}
