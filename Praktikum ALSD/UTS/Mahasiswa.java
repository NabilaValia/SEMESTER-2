import java.util.ArrayList;  
import java.util.Collections;  
import java.util.Comparator;  
import java.util.Scanner;  

class Mahasiswa {  
    String NIM;  
    String nama;  
    String prodi;  

    public Mahasiswa(String NIM, String nama, String prodi) {  
        this.NIM = NIM;  
        this.nama = nama;  
        this.prodi = prodi;  
    }  
    public void tampilMahasiswa() {  
        System.out.println("NIM: " + NIM + " | Nama: " + nama + " | Prodi: " + prodi);  
    }  
}  

class MataKuliah {  
    String kodeMK;  
    String namaMK;  
    int sks;  

    public MataKuliah(String kodeMK, String namaMK, int sks) {  
        this.kodeMK = kodeMK;  
        this.namaMK = namaMK;  
        this.sks = sks;  
    }  
    public void tampilMataKuliah() {  
        System.out.println("Kode MK: " + kodeMK + " | Nama MK: " + namaMK + " | SKS: " + sks);  
    }  
}  

class Penilaian {  
    Mahasiswa mahasiswa;  
    MataKuliah mataKuliah;  
    double nilaiTugas, nilaiUTS, nilaiUAS;  

    public Penilaian(Mahasiswa mahasiswa, MataKuliah mataKuliah, double nilaiTugas, double nilaiUTS, double nilaiUAS) {  
        this.mahasiswa = mahasiswa;  
        this.mataKuliah = mataKuliah;  
        this.nilaiTugas = nilaiTugas;  
        this.nilaiUTS = nilaiUTS;  
        this.nilaiUAS = nilaiUAS;  
    }  
    public double hitungNilaiAkhir() {  
        return (0.3 * nilaiTugas) + (0.3 * nilaiUTS) + (0.4 * nilaiUAS);  
    }  
    public void tampilNilaiAkhir() {  
        System.out.println("Nilai Akhir: " + hitungNilaiAkhir());  
    }  
}  
