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
        System.out.println("Kode         : " + kode);
        System.out.println("Nama         : " + nama);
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

    public Dosen11[] pencarianDataSequential(String nama) {
        Dosen11[] hasil = new Dosen11[idx];
        int count = 0;

        for (int i = 0; i < idx; i++) {
            if (dataDosen[i].nama.equalsIgnoreCase(nama)) {
                hasil[count] = dataDosen[i];
                count++;
            }
        }

        if (count > 1) {
            System.out.println("Peringatan! Terdapat lebih dari satu hasil pencarian.");
        }
        
        return count > 0 ? hasil : null;
    }

    public Dosen11 pencarianDataBinary(int usia) {
        sortingASC();
        int kiri = 0, kanan = idx - 1;

        while (kiri <= kanan) {
            int tengah = (kiri + kanan) / 2;

            if (dataDosen[tengah].usia == usia) {
                return dataDosen[tengah];
            } else if (dataDosen[tengah].usia < usia) {
                kiri = tengah + 1;
            } else {
                kanan = tengah - 1;
            }
        }
        return null;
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
            System.out.println("3. Cari Dosen berdasarkan Nama (Sequential Search)");
            System.out.println("4. Cari Dosen berdasarkan Usia (Binary Search)");
            System.out.println("5. Keluar");
            System.out.print("Pilih menu: ");
            pilihan = sc.nextInt();

            switch (pilihan) {
                case 1:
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
                    System.out.print("Masukkan Nama Dosen yang Dicari: ");
                    sc.nextLine();
                    String cariNama = sc.nextLine();
                    Dosen11[] hasilNama = data.pencarianDataSequential(cariNama);
                    if (hasilNama != null) {
                        for (Dosen11 d : hasilNama) {
                            if (d != null) {
                                d.tampil();
                            }
                        }
                    } else {
                        System.out.println("Dosen tidak ditemukan!");
                    }
                    break;
                case 4:
                    System.out.print("Masukkan Usia Dosen yang Dicari: ");
                    int cariUsia = sc.nextInt();
                    Dosen11 hasilUsia = data.pencarianDataBinary(cariUsia);
                    if (hasilUsia != null) {
                        hasilUsia.tampil();
                    } else {
                        System.out.println("Dosen tidak ditemukan!");
                    }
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
