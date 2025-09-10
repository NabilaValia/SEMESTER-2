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
        if (!this.isFull()) {
            this.top++;
            this.data[top] = data;
        }
    }
    public void pop() {
        if (!this.isEmpty()) {
            this.top--;
        }
    }
    public String top() {
        if (!this.isEmpty()) {
            return this.data[this.top];
        }
        return null;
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