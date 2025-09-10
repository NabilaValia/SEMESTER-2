 import java.util.Scanner;  
import java.util.ArrayList;
import java.util.Collections;  
import java.util.Comparator;  

public class MahasiswaMain {  
    static ArrayList<Mahasiswa> mahasiswaList = new ArrayList<>();  
    static ArrayList<MataKuliah> mataKuliahList = new ArrayList<>();  
    static ArrayList<Penilaian> penilaianList = new ArrayList<>();  
    static Scanner scanner = new Scanner(System.in);  
    public static void main(String[] args) {   
        initializeData();  

        boolean exit = false;  
        while (!exit) {  
            System.out.println();
            System.out.println("=== MENU SISTEM AKADEMIK ===");  
            System.out.println("1. Tampilkan Daftar Mahasiswa");  
            System.out.println("2. Tampilkan Daftar Mata Kuliah");  
            System.out.println("3. Tampilkan Data Penilaian");  
            System.out.println("4. Urutkan Mahasiswa Berdasarkan Nilai Akhir");  
            System.out.println("5. Cari Mahasiswa Berdasarkan NIM");  
            System.out.println("0. Keluar");  
            System.out.print("Pilih menu: ");  
            int choice = scanner.nextInt();  
            switch (choice) {  
                case 1:  
                    tampilMahasiswa();  
                    break;  
                case 2:  
                    tampilMataKuliah();  
                    break;  
                case 3:  
                    tampilDataPenilaian();  
                    break;  
                case 4:  
                    urutkanMahasiswaBerdasarkanNilai();  
                    break;  
                case 5:  
                    cariMahasiswaBerdasarkanNIM();  
                    break;  
                case 0:  
                    exit = true;  
                    break;  
                default:  
                    System.out.println("Pilihan tidak valid.");  
            }  
        }  
        scanner.close();  
    }  

    static void initializeData() {  
        Mahasiswa m1 = new Mahasiswa("22001", "Ali Rahman", "Informatika");  
        Mahasiswa m2 = new Mahasiswa("22002", "Budi Santoso", "Informatika");  
        Mahasiswa m3 = new Mahasiswa("22003", "Citra Dewi", "Sistem Informasi Bisnis");  

        mahasiswaList.add(m1);  
        mahasiswaList.add(m2);  
        mahasiswaList.add(m3);  

        MataKuliah mk1 = new MataKuliah("MK001", "Struktur Data", 3);  
        MataKuliah mk2 = new MataKuliah("MK002", "Basis Data", 3);  
        MataKuliah mk3 = new MataKuliah("MK003", "Desain Web", 3);  

        mataKuliahList.add(mk1);  
        mataKuliahList.add(mk2);  
        mataKuliahList.add(mk3);  
        
        Penilaian p1 = new Penilaian(m1, mk1, 80, 85, 90);  
        Penilaian p2 = new Penilaian(m1, mk2, 60, 75, 70);  
        Penilaian p3 = new Penilaian(m2, mk1, 75, 70, 80);  
        Penilaian p4 = new Penilaian(m3, mk2, 85, 90, 95);  
        Penilaian p5 = new Penilaian(m3, mk3, 80, 90, 65);  

        penilaianList.add(p1);  
        penilaianList.add(p2);  
        penilaianList.add(p3);  
        penilaianList.add(p4);  
        penilaianList.add(p5);  
    }  

    static void tampilMahasiswa() {  
        for (Mahasiswa m : mahasiswaList) {  
            m.tampilMahasiswa();  
        }  
    }  
    static void tampilMataKuliah() {  
        System.out.println();
        System.out.println("Daftar Mata Kuliah:");  
        for (MataKuliah mk : mataKuliahList) {  
            System.out.println("Kode MK: " + mk.kodeMK + " | Nama: " + mk.namaMK + " | SKS: " + mk.sks);  
        }  
    }  

    static void tampilDataPenilaian() {  
        for (Penilaian p : penilaianList) {  
            System.out.print("Mahasiswa: " + p.mahasiswa.nama + " | ");  
            System.out.print("Mata Kuliah: " + p.mataKuliah.namaMK + " | ");  
            p.tampilNilaiAkhir();  
        }  
    }  

    static void urutkanMahasiswaBerdasarkanNilai() {  
        Collections.sort(penilaianList, Comparator.comparing(Penilaian::hitungNilaiAkhir).reversed());  
        System.out.println("Mahasiswa Urut Berdasarkan Nilai Akhir:");  
        for (Penilaian p : penilaianList) {  
            System.out.print("Mahasiswa: " + p.mahasiswa.nama + " | Nilai Akhir: " + p.hitungNilaiAkhir() + "\n");  
        }  
    }  

    static void cariMahasiswaBerdasarkanNIM() {  
        System.out.print("Masukkan NIM mahasiswa yang dicari: ");  
        String nimCari = scanner.next();  
        boolean found = false;  
        for (Mahasiswa m : mahasiswaList) {  
            if (m.NIM.equals(nimCari)) {  
                System.out.println("Mahasiswa Ditemukan: NIM: " + m.NIM + " | Nama: " + m.nama + " | Prodi: " + m.prodi);  
                found = true;  
                break;  
            }  
        }  
        if (!found) {  
            System.out.println("Mahasiswa tidak ditemukan.");  
        }  
    }  
}  