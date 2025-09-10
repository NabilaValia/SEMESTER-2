package pertemuan13;

public class DoubleLinkedList {
    NodeDLL head;
    int size;

    public DoubleLinkedList() {
        head = null;
        size = 0;
    }

    public boolean isEmpty() {
        return head == null;
    }

    public void addFirst(int data) {
        NodeDLL newNode = new NodeDLL(data, null, head);
        if (!isEmpty()) {
            head.prev = newNode;
        }
        head = newNode;
        size++;
    }

    public void addLast(int data) {
        NodeDLL newNode = new NodeDLL(data, null, null);
        if (isEmpty()) {
            head = newNode;
        } else {
            NodeDLL current = head;
            while (current.next != null) current = current.next;
            current.next = newNode;
            newNode.prev = current;
        }
        size++;
    }

    public void insertAt(int index, int data) {
        if (index < 0 || index > size) {
            System.out.println("Index out of range..");
            return;
        }

        if (index == 0) {
            addFirst(data);
        } else if (index == size) {
            addLast(data);
        } else {
            NodeDLL current = head;
            for (int i = 0; i < index; i++) {
                current = current.next;
            }
            NodeDLL newNode = new NodeDLL(data, current.prev, current);
            current.prev.next = newNode;
            current.prev = newNode;
            size++;
        }
    }

    public void removeFirst() {
        if (isEmpty()) {
            System.out.println("Double linked list masih kosong!");
            return;
        }

        if (head.next != null) {
            head = head.next;
            head.prev = null;
        } else {
            head = null;
        }
        size--;
    }

    public void removeLast() {
        if (isEmpty()) {
            System.out.println("Double linked list masih kosong!");
            return;
        }

        if (head.next == null) {
            head = null;
        } else {
            NodeDLL current = head;
            while (current.next != null) {
                current = current.next;
            }
            current.prev.next = null;
        }
        size--;
    }

    public void removeAt(int index) {
        if (index < 0 || index >= size) {
            System.out.println("Index out of range.");
            return;
        }

        if (index == 0) {
            removeFirst();
        } else if (index == size - 1) {
            removeLast();
        } else {
            NodeDLL current = head;
            for (int i = 0; i < index; i++) current = current.next;
            current.prev.next = current.next;
            current.next.prev = current.prev;
            size--;
        }
    }

    public void removeKey(int key) {
        if (isEmpty()) {
            System.out.println("List kosong.");
            return;
        }

        NodeDLL current = head;
        int index = 0;
        while (current != null && current.data != key) {
            current = current.next;
            index++;
        }

        if (current == null) {
            System.out.println("Key tidak ditemukan.");
        } else {
            removeAt(index);
        }
    }

    public void getFirst() {
        if (isEmpty()) {
            System.out.println("List kosong.");
        } else {
            System.out.println("First: " + head.data);
        }
    }

    public void getLast() {
        if (isEmpty()) {
            System.out.println("List kosong.");
        } else {
            NodeDLL current = head;
            while (current.next != null) current = current.next;
            System.out.println("Last: " + current.data);
        }
    }

    public void insertAfter(int key, int data) {
        if (isEmpty()) {
            System.out.println("List kosong.");
            return;
        }

        NodeDLL current = head;
        while (current != null && current.data != key) {
            current = current.next;
        }

        if (current == null) {
            System.out.println("Key tidak ditemukan.");
        } else {
            NodeDLL newNode = new NodeDLL(data, current, current.next);
            if (current.next != null) {
                current.next.prev = newNode;
            }
            current.next = newNode;
            size++;
        }
    }

    public void insertAfterAll(int key, int data) {
        if (isEmpty()) {
            System.out.println("List kosong.");
            return;
        }

        NodeDLL current = head;
        boolean found = false;

        while (current != null) {
            if (current.data == key) {
                NodeDLL newNode = new NodeDLL(data, current, current.next);
                if (current.next != null) {
                    current.next.prev = newNode;
                }
                current.next = newNode;
                current = newNode.next;
                size++;
                found = true;
            } else {
                current = current.next;
            }
        }

        if (!found) {
            System.out.println("Key tidak ditemukan.");
        }
    }

    public void print() {
        if (isEmpty()) {
            System.out.println("Linked list kosong !");
        } else {
            NodeDLL current = head;
            NodeDLL last = null;
            System.out.print("Maju  : ");
            while (current != null) {
                System.out.print(current.data + " ");
                last = current;
                current = current.next;
            }
            System.out.println();

            System.out.print("Mundur: ");
            while (last != null) {
                System.out.print(last.data + " ");
                last = last.prev;
            }
            System.out.println();
        }
    }
}
