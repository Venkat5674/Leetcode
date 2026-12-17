class CustomStack {
    Stack<Integer> stack;
    int maxSize;

    public CustomStack(int maxSize) {
        stack = new Stack<>();
        this.maxSize = maxSize;
    }
    
    public void push(int x) {
      if (stack.size() < maxSize) {
        stack.push(x);
        }
    }
    
    public int pop() {
        if(stack.isEmpty()){
            return -1;
        }
        return stack.pop();
    }
    
    public void bottomIncrement(Stack<Integer> stack1, int k, int value){
        if(k == 0 || stack1.isEmpty()){
            return;
        }

        int top = stack1.pop();
        bottomIncrement(stack1, k, value);
        // stack1.push(top+value);
        if(stack1.size() < k){
            stack1.push(top+value);
        }else{
            stack1.push(top);
        }

    }

    public void increment(int k, int val) {
        bottomIncrement(stack, k, val);
    }
}

/**
 * Your CustomStack object will be instantiated and called as such:
 * CustomStack obj = new CustomStack(maxSize);
 * obj.push(x);
 * int param_2 = obj.pop();
 * obj.increment(k,val);
 */