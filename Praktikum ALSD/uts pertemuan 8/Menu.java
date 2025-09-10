public class Menu {
    // Menu 1 (menampilkan daftar mahasiswa)
    public static void tampilkanDaftarMahasiswa(Mahasiswa[] daftarMahasiswa) {
        System.out.println("\nDaftar Mahasiswa:");
        System.out.printf("%-10s %-20s %-20s\n", "NIM", "Nama", "Prodi");
        System.out.println("------------------------------------------------");
        for (Mahasiswa m : daftarMahasiswa) {
            System.out.printf("%-10s %-20s %-20s\n", m.nim, m.nama, m.prodi);
        }
        System.out.println();
    }

    // Menu 3 (menampilkan data penilaian)
    public static void tampilkanDataPenilaian(Penilaian[] daftarPenilaian) {
        System.out.println("\nData Penilaian:");
        Penilaian.tampilkanHeader();
        for (Penilaian p : daftarPenilaian) {
            p.tampilNilai();
        }
        System.out.println();
    }

    // Menu 4 (sorting ascending atau descending)
    public static void urutkanNilai(Mahasiswa[] daftarMahasiswa, Penilaian[] daftarPenilaian, boolean ascending) {
        for (int i = 0; i < daftarPenilaian.length - 1; i++) {
            for (int j = 0; j < daftarPenilaian.length - i - 1; j++) {
                boolean perluTukar = ascending
                    ? daftarPenilaian[j].nilaiAkhir > daftarPenilaian[j + 1].nilaiAkhir
                    : daftarPenilaian[j].nilaiAkhir < daftarPenilaian[j + 1].nilaiAkhir;
            
                if (perluTukar) {
                    Penilaian temp = daftarPenilaian[j];
                    daftarPenilaian[j] = daftarPenilaian[j + 1];
                    daftarPenilaian[j + 1] = temp;
                }
            }
        }
    
        String arah = ascending ? "ascending" : "descending";
        System.out.println("Data diurutkan berdasarkan nilai akhir (" + arah + "):");
        Penilaian.tampilkanHeader();
        for (Penilaian p : daftarPenilaian) {
            p.tampilNilai();
        }
        System.out.println();
    }
    
    // Menu 5 (mencari mahasiswa)
    public static void cariMahasiswa(Mahasiswa[] daftar, String nim) {
        for (Mahasiswa m : daftar) {
            if (m.nim.equals(nim)) {
                System.out.println("Mahasiswa ditemukan:");
                System.out.println("---------------------------------------");

                m.tampilMahasiswa();
                return;
            }
        }
        System.out.println("Mahasiswa dengan NIM " + nim + " tidak ditemukan.");
    }
}
