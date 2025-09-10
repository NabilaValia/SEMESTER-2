import java.util.Scanner;

class Dosen11 {
    String kode;
    String nama;
    boolean jenisKelamin;
    int usia;

    public Dosen11(String kd, String name, boolean jk, int age) {
        this.kode = kd;
        this.nama = name;
        this.jenisKelamin = jk;
        this.usia = age;
    }
    public void tampil() {
        System.out.println();
        System.out.println("---------------------");
        System.out.println("Kode         : " + kode );
        System.out.println("Nama         :" + nama);
        System.out.println("Jenis Kelamin: " + (jenisKelamin ? "Laki-laki" : "Perempuan"));
        System.out.println("Usia         : " + usia);
    }
}
class DataDosen {
    Dosen11[] dataDosen = new Dosen11[10];
    int idx = 0;

    public void tambah(Dosen11 dsn) {
        if (idx < dataDosen.length) {
            dataDosen[idx] = dsn;
            idx++;
        } else {
            System.out.println("Data dosen penuh");
        }
    }
    public void tampil() {
        for (int i = 0; i < idx; i++) {
            dataDosen[i].tampil();
        }
    }
    public void sortingASC() {
        for (int i = 0; i < idx - 1; i++) {
            for (int j = 0; j < idx - i - 1; j++) {
                if (dataDosen[j].usia > dataDosen[j + 1].usia) {
                    Dosen11 temp = dataDosen[j];
                    dataDosen[j] = dataDosen[j + 1];
                    dataDosen[j + 1] = temp;
                }
            }
        }
    }

    public void sortingDSC() {
        for (int i = 0; i < idx - 1; i++) {
            int maxIdx = i;
            for (int j = i + 1; j < idx; j++) {
                if (dataDosen[j].usia > dataDosen[maxIdx].usia) {
                    maxIdx = j;
                }
            }
            Dosen11 temp = dataDosen[maxIdx];
            dataDosen[maxIdx] = dataDosen[i];
            dataDosen[i] = temp;
        }
    }
}

public class DosenDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        DataDosen data = new DataDosen();
        int pilihan;

        do {
            System.out.println("\n==== Menu ====");
            System.out.println("1. Tambah Data Dosen");
            System.out.println("2. Tampilkan Data Dosen");
            System.out.println("3. Sorting Usia ASC (Bubble Sort)");
            System.out.println("4. Sorting Usia DSC (Selection Sort)");
            System.out.println("5. Keluar");
            System.out.print("Pilih menu: ");
            pilihan = sc.nextInt();

            switch (pilihan) {
                case 1:
                    System.out.println("--------------------------");
                    System.out.print("Masukkan Kode               : ");
                    String kode = sc.next();
                    sc.nextLine(); 
                    System.out.print("Masukkan Nama               : ");
                    String nama = sc.nextLine(); 
                    System.out.print("Masukkan Jenis Kelamin (L/P): ");
                    char jkInput = sc.next().charAt(0);
                    boolean jk = (jkInput == 'L' || jkInput == 'l'); 
                    System.out.print("Masukkan Usia               : ");
                    int usia = sc.nextInt();
                    data.tambah(new Dosen11(kode, nama, jk, usia));

                    break;
                case 2:
                    data.tampil();
                    break;
                case 3:
                    data.sortingASC();
                    System.out.println("Data telah diurutkan secara ASC!");
                    break;
                case 4:
                    data.sortingDSC();
                    System.out.println("Data telah diurutkan secara DSC!");
                    break;
                case 5:
                    System.out.println("Keluar...");
                    break;
                default:
                    System.out.println("Pilihan tidak valid!");
            }
        } while (pilihan != 5);
        sc.close();
    }
}
