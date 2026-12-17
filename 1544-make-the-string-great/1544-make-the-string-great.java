class Solution {
    public String makeGood(String s) {
        Stack <Character> stack = new Stack<>();

        for(char ch : s.toCharArray()){
            if(!stack.isEmpty() &&  Character.toLowerCase(ch) == Character.toLowerCase(stack.peek()) && ch!= stack.peek()){
                stack.pop();
            }else{
                stack.push(ch);
            }
        }
        StringBuilder st = new StringBuilder();
        for(char ch : stack){
            st.append(ch);
        }
        return st.toString();
    }
}