public class TransaksiLayanan {
    Pasien pasien;
    Dokter dokter;
    int durasiLayanan, biaya;

    public TransaksiLayanan(Pasien pasien, Dokter dokter, int durasi) {
        this.pasien = pasien;
        this.dokter = dokter;
        this.durasiLayanan = durasi;
        this.biaya = hitungBiaya();
    }

    public int hitungBiaya() {
        return durasiLayanan * 50000;
    }

    public void tampilkan() {
        pasien.tampilkanInformasi();
        System.out.println("ID Dokter    : " + dokter.idDokter);
        System.out.println("Nama Dokter  : " + dokter.nama);
        System.out.println("Durasi       : " + durasiLayanan + " jam");
        System.out.println("Biaya Layanan: Rp " + biaya);
        System.out.println("-----------------------------------");
    }
}
