class Solution {
    public boolean backspaceCompare(String s, String t) {
        Stack<Character> stack_s = new Stack<>();
        Stack<Character> stack_t = new Stack<>();

        for(int i = 0; i <s.length(); i++){
            char ch = s.charAt(i);
            if(ch != '#'){
                stack_s.push(ch);
            }else if(!stack_s.isEmpty()){
                stack_s.pop();
            }
        }

        for(int j = 0; j <t.length(); j++){
            char ch = t.charAt(j);
            if(ch != '#'){
                stack_t.push(ch);
            }else if(!stack_t.isEmpty()){
                stack_t.pop();
            }
        }

        return stack_s.equals(stack_t);
    }
}