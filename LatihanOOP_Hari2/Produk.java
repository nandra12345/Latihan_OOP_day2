public class Produk {
    private String namaProduk;
    private int harga;

    // Konstruktor
    public Produk(String namaProduk, int harga) {
        this.namaProduk = namaProduk;
        this.harga = harga;
    }

    // Method untuk menampilkan data produk
    public void tampilInfo() {
        System.out.println("Nama Produk : " + namaProduk);
        System.out.println("Harga       : Rp" + harga);
    }
}
