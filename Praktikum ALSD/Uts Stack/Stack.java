public class Stack {
    String data[];
    int size;
    int top;
    
    public Stack(int size) {
        data = new String[size];
        this.size = size;
        this.top = -1;
    }
    
    public boolean isFull() {
        return (this.top == this.size-1);
    }
    
    public boolean isEmpty() {
        return (this.top == -1);
    }
    
    public void push(String data) {
        if (this.isFull()) {
            System.out.println("Stack overflow..!");
        } else {
            this.top++;
            this.data[top] = data; 
            System.out.println("Data " + data + " berhasil ditambahkan ke Stack");
        }
    }
    
    public void pop() {
        if (this.isEmpty()) {
            System.out.println("Stack underflow..!");
        } else {
            System.out.println("Data yang keluar dari Stack adalah "+this.data[this.top]);
            this.top--;
        }
    }
    
    public void peek() {
        if (this.isEmpty()) {
            System.out.println("Stack underflow..!");
        } else {
            System.out.println("Data TOP dari Stack adalah "+ this.data[this.top]);
        }
    }
    
    public void print() {
        if (this.isEmpty()) {
            System.out.println("Stack underflow..!");
        } else {
            System.out.println("Data di dalam Stack adalah :");
            for (int i = this.top; i > -1; i--) {
                System.out.println(this.data[i]);
            }
        }
    }
    
    public void clear() {
        if (this.isEmpty()) {
            System.out.println("Stack underflow..!");
        } else {
            for (int i = this.top; i > -1; i--) {
                this.data[i] = "";
                this.top--;
            }
            System.out.println("Stack sudah kosong");
        }
    }
}