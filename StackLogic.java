package src;
public class StackLogic {
    private int[] stack;
    private int top;
    private int size;

    public StackLogic(int size) {
        this.size = size;
        stack = new int[size];
        top = -1;
    }

    public boolean push(int value) {
        if (top == size - 1) {
            return false; 
        }
        stack[++top] = value;
        return true;
    }

    public Integer pop() {
        if (top == -1) {
            return null;
        }
        return stack[top--];
    }

    public Integer peek() {
        if (top == -1) {
            return null;
        }
        return stack[top];
    }

    public String display() {
        if (top == -1) {
            return "Stack is empty!";
        }
        StringBuilder sb = new StringBuilder("Stack Elements:\n");
        for (int i = top; i >= 0; i--) {
            sb.append(stack[i]).append("\n");
        }
        return sb.toString();
    }
}
