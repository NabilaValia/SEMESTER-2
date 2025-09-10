public class LinkedList {
    Pasien head = null, tail = null;

    public void tambahAntrian(Pasien p) {
        if (head == null) {
            head = tail = p;
        } else {
            tail.next = p;
            tail = p;
        }
        System.out.println(">> Pasien " + p.nama + " ditambahkan ke antrian.");
    }

    public Pasien layaniPasien() {
        if (head == null) {
            System.out.println("Antrian kosong.");
            return null;
        }
        Pasien p = head;
        head = head.next;
        if (head == null) tail = null;
        return p;
    }

    public void tampilkanAntrian() {
        if (head == null) {
            System.out.println("Antrian kosong!");
            return;
        }
        Pasien temp = head;
        int no = 1;
        while (temp != null) {
        System.out.printf("%-5d %-20s %-20s %-20s%n", no++, temp.nama, temp.nik, temp.keluhan);
        temp = temp.next;
        }
    }

    public int hitungAntrian() {
        int count = 0;
        Pasien temp = head;
        while (temp != null) {
            count++;
            temp = temp.next;
        }
        return count;
    }

    public void tampilkanKeluhanTerbanyak() {
    if (head == null) {
        System.out.println("Antrian kosong.");
        return;
    }

    // Step 1: Hitung jumlah setiap keluhan
    String[] keluhan = new String[100];
    int[] jumlah = new int[100];
    int index = 0;

    Pasien temp = head;
    while (temp != null) {
        boolean ketemu = false;
        for (int i = 0; i < index; i++) {
            if (keluhan[i].equalsIgnoreCase(temp.keluhan)) {
                jumlah[i]++;
                ketemu = true;
                break;
            }
        }
        if (!ketemu) {
            keluhan[index] = temp.keluhan;
            jumlah[index] = 1;
            index++;
        }
        temp = temp.next;
    }

    // Step 2: Cari keluhan terbanyak
    int maks = 0;
    int pos = 0;
    for (int i = 0; i < index; i++) {
        if (jumlah[i] > maks) {
            maks = jumlah[i];
            pos = i;
        }
    }

    // Step 3: Tampilkan hasil
    String keluhanTerbanyak = keluhan[pos];
    System.out.println("Keluhan terbanyak: " + keluhanTerbanyak + " (" + jumlah[pos] + " pasien)");
    System.out.printf("%-20s %-20s%n", "Nama", "NIK");

    // Step 4: Tampilkan pasien dengan keluhan tersebut
    temp = head;
    while (temp != null) {
        if (temp.keluhan.equalsIgnoreCase(keluhanTerbanyak)) {
            System.out.printf("%-20s %-20s%n", temp.nama, temp.nik);
        }
        temp = temp.next;
    }
}


}


