import java.util.Scanner;
public class KlinikMain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        LinkedList antrian = new LinkedList();
        Queue riwayat = new Queue(100);

        int pilih;
        do {
            System.out.println("\n===== SISTEM ANTRIAN KLINIK =====");
            System.out.println("1. Tambah Pasien ke Antrian");
            System.out.println("2. Tampilkan Antrian");
            System.out.println("3. Layani Pasien");
            System.out.println("4. Cek Sisa Pasien");
            System.out.println("5. Tampilkan Riwayat Transaksi");
            System.out.println("6. Tampilkan Keluhan Terbanyak");
            System.out.println("0. Keluar");
            System.out.println("=================================");
            System.out.print("Pilih menu: ");
            pilih = sc.nextInt();
            sc.nextLine();

            switch (pilih) {
                case 1:
                    System.out.print("Nama Pasien : ");
                    String nama = sc.nextLine();
                    System.out.print("NIK         : ");
                    String nik = sc.nextLine();
                    System.out.print("Keluhan     : ");
                    String keluhan = sc.nextLine();
                    antrian.tambahAntrian(new Pasien(nama, nik, keluhan));
                    break;
                case 2:
                    System.out.println("Daftar Antrian Pasien:");
                    System.out.printf("%-5s %-20s %-20s %-20s%n", "No", "Nama", "NIK", "Keluhan");
                    antrian.tampilkanAntrian();
                    break;
                case 3:
                    Pasien p = antrian.layaniPasien();
                    if (p != null) {
                        System.out.print("ID Dokter      : ");
                        String id = sc.nextLine();
                        System.out.print("Nama Dokter    : ");
                        String namaDokter = sc.nextLine();
                        System.out.print("Durasi Layanan : ");
                        int durasi = sc.nextInt();
                        sc.nextLine();

                        Dokter d = new Dokter(id, namaDokter);
                        TransaksiLayanan t = new TransaksiLayanan(p, d, durasi);
                        riwayat.enqueue(t);
                        System.out.println("-----------------------------------");
                        System.out.println("Transaksi layanan berhasil:");
                        t.tampilkan();
                    }
                    break;
                case 4:
                    System.out.println("Jumlah pasien dalam antrian: " + antrian.hitungAntrian());
                    break;
                case 5:
                    riwayat.tampilkan();
                    break;
                case 6:
                    antrian.tampilkanKeluhanTerbanyak();
                    break;
                case 0:
                    System.out.println("Terima kasih telah memakai layanan kami!");
                    break;
                default:
                    System.out.println("Pilihan tidak valid.");
            }
        } while (pilih != 0);
        sc.close();
    }
}
