class LinkedList11 {
    NodePasien11 head, tail;

    public void tambah(Pasien11 p) {
        NodePasien11 baru = new NodePasien11(p);
        if (head == null) {
            head = tail = baru;
        } else {
            tail.next = baru;
            tail = baru;
        }
    }

    public Pasien11 layani() {
        if (head == null) return null;
        Pasien11 p = head.data;
        head = head.next;
        if (head == null) tail = null;
        return p;
    }

    public boolean isEmpty() {
        return head == null;
    }
    
    public void tampilkan() {
    NodePasien11 current = head;
    int no = 1;
    while (current != null) {
        System.out.println(no + ". Nama   : " + current.data.nama);
        System.out.println("   NIK    : " + current.data.nik);
        System.out.println("   Keluhan: " + current.data.keluhan + "\n");
        current = current.next;
        no++;
    }
}
    public int hitungSisa() {
        int count = 0;
        NodePasien11 current = head;
        while (current != null) {
            count++;
            current = current.next;
        }
        return count;
    }
    
    
}
