import java.util.Scanner;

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
    Mahasiswa11[] listMhs = new Mahasiswa11[5];
    int idx = 0;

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

    void bubbleSort() {
        for (int i = 0; i < listMhs.length - 1; i++) {
            for (int j = 0; j < listMhs.length - i - 1; j++) {
                if (listMhs[j].ipk < listMhs[j + 1].ipk) { 
                    Mahasiswa11 temp = listMhs[j];
                    listMhs[j] = listMhs[j + 1];
                    listMhs[j + 1] = temp;
                }
            }
        }
    }
    void selectionSort() {
        for (int i = 0; i < idx - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < idx; j++) {
                if (listMhs[j].ipk < listMhs[minIndex].ipk) {
                    minIndex = j;
                }
            }
            Mahasiswa11 temp = listMhs[minIndex];
            listMhs[minIndex] = listMhs[i];
            listMhs[i] = temp;
        }
    }
    void insertionSort() {
        for (int i = 1; i < idx; i++) {
            Mahasiswa11 temp = listMhs[i];
            int j = i;
            while (j > 0 && listMhs[j - 1].ipk > temp.ipk) {
                listMhs[j] = listMhs[j - 1];
                j--;
            }
            listMhs[j] = temp;
        }
    }
    
}

class MahasiswaDemo11 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Masukkan jumlah mahasiswa: ");
        int jumlah = scanner.nextInt();
        scanner.nextLine(); 

        MahasiswaBerprestasi11 list = new MahasiswaBerprestasi11();
        for (int i = 0; i < jumlah; i++) {
            System.out.println();
            System.out.println("Masukkan data mahasiswa ke-" + (i + 1) + ":");
            System.out.print("NIM  : ");
            String nim = scanner.nextLine();
            System.out.print("Nama : ");
            String nama = scanner.nextLine();
            System.out.print("Kelas: ");
            String kelas = scanner.nextLine();
            System.out.print("IPK  : ");
            double ipk = scanner.nextDouble();
            scanner.nextLine();

            Mahasiswa11 m = new Mahasiswa11(nim, nama, kelas, ipk);
            list.tambah(m);
        }

        System.out.println("\nData Mahasiswa sebelum sorting:");
        list.tampil();

        list.bubbleSort();
        System.out.println("\nData Mahasiswa setelah sorting berdasarkan IPK (DESC):");
        list.tampil();

        System.out.println("\nData Mahasiswa setelah sorting menggunakan SELECTION SORT (ASC):");
        list.selectionSort();
        list.tampil();

        System.out.println("Data yang sudah terurut menggunakan INSERTIN SORT (ASC)");
        list.insertionSort();
        list.tampil();

    }
}
