public class Penilaian {
    Mahasiswa mahasiswa;
    MataKuliah mataKuliah;
    double nilaiTugas, nilaiUTS, nilaiUAS, nilaiAkhir;

    Penilaian(Mahasiswa m, MataKuliah mk, double nilaiTugas, double nilaiUTS, double nilaiUAS) {
        this.mahasiswa = m;
        this.mataKuliah = mk;
        this.nilaiTugas = nilaiTugas;
        this.nilaiUTS = nilaiUTS;
        this.nilaiUAS = nilaiUAS;
        hitungNilaiAkhir();
    }

    void hitungNilaiAkhir() {
        nilaiAkhir = (nilaiTugas * 0.3) + (nilaiUTS * 0.3) + (nilaiUAS * 0.4);
    }

    void tampilNilai() {
        System.out.printf("%-10s %-20s %-20s %-10s %-20s %-10.2f\n",
                mahasiswa.nim, mahasiswa.nama, mahasiswa.prodi,
                mataKuliah.kodeMk, mataKuliah.namaMk, nilaiAkhir);
    }

    // hanya untuk layout output
    static void tampilkanHeader() {
        System.out.printf("%-10s %-20s %-20s %-10s %-20s %-10s\n",
                "NIM", "Nama", "Prodi", "Kode MK", "Nama Mata Kuliah", "Nilai Akhir");
        System.out.println("-------------------------------------------------------------------------------------------------");
    }
}
