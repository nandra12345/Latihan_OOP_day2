public class Dosen {
    private String nama;
    private String nidn;

    public void setNama(String nama) {
        this.nama = nama;
    }

    public void setNidn(String nidn) {
        this.nidn = nidn;
    }

    public String getNama() {
        return nama;
    }

    public String getNidn() {
        return nidn;
    }

    public void tampilDosen() {
        System.out.println("Nama Dosen : " + nama);
        System.out.println("NIDN       : " + nidn);
    }
}
