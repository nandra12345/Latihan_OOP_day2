public class Mahasiswa {
    String nama;
    String nim;
    String jurusan;

    // Konstruktor berparameter
    public Mahasiswa(String nama, String nim, String jurusan) {
        this.nama = nama;
        this.nim = nim;
        this.jurusan = jurusan;
    }

    // Konstruktor tanpa parameter (overloading)
    public Mahasiswa() {
        nama = "Belum diisi";
        nim = "0000000";
        jurusan = "Tidak diketahui";
    }

    // Method tampilData
    void tampilData() {
        System.out.println("Nama    : " + nama);
        System.out.println("NIM     : " + nim);
        System.out.println("Jurusan : " + jurusan);
        System.out.println("--------------------------------");
    }
}
