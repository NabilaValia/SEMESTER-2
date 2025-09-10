import java.util.Scanner;
import java.util.ArrayList;
import java.util.HashMap;

public class PraktikumArray11 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ArrayList<Matakuliah> daftarMatakuliah = new ArrayList<>();
        HashMap<String, Double> nilaiHuruf = new HashMap<>();

        nilaiHuruf.put("A", 4.0);
        nilaiHuruf.put("B+", 3.5);
        nilaiHuruf.put("B", 3.0);
        nilaiHuruf.put("C+", 2.5);
        nilaiHuruf.put("C", 2.0);
        nilaiHuruf.put("D", 1.0);
        nilaiHuruf.put("E", 0.0);

        System.out.println("============================");
        System.out.println("Program Menghitung IP Semester");
        System.out.println("============================");

        for (int i = 1; i <= 8; i++) {
            System.out.print("masukkan nilai Angka untuk MK ");
            switch (i) {
                case 1: System.out.print("Pancasila: "); break;
                case 2: System.out.print("Konsep Teknologi Informasi: "); break;
                case 3: System.out.print("Critical Thinking dan Problem Solving: "); break;
                case 4: System.out.print("Matermatika Dasar: "); break;
                case 5: System.out.print("Bahasa Inggris: "); break;
                case 6: System.out.print("Dasar Pemrograman: "); break;
                case 7: System.out.print("Praktikum Dasar Pemrograman: "); break;
                case 8: System.out.print("Keselamatan dan Kesehatan Kerja: "); break;
            }
            double nilaiAngka = input.nextDouble();
            String namaMK = "";
            switch (i) {
                case 1: namaMK = "Pancasila"; break;
                case 2: namaMK = "Konsep Teknologi Informasi"; break;
                case 3: namaMK = "Critical Thinking dan Problem Solving"; break;    
                case 4: namaMK = "Matermatika Dasar"; break;
                case 5: namaMK = "Bahasa Inggris"; break;
                case 6: namaMK = "Dasar Pemrograman"; break;
                case 7: namaMK = "Praktikum Dasar Pemrograman"; break;
                case 8: namaMK = "Keselamatan dan Kesehatan Kerja"; break;
            }
            String nilaiHurufStr = "";
            double bobotNilai = 0;
            if (nilaiAngka >= 80) {
                nilaiHurufStr = "A";
                bobotNilai = nilaiHuruf.get("A");
            } else if (nilaiAngka >= 73) {
                nilaiHurufStr = "B+";
                bobotNilai = nilaiHuruf.get("B+");
            } else if (nilaiAngka >= 65) {
                nilaiHurufStr = "B";
                bobotNilai = nilaiHuruf.get("B");
            } else if (nilaiAngka >= 60) {
                nilaiHurufStr = "C+";
                bobotNilai = nilaiHuruf.get("C+");
            } else if (nilaiAngka >= 50) {
                nilaiHurufStr = "C";
                bobotNilai = nilaiHuruf.get("C");
            } else if (nilaiAngka >= 39) {
                nilaiHurufStr = "D";
                bobotNilai = nilaiHuruf.get("D");
            } else {
                nilaiHurufStr = "E";
                bobotNilai = nilaiHuruf.get("E");
            }
            daftarMatakuliah.add(new Matakuliah(namaMK, nilaiAngka, nilaiHurufStr, bobotNilai));
        }
        
        System.out.println("============================");
        System.out.println("hasil Konversi Nilai");
        System.out.println("============================");
        System.out.printf("%-60s %-15s %-15s %-15s\n", "MK", "Nilai Angka", "Nilai Huruf", "Bobot Nilai");
        for (Matakuliah matakuliah : daftarMatakuliah) {
            System.out.printf("%-60s %-15.2f %-15s %-15.2f\n", matakuliah.getNamaMatakuliah(),
                    matakuliah.getNilaiAngka(), matakuliah.getNilaiHuruf(), matakuliah.getBobotNilai());
        }
        double ipSemester = hitungIP(daftarMatakuliah);
        int totalSKS = 8; 
        System.out.println("============================");
        System.out.println("Jumlah SKS : " + totalSKS); 
        System.out.println("IP : " + String.format("%.2f", ipSemester));
    }
    static double hitungIP(ArrayList<Matakuliah> daftarMatakuliah) {
        double totalNilai = 0;
        int totalSKS = 8; 
        for (Matakuliah matakuliah : daftarMatakuliah) {
            totalNilai += matakuliah.getBobotNilai();
        }
        return totalNilai / totalSKS;
    }
}
class Matakuliah {
    private String namaMatakuliah;
    private double nilaiAngka;
    private String nilaiHuruf;
    private double bobotNilai;

    public Matakuliah(String namaMatakuliah, double nilaiAngka, String nilaiHuruf, double bobotNilai) {
        this.namaMatakuliah = namaMatakuliah;
        this.nilaiAngka = nilaiAngka;
        this.nilaiHuruf = nilaiHuruf;
        this.bobotNilai = bobotNilai;
    }

    public String getNamaMatakuliah() {
        return namaMatakuliah;
    }

    public double getNilaiAngka() {
        return nilaiAngka;
    }

    public String getNilaiHuruf() {
        return nilaiHuruf;
    }

    public double getBobotNilai() {
        return bobotNilai;
    }
}
