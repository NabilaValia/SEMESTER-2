import java.util.Scanner;

public class SiakadMain {
    static Mahasiswa[] daftarMahasiswa = new Mahasiswa[3];
    static MataKuliah[] daftarMataKuliah = new MataKuliah[3];
    static Penilaian[] daftarPenilaian = new Penilaian[5];

    static void data() {
        Mahasiswa m1 = new Mahasiswa("22001", "Ali Rahman", "Informatika");
        Mahasiswa m2 = new Mahasiswa("22002", "Budi Santoso", "Informatika");
        Mahasiswa m3 = new Mahasiswa("22003", "Citra Dewi", "Sistem Informasi");

        MataKuliah mk1 = new MataKuliah("MK001", "Struktur Data", 3);
        MataKuliah mk2 = new MataKuliah("MK002", "Basis Data", 3);
        MataKuliah mk3 = new MataKuliah("MK003", "Desain Web", 2);

        daftarMahasiswa[0] = m1;
        daftarMahasiswa[1] = m2;
        daftarMahasiswa[2] = m3;

        daftarMataKuliah[0] = mk1;
        daftarMataKuliah[1] = mk2;
        daftarMataKuliah[2] = mk3;

        daftarPenilaian[0] = new Penilaian(m1, mk1, 80, 85, 90);
        daftarPenilaian[1] = new Penilaian(m1, mk2, 60, 75, 70);
        daftarPenilaian[2] = new Penilaian(m2, mk1, 75, 70, 80);
        daftarPenilaian[3] = new Penilaian(m3, mk2, 85, 90, 95);
        daftarPenilaian[4] = new Penilaian(m3, mk3, 80, 90, 65);
    }
    public static void main(String[] args) {
        data();
        Scanner sc = new Scanner(System.in);
        int menu;

        do {
            System.out.println("========= SISTEM INFORMASI AKADEMIK =========");
            System.out.println("1. Tampilkan Daftar Mahasiswa");
            System.out.println("2. Tampilkan Daftar Mata Kuliah");
            System.out.println("3. Tampilkan Data Penilaian");
            System.out.println("4. Urutkan Mahasiswa Berdasarkan Nilai Akhir");
            System.out.println("5. Cari Mahasiswa Bedasarkan NIM");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu: ");
            menu = sc.nextInt();

            switch (menu) {
                case 1:
                    Menu.tampilkanDaftarMahasiswa(daftarMahasiswa);
                    break;
                case 2:
                    System.out.println("\nDaftar Mata Kuliah:");
                    MataKuliah.tampilHeader();
                    for (MataKuliah mk : daftarMataKuliah) {
                        mk.tampilMataKuliah();
                        System.out.println();
                    }
                    break;
                case 3:
                    Menu.tampilkanDataPenilaian(daftarPenilaian);
                    break;
                case 4:
                    System.out.print("Pilih urutan (asc/desc): ");
                    String urutan = sc.next().toLowerCase();
                    boolean ascending = urutan.equals("asc");
                    Menu.urutkanNilai(daftarMahasiswa, daftarPenilaian, ascending);
                    break;
                case 5:
                    System.out.print("Masukkan NIM: ");
                    String nim = sc.next();
                    Menu.cariMahasiswa(daftarMahasiswa, nim);
                    break;
            }
        } while (menu != 0);
        System.out.println("Terimakasih!");
        sc.close();
    }
}
