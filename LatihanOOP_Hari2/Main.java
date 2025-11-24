public class Main {
    public static void main(String[] args) {
        // Objek pertama menggunakan konstruktor berparameter
        Mahasiswa m1 = new Mahasiswa("Budi Setiawan", "2211001", "PPLG");
        m1.tampilData();

        // Objek kedua menggunakan konstruktor tanpa parameter
        Mahasiswa m2 = new Mahasiswa();
        m2.tampilData();

        // Menggunakan class HitungNilai
        HitungNilai h = new HitungNilai();
        int rata = h.hitungRata(80, 90, 85);
        System.out.println("Nilai rata-rata: " + rata);
        System.out.println("--------------------------------");

        // Menggunakan class Produk
        Produk p1 = new Produk("Laptop Lenovo", 7500000);
        p1.tampilInfo();
        Dosen d1 = new Dosen();
d1.setNama("Dr. Andi Wijaya");
d1.setNidn("110022");
d1.tampilDosen();


    }
}
