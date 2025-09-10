class Queue11 {
    TransaksiLayanan11[] data;
    int front, rear, size;

    public Queue11(int kapasitas) {
        data = new TransaksiLayanan11[kapasitas];
        front = rear = size = 0;
    }

    public void enqueue(TransaksiLayanan11 t) {
        if (size < data.length) {
            data[rear++] = t;
            size++;
        } else {
            System.out.println("Queue penuh!");
        }
    }

    public void tampilkan() {
    for (int i = 0; i < size; i++) {
        System.out.println(data[i]); // toString() akan dipanggil otomatis
    }
}

}
