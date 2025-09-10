package pertemuan13;

public class DLLMain {
    public static void main(String[] args) {
        DoubleLinkedList dll = new DoubleLinkedList();

        dll.addFirst(5);
        dll.addFirst(4);
        dll.addFirst(3);
        dll.addFirst(2);
        dll.addFirst(1);
        dll.print(); 

        dll.addLast(6);
        dll.print(); 

        dll.insertAt(4, 80);
        dll.print(); 

        dll.insertAt(0, 100);
        dll.print(); 

        dll.insertAt(dll.size, 200);
        dll.print(); 

        dll.removeFirst();
        dll.print(); 

        dll.removeLast();
        dll.print(); 

        dll.removeAt(3); 
        dll.print();

        dll.removeKey(80);
        dll.print();

        dll.insertAfter(2, 999); 
        dll.print();

        dll.insertAfterAll(5, 55); 
        dll.print();

        dll.getFirst();
        dll.getLast();
    }
}
