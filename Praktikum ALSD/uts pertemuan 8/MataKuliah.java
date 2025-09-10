public class MataKuliah {
    String kodeMk, namaMk;
    int sks;

    //Menu 2 (menampilkan daftra mata kuliah)
    MataKuliah(String kodeMk, String namaMk, int sks) {
        this.kodeMk = kodeMk;
        this.namaMk = namaMk;
        this.sks = sks;
    }

    void tampilMataKuliah() {
        System.out.printf("%-10s %-20s %-10d\n", kodeMk, namaMk, sks);
    }

    static void tampilHeader() {
        System.out.printf("%-10s %-20s %-10s\n", "Kode MK", "Nama Mata Kuliah", "SKS");
        System.out.println("------------------------------------");
    }
}
