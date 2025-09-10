class Pasien11 {
    String nama;
    String nik;
    String keluhan;

    public Pasien11(String nama, String nik, String keluhan) {
        this.nama = nama;
        this.nik = nik;
        this.keluhan = keluhan;
    }
    
    public String toString() {
        return "Nama pasien: " + nama + "\nNIK: " + nik + "\nKeluhan: " + keluhan;
    }
}