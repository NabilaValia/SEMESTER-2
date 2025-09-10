import java.util.Scanner;
import java.util.Arrays;
import java.util.Comparator;

class Mahasiswa11 {
    String nama;
    String nim;
    String kelas;
    double ipk;

    Mahasiswa11(String nim, String nama, String kelas, double ipk) {
        this.nim = nim;
        this.nama = nama;
        this.kelas = kelas;
        this.ipk = ipk;
    }

    void tampilInformasi() {
        System.out.println("NIM  : " + nim);
        System.out.println("Nama : " + nama);
        System.out.println("Kelas: " + kelas);
        System.out.println("IPK  : " + ipk);
        System.out.println("--------------------------");
    }
}

class MahasiswaBerprestasi11 {
    Mahasiswa11[] listMhs;
    int idx = 0;
    MahasiswaBerprestasi11(int jumlahMahasiswa) {
        listMhs = new Mahasiswa11[jumlahMahasiswa];
    }
    void tambah(Mahasiswa11 m) {
        if (idx < listMhs.length) {
            listMhs[idx] = m;
            idx++;
        } else {
            System.out.println("Data sudah penuh!");
        }
    }
    void tampil() {
        for (Mahasiswa11 m : listMhs) {
            if (m != null) {
                m.tampilInformasi();
            }
        }
    }
    int findBinarySearch(double cari, int left, int right) {
        int mid;
        if (right >= left) {
            mid = left + (right - left) / 2;
            if (cari == listMhs[mid].ipk) {
                return mid;
            } else if (listMhs[mid].ipk > cari) {
                return findBinarySearch(cari, left, mid - 1);
            } else {
                return findBinarySearch(cari, mid + 1, right);
            }
        }
        return -1;
    }
    void tampilPosisi(double x, int pos) {
        if (pos != -1) {
            System.out.println("Data mahasiswa dengan IPK: " + x + " ditemukan pada indeks " + pos);
        } else {
            System.out.println("Data " + x + " tidak ditemukan");
        }
    }
    void tampilDataSearch(double x, int pos) {
        if (pos != -1) {
            System.out.println("NIM   : " + listMhs[pos].nim);
            System.out.println("Nama  : " + listMhs[pos].nama);
            System.out.println("Kelas : " + listMhs[pos].kelas);
            System.out.println("IPK   : " + listMhs[pos].ipk);
        } else {
            System.out.println("Data mahasiswa dengan IPK " + x + " tidak ditemukan");
        }
    }
}

class MahasiswaDemo11 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Masukkan jumlah mahasiswa: ");
        int jumMhs = scanner.nextInt();
        scanner.nextLine(); 

        MahasiswaBerprestasi11 list = new MahasiswaBerprestasi11(jumMhs);
        for (int i = 0; i < jumMhs; i++) {
            System.out.println("\nMasukkan Data Mahasiswa ke-" + (i + 1));
            System.out.print("NIM   : ");
            String nim = scanner.nextLine();
            System.out.print("Nama  : ");
            String nama = scanner.nextLine();
            System.out.print("Kelas : ");
            String kelas = scanner.nextLine();
            System.out.print("IPK   : ");
            double ipk = scanner.nextDouble();
            scanner.nextLine();  

            list.tambah(new Mahasiswa11(nim, nama, kelas, ipk));
        }
        Arrays.sort(list.listMhs, Comparator.comparingDouble(m -> m.ipk));

        System.out.println("\n--------------------------");
        System.out.println("\nPencarian data");
        System.out.println("--------------------------");
        System.out.print("Masukkan IPK mahasiswa yang dicari: ");
        double cari = scanner.nextDouble();

        System.out.println("\nMenggunakan binary searching:");
        int posisi2 = list.findBinarySearch(cari, 0, jumMhs - 1);
        list.tampilPosisi(cari, posisi2);
        list.tampilDataSearch(cari, posisi2);
    }
}
