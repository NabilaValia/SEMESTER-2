public class InfixToPostfix {
    private String token;
    private boolean statusToken;
    
    public InfixToPostfix() {
        this.token = "#";
        this.statusToken = false;
    }
    
    private boolean isEmpty(String Ekspresi) {
        return (Ekspresi == "#");
    }

    private boolean isOperator(char c) {
        return (c == '+' || c == '-' || c == '*' || c == '/' || c == '^');
    }

    private int precedence(char c) {
        switch (c) {
            case '+':
            case '-': return 1;
            case '*':
            case '/': return 2;
            case '^': return 3;
            default: return -1;
        }
    }

    public String konversiInfixToPostfix(String Ekspresi) {
        String postfix = "";
        Stack stack = new Stack(Ekspresi.length());
    
        for (int i = 0; i < Ekspresi.length(); i++) {
            this.token = String.valueOf(Ekspresi.charAt(i));
            char currentChar = Ekspresi.charAt(i);
    
            if (Character.isLetterOrDigit(currentChar)) {
                this.statusToken = true; 
                postfix += this.token;
            }
            else if (currentChar == '(') {
                this.statusToken = false;
                stack.push(this.token);
            }
            else if (currentChar == ')') {
                this.statusToken = false;
                while (!stack.isEmpty() && !stack.data[stack.top].equals("(")) {
                    postfix += stack.data[stack.top];
                    stack.pop();
                }
                stack.pop();
            }
            else if (isOperator(currentChar)) {
                this.statusToken = false; 
                while (!stack.isEmpty() && precedence(currentChar) <= precedence(stack.data[stack.top].charAt(0))) {
                    postfix += stack.data[stack.top];
                    stack.pop();
                }
                stack.push(this.token);
            }
        }
    
        while (!stack.isEmpty()) {
            postfix += stack.data[stack.top];
            stack.pop();
        }
    
        return postfix;
    }
    
}
