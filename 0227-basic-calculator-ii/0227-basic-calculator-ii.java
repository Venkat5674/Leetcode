class Solution {
    public int calculate(String s) {
        
        Stack<Integer> stack = new Stack<>();
        
        int num = 0;
        char sign = '+';
        
        for (int i = 0; i < s.length(); i++) {
            
            char ch = s.charAt(i);
            
            // Build the complete number
            if (Character.isDigit(ch)) {
                num = num * 10 + (ch - '0');
            }
            
            // Process when we find an operator
            if ((!Character.isDigit(ch) && ch != ' ') || i == s.length() - 1) {
                
                if (sign == '+') {
                    stack.push(num);
                }
                else if (sign == '-') {
                    stack.push(-num);
                }
                else if (sign == '*') {
                    stack.push(stack.pop() * num);
                }
                else if (sign == '/') {
                    stack.push(stack.pop() / num);
                }
                
                // Current operator becomes the next sign
                sign = ch;
                num = 0;
            }
        }
        
        // Add all values in stack
        int result = 0;
        
        while (!stack.isEmpty()) {
            result += stack.pop();
        }
        
        return result;
    }
}