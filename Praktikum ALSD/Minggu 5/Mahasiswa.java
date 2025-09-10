import java.util.Scanner;

class Mahasiswa {
    String nama;
    String nim;
    int tahunMasuk;
    int nilaiUTS;
    int nilaiUAS;

    Mahasiswa(String nama, String nim, int tahunMasuk, int nilaiUTS, int nilaiUAS) {
        this.nama = nama;
        this.nim = nim;
        this.tahunMasuk = tahunMasuk;
        this.nilaiUTS = nilaiUTS;
        this.nilaiUAS = nilaiUAS;
    }
}
class NilaiMahasiswa {

    public static int cariMaxUTS(int[] uts, int left, int right) {
        if (left == right) {
            return uts[left];
        }
        int mid = (left + right) / 2;
        int maxLeft = cariMaxUTS(uts, left, mid);
        int maxRight = cariMaxUTS(uts, mid + 1, right);
        return Math.max(maxLeft, maxRight);
    }

    public static int cariMinUTS(int[] uts, int left, int right) {
        if (left == right) {
            return uts[left];
        }
        int mid = (left + right) / 2;
        int minLeft = cariMinUTS(uts, left, mid);
        int minRight = cariMinUTS(uts, mid + 1, right);
        return Math.min(minLeft, minRight);
    }

    public static double hitungRataRataUAS(int[] uas) {
        int total = 0;
        for (int nilai : uas) {
            total += nilai;
        }
        return (double) total / uas.length;
    }

    public static void main(String[] args) {
        Mahasiswa[] mahasiswa = {
            new Mahasiswa("Ahmad", "220101001", 2022, 78, 82),
            new Mahasiswa("Budi", "220101002", 2022, 85, 88),
            new Mahasiswa("Cindy", "220101003", 2021, 90, 87),
            new Mahasiswa("Dian", "220101004", 2021, 76, 79),
            new Mahasiswa("Eko", "220101005", 2023, 92, 95),
            new Mahasiswa("Fajar", "220101006", 2020, 88, 85),
            new Mahasiswa("Gina", "220101007", 2023, 80, 83),
            new Mahasiswa("Hadi", "220101008", 2020, 82, 84)
        };
        int[] nilaiUTS = new int[mahasiswa.length];
        int[] nilaiUAS = new int[mahasiswa.length];

        for (int i = 0; i < mahasiswa.length; i++) {
            nilaiUTS[i] = mahasiswa[i].nilaiUTS;
            nilaiUAS[i] = mahasiswa[i].nilaiUAS;
        }
        int maxUTS = cariMaxUTS(nilaiUTS, 0, nilaiUTS.length - 1);
        int minUTS = cariMinUTS(nilaiUTS, 0, nilaiUTS.length - 1);
        double rataUAS = hitungRataRataUAS(nilaiUAS);

        System.out.println("Nilai UTS tertinggi (Divide and Conquer): " + maxUTS);
        System.out.println("Nilai UTS terendah (Divide and Conquer): " + minUTS);
        System.out.printf("Rata-rata nilai UAS (Brute Force): %.2f\n", rataUAS);
    }
}