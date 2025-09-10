public class Pasien {
    String nama, nik, keluhan;
    Pasien next;

    public Pasien(String nama, String nik, String keluhan) {
        this.nama = nama;
        this.nik = nik;
        this.keluhan = keluhan;
        this.next = null;
    }

    public void tampilkanInformasi() {
        System.out.println("Nama Pasien  : " + nama);
        System.out.println("NIK          : " + nik);
        System.out.println("Keluhan      : " + keluhan);
    }
}
