class Stack {
    private final int max = 100;
    private String[] data = new String[max];
    private int top = -1;

    public void push(String value) {
        if (top < max - 1) {
            data[++top] = value;
        }
    }

    public String pop() {
        if (!isEmpty()) {
            return data[top--];
        }
        return "";
    }

    public String peek() {
        if (!isEmpty()) {
            return data[top];
        }
        return "";
    }

    public boolean isEmpty() {
        return top == -1;
    }
}
