import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

public class KlinikMain11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        LinkedList11 antrian = new LinkedList11();
        Queue11 transaksi = new Queue11(20);

        // Data pasien array
        Pasien11[] pasienList = {
            new Pasien11("Ariel Tatum", "12345", "Demam"),
            new Pasien11("Rayyanza Malik", "67890", "Flu"),
            new Pasien11("Ueno Natsuki", "11121", "Flu"),
            new Pasien11("Sebastian Teddy", "13141", "Sakit Gigi"),
            new Pasien11("Abe Cekut", "15161", "Demam"),
            new Pasien11("Thoriq Halilintar", "71819", "Demam"),
            new Pasien11("Aaliyah Massaid", "20212", "Flu"),
            new Pasien11("Sal Priadi", "22232", "Flu"),
            new Pasien11("Kamari Sky", "42526", "Sakit Gigi"),
            new Pasien11("Ueno Ritsuki", "27282", "Sakit gigi")
        };

        for (Pasien11 p : pasienList) {
            antrian.tambah(p);
        }

        // Data dokter array
        Dokter11[] dokters = {
            new Dokter11("001", "Kamila Jaidi1"),
            new Dokter11("002", "Farhadi Bagas"),
            new Dokter11("003", "Lila Kinanthi"),
            new Dokter11("004", "Deswita Cantika"),
            new Dokter11("005", "Jainudin Kurnadi")
        };

        int pilihan;
        do {
            System.out.println("\n==== SISTEM ANTRIAN KLINIK ====");
            System.out.println("1. Tambah Pasien ke Antrian");
            System.out.println("2. Lihat Antrian");
            System.out.println("3. Layani Pasien");
            System.out.println("4. Cek Sisa Antrian Pasien");
            System.out.println("5. Lihat Riwayat Transaksi");
            System.out.println("6. Rekap Keluhan Pasien");
            System.out.println("7. Rekap Pelayanan Dokter");
            System.out.println("0. Keluar");
            System.out.println("=================================");
            System.out.print("Pilih Menu: ");
        
            pilihan = sc.nextInt();

            switch (pilihan) {
                case 1:
                    System.out.println(">> Menambahkan daftar pasien ke antrian:");
                    System.out.println("+----+----------------------+------------+----------------------+");
                    System.out.printf("| %-2s | %-20s | %-10s | %-20s |%n", "No", "Nama", "NIK", "Keluhan");
                    System.out.println("+----+----------------------+------------+----------------------+");

                    NodePasien11 current = antrian.head;
                    int nomor = 1;
                    while (current != null) {
                        System.out.printf("| %-2d | %-20s | %-10s | %-20s |%n",
                            nomor, current.data.nama, current.data.nik, current.data.keluhan);
                        current = current.next;
                        nomor++;
                    }
                    System.out.println("+----+----------------------+------------+----------------------+");
                    break;
                case 2:
                    // Deklarasi Variabel Array
                    System.out.println("\n=== Antrian Pasien (ASC) ===");
                    Pasien11[] daftar = new Pasien11[antrian.hitungSisa()];
                    NodePasien11 node = antrian.head;
                    int i = 0;
                    while (node != null) {
                        daftar[i] = node.data;
                        node = node.next;
                        i++;
                    }
                    // Bubble Sort berdasarkan nama pasien ASC dari sedikit ke banyak
                    for (int j = 0; j < daftar.length - 1; j++) {  // Loop
                        for (int k = 0; k < daftar.length - j - 1; k++) {
                            if (daftar[k].nama.compareToIgnoreCase(daftar[k + 1].nama) > 0) { // digunakan untuk membandingkan 2 string tanpa memperhatikan huruf kapital
                                Pasien11 temp = daftar[k]; // penukaran objek nama, nik, keluhan dan data lainnya tetap bersama-sama
                                daftar[k] = daftar[k + 1];
                                daftar[k + 1] = temp;
                            }
                        }
                    }
                    // Menampilkan Hasilnya
                    System.out.println("+----+----------------------+------------+----------------------+");
                    System.out.printf("| %-2s | %-20s | %-10s | %-20s |%n", "No", "Nama", "NIK", "Keluhan");
                    System.out.println("+----+----------------------+------------+----------------------+");

                    for (int j = 0; j < daftar.length; j++) {
                        System.out.printf("| %-2d | %-20s | %-10s | %-20s |%n",
                            j + 1, daftar[j].nama, daftar[j].nik, daftar[j].keluhan);
                    }
                    System.out.println("+----+----------------------+------------+----------------------+");
                    break;
               case 3:
                    if (!antrian.isEmpty()) {
                        Pasien11 pasienDilayani = antrian.layani();

                        System.out.println("Pasien " + pasienDilayani.nama + " dipanggil");
                        System.out.println("-- Daftar Dokter --");
                        System.out.println("+------------+----------------------+");
                        System.out.printf("| %-10s | %-20s |%n", "ID Dokter", "Nama Dokter");
                        System.out.println("+------------+----------------------+");
                        for (Dokter11 d : dokters) {
                            System.out.printf("| %-10s | %-20s |%n", d.id, d.nama);
                        }
                        System.out.println("+------------+----------------------+");

                        System.out.print("\nMasukkan ID Dokter: ");
                        sc.nextLine(); 
                        String idDokter = sc.nextLine();
                        Dokter11 dokter = null;
                        for (Dokter11 d : dokters) {
                            if (d.id.equals(idDokter)) {
                                dokter = d;
                                break;
                            }
                        }
                        if (dokter == null) {
                            System.out.println("Dokter tidak ditemukan!");
                            break;
                        }
                        System.out.print("Masukkan Durasi Layanan (jam): ");
                        int jam = sc.nextInt();
                        int biaya = jam * 50000;

                        System.out.println();
                        System.out.println("ID Dokter      : " + dokter.id);
                        System.out.println("Nama Dokter    : " + dokter.nama);
                        System.out.println("Durasi Layanan : " + jam);
                        System.out.println("-------------------------------");
                        System.out.println("Transaksi layanan berhasil:");
                        System.out.println("Nama Pasien    : " + pasienDilayani.nama);
                        System.out.println("NIK            : " + pasienDilayani.nik);
                        System.out.println("Keluhan        : " + pasienDilayani.keluhan);
                        System.out.println("ID Dokter      : " + dokter.id);
                        System.out.println("Nama Dokter    : " + dokter.nama);
                        System.out.println("Durasi         : " + jam + " jam");
                        System.out.println("Biaya Layanan  : Rp " + biaya);
                        System.out.println("-------------------------------");

                        transaksi.enqueue(new TransaksiLayanan11(
                            pasienDilayani.nama, pasienDilayani.nik, pasienDilayani.keluhan,
                            dokter.id, dokter.nama, jam, biaya
                        ));
                    } else {
                        System.out.println("Antrian kosong.");
                    }
                    break;
                case 4:
                    System.out.println("Sisa antrian pasien: " + antrian.hitungSisa());
                    break;
                case 5:
                    transaksi.tampilkan();
                    break;
                case 6:
                // Deklarasi Variabel Array
                    System.out.println("\n=== Rekap Keluhan Pasien (DESC) ===");
                    String[] keluhanUnik = new String[20];
                    int[] jumlah = new int[20];
                    int count = 0;

                    for (int x = 0; x < transaksi.size; x++) { 
                        String keluhan = transaksi.data[x].keluhan;
                        boolean ditemukan = false;
                        for (int y = 0; y < count; y++) {  
                            if (keluhanUnik[y].equalsIgnoreCase(keluhan)) {  // Pengecekan kondisi
                                jumlah[y]++;
                                ditemukan = true;
                                break;
                            }
                        }
                        if (!ditemukan) {
                            keluhanUnik[count] = keluhan;
                            jumlah[count] = 1;
                            count++;
                        }
                    }
                    // Bubble Sort DESC pengurutan dari terbanyak ke yang paling sedikit
                    for (int a = 0; a < count - 1; a++) { // Looping 
                        for (int b = 0; b < count - a - 1; b++) { 
                            if (jumlah[b] < jumlah[b + 1]) {
                                int tempJ = jumlah[b];
                                jumlah[b] = jumlah[b + 1];
                                jumlah[b + 1] = tempJ;

                                String tempK = keluhanUnik[b];
                                keluhanUnik[b] = keluhanUnik[b + 1];
                                keluhanUnik[b + 1] = tempK;
                            }
                        }
                    }
                    // Menampilkan  Hasil nya
                        System.out.println("+----+-------------------+--------+");
                        System.out.printf("| %-2s | %-17s | %-6s |%n", "No", "Keluhan", "Jumlah");
                        System.out.println("+----+-------------------+--------+");
                          for (int j = 0; j < count; j++) {
                            System.out.printf("| %-2d | %-17s | %-6d |%n", j + 1, keluhanUnik[j], jumlah[j]);
                            }
                            System.out.println("+----+-------------------+--------+");
                            break;
                 case 7:
                        // Deklarasi Variabel Array
                        System.out.println("\n=== Rekap Pelayanan Dokter (ASC) ===");
                        String[] idDokter = new String[20];
                        String[] namaDokter = new String[20];
                        int[] jumlahPelayanan = new int[20];
                        int total = 0;

                        for (int x = 0; x < transaksi.size; x++) {
                            String id = transaksi.data[x].idDokter;
                            String nama = transaksi.data[x].namaDokter;
                            boolean ditemukan = false;
                            for (int y = 0; y < total; y++) {
                                if (idDokter[y].equalsIgnoreCase(id)) {
                                    jumlahPelayanan[y]++;
                                    ditemukan = true;
                                    break;
                                }
                            }
                            if (!ditemukan) {
                                idDokter[total] = id;
                                namaDokter[total] = nama;
                                jumlahPelayanan[total] = 1;
                                total++;
                            }
                        }

                        // Sorting Bubble ASC berdasarkan jumlah pelayanan
                        for (int a = 0; a < total - 1; a++) {
                            for (int b = 0; b < total - a - 1; b++) {
                                if (jumlahPelayanan[b] > jumlahPelayanan[b + 1]) {
                                    int tempJ = jumlahPelayanan[b];
                                    jumlahPelayanan[b] = jumlahPelayanan[b + 1];
                                    jumlahPelayanan[b + 1] = tempJ;

                                    String tempID = idDokter[b];
                                    idDokter[b] = idDokter[b + 1];
                                    idDokter[b + 1] = tempID;

                                    String tempNama = namaDokter[b];
                                    namaDokter[b] = namaDokter[b + 1];
                                    namaDokter[b + 1] = tempNama;
                                }
                            }
                        }
                        // Menampilkan dokter yang melayani pasien
                        System.out.println("+----+----------------------+--------+");
                        System.out.printf("| %-2s | %-20s | %-6s |%n", "No", "Nama Dokter", "Jumlah");
                        System.out.println("+----+----------------------+--------+");
                        for (int j = 0; j < total; j++) {
                            System.out.printf("| %-2d | %-20s | %-6d |%n", j + 1, namaDokter[j], jumlahPelayanan[j]);
                        }
                        System.out.println("+----+----------------------+--------+");

                        // Tambahan: Menampilkan dokter yang tidak laku
                       System.out.println("\n=== Dokter yang Belum Melayani Pasien ===");
                        System.out.println("+----------------------+------------+");
                        System.out.printf("| %-20s | %-10s |%n", "Nama Dokter", "ID");
                        System.out.println("+----------------------+------------+");

                        boolean adaDokterTidakLaku = false;
                        for (Dokter11 d : dokters) {
                            boolean pernahMelayani = false;
                            for (int a = 0; a < total; a++) {
                                if (d.id.equalsIgnoreCase(idDokter[a])) {
                                    pernahMelayani = true;
                                    break;
                                }
                            }
                            if (!pernahMelayani) {
                                System.out.printf("| %-20s | %-10s |%n", d.nama, d.id);
                                adaDokterTidakLaku = true;
                            }
                        }
                        System.out.println("+----------------------+------------+");

                        if (!adaDokterTidakLaku) {
                            System.out.println("Semua dokter sudah melayani pasien.");
                        }
                        break;
                 case 0:
                    System.out.println("Terima kasih telah memakai layanan kami!");
                    break;
                default:
                    System.out.println("Pilihan tidak valid.");
            }
        } while (pilihan != 0);
    }
}

