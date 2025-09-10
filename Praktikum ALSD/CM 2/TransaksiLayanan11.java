public class TransaksiLayanan11 {
    String namaPasien;
    String nik;
    String keluhan;
    String idDokter;
    String namaDokter;
    int durasi;
    int biaya;

    public TransaksiLayanan11(String namaPasien, String nik, String keluhan,
                            String idDokter, String namaDokter, int durasi, int biaya) {
        this.namaPasien = namaPasien;
        this.nik = nik;
        this.keluhan = keluhan;
        this.idDokter = idDokter;
        this.namaDokter = namaDokter;
        this.durasi = durasi;
        this.biaya = biaya;
    }

    public String toString() {
        return "Nama Pasien : " + namaPasien + "\n" +
               "NIK         : " + nik + "\n" +
               "Keluhan     : " + keluhan + "\n" +
               "ID Dokter   : " + idDokter + "\n" +
               "Nama Dokter : " + namaDokter + "\n" +
               "Durasi      : " + durasi + " jam\n" +
               "Biaya       : Rp " + biaya + "\n" +
               "-------------------------------";
    }
}
class NodePasien11 {
    Pasien11 data;
    NodePasien11 next;

    public NodePasien11(Pasien11 data) {
        this.data = data;
        this.next = null;
    }
}