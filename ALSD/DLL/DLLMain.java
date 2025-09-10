package pertemuan13;

public class DLLMain {
    public static void main(String[] args) {
        DoubleLinkedList dll = new DoubleLinkedList();

        dll.addFirst(5);
        dll.addFirst(4);
        dll.addFirst(3);
        dll.addFirst(2);
        dll.addFirst(1);
        dll.print(); // 1 2 3 4 5

        dll.addLast(6);
        dll.print(); // 1 2 3 4 5 6

        dll.insertAt(4, 80);
        dll.print(); // 1 2 3 4 80 5 6

        dll.insertAt(0, 100);
        dll.print(); // 100 1 2 3 4 80 5 6

        dll.insertAt(dll.size, 200);
        dll.print(); // tambah di akhir

        dll.removeFirst();
        dll.print(); // hapus 100

        dll.removeLast();
        dll.print(); // hapus 200

        dll.removeAt(3); // hapus elemen ke-3
        dll.print();

        dll.removeKey(80);
        dll.print();

        dll.insertAfter(2, 999); // sisip setelah pertama 2
        dll.print();

        dll.insertAfterAll(5, 55); // sisip setelah semua 5
        dll.print();

        dll.getFirst();
        dll.getLast();
    }
}
