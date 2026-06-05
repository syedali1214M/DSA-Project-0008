import java.util.Stack;

public class TransactionStack {

    private Stack<String> stack;

    public TransactionStack() {
        stack = new Stack<>();
    }

    public void push(String record) {
        stack.push(record);
    }

    public void displayAll() {
        System.out.println("\n     Transaction History      ");
        if (stack.isEmpty()) {
            System.out.println("  No transactions yet.");
        } else {
            Stack<String> temp = new Stack<>();
            temp.addAll(stack);
            int num = temp.size();
            while (!temp.isEmpty()) {
                System.out.println("  " + num-- + ". " + temp.pop());
            }
        }
        System.out.println();
    }

    public String undoLast() {
        if (!stack.isEmpty()) {
            return stack.pop();
        }
        return null;
    }
}
