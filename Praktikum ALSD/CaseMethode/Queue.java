public class Queue {
    TransaksiLayanan[] data;
    int front, rear, size;

    public Queue(int kapasitas) {
        data = new TransaksiLayanan[kapasitas];
        front = 0;
        rear = -1;
        size = 0;
    }

    public void enqueue(TransaksiLayanan t) {
        if (size == data.length) {
            System.out.println("Antrian penuh!");
            return;
        }
        rear = (rear + 1) % data.length;
        data[rear] = t;
        size++;
    }

    public void tampilkan() {
        if (size == 0) {
            System.out.println("Belum ada transaksi.");
            return;
        }
        System.out.println("Riwayat Transaksi:");
        for (int i = 0; i < size; i++) {
            int index = (front + i) % data.length;
            data[index].tampilkan();
        }
    }
}
