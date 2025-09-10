public class ModifStack {
    String data[];
    int size;
    int top;
    
    public ModifStack(int size) {
        this.size = size;
        this.data = new String[size];
        this.top = -1;
    }

    public boolean isFull() {
        return this.top == this.size - 1;
    }

    public boolean isEmpty() {
        return this.top == -1;
    }

    public void push(String data) {
        if (isFull()) {
            System.out.println("⚠️  Stack Overflow: Tidak bisa menambahkan \"" + data + "\". Stack sudah penuh.");
        } else {
            this.data[++top] = data;
            System.out.println("✅ Push: \"" + data + "\" berhasil ditambahkan ke Stack.");
        }
    }

    public void pop() {
        if (isEmpty()) {
            System.out.println("⚠️  Stack Underflow: Stack kosong, tidak ada data yang bisa di-pop.");
        } else {
            System.out.println("⬅️  Pop: \"" + this.data[top] + "\" dikeluarkan dari Stack.");
            top--;
        }
    }

    public void peek() {
        if (isEmpty()) {
            System.out.println("⚠️  Stack kosong. Tidak ada elemen TOP.");
        } else {
            System.out.println("🔍 Peek: Data TOP saat ini adalah \"" + this.data[top] + "\"");
        }
    }

    public void print() {
        if (isEmpty()) {
            System.out.println("📦 Data di dalam Stack adalah:");
            System.out.println("---------------------------------");
            System.out.println("   (Stack kosong)");
        } else {
            System.out.println("📦 Data di dalam Stack adalah:");
            System.out.println("---------------------------------");
            for (int i = top; i >= 0; i--) {
                System.out.println("   [" + i + "] " + data[i]);
            }
        }
    }

    public void clear() {
        if (isEmpty()) {
            System.out.println("ℹ️  Stack sudah kosong.");
        } else {
            top = -1;
            System.out.println("🧹 Stack berhasil dikosongkan.");
        }
    }
}
