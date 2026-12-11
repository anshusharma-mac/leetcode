class Solution {
    public int evalRPN(String[] tokens) {
        int[] stack = new int[tokens.length];
        int top = 0;

        for (String t : tokens) {
            char c = t.charAt(0);

            if (t.length() == 1 && (c == '+' || c == '-' || c == '*' || c == '/')) {
                int b = stack[--top];
                int a = stack[--top];

                switch (c) {
                    case '+':
                        stack[top++] = a + b;
                        break;
                    case '-':
                        stack[top++] = a - b;
                        break;
                    case '*':
                        stack[top++] = a * b;
                        break;
                    default:
                        stack[top++] = a / b;
                }
            } else {
                stack[top++] = Integer.parseInt(t);
            }
        }

        return stack[0];
    }
}