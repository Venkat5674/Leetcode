class Solution {
    public String decodeString(String s) {
        Stack<Integer> countStack = new Stack<>();
        Stack<String> stringStack = new Stack<>();

        String current ="";
        int k = 0;

        for(char ch : s.toCharArray()){
            if(Character.isDigit(ch)){
                k = k * 10 + (ch - '0');
            }
            else if(ch == '['){
                countStack.push(k);
                stringStack.push(current);

                k = 0;
                current = "";
            }

            else if(ch == ']'){
                int count = countStack.pop();
                String previous = stringStack.pop();

                StringBuilder temp = new StringBuilder();

                while(count>0){
                    temp.append(current);
                    count--;
                }
                current = previous + temp.toString();
            }else{
                current += ch;
            }
        }
        return current;
    }
}