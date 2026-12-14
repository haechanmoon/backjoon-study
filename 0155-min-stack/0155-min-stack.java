class MinStack {
    private final Deque<Integer> stack;
    private final Deque<Integer> minStack;

    public MinStack() {
        this.stack = new ArrayDeque<>();
        this.minStack = new ArrayDeque<>();
        this.minStack.push(Integer.MAX_VALUE);
    }
    
    public void push(int value) {
        stack.push(value);
        if(value<=minStack.peek()){
            minStack.push(value);
        }
    }
    
    public void pop() {
        int p = stack.pop();
        if(minStack.peek()==p){
            minStack.pop();
        }
    }
    
    public int top() {
        return stack.peek();
    }
    
    public int getMin() {
        return minStack.peek();
    }
}

/**
 * Your MinStack object will be instantiated and called as such:
 * MinStack obj = new MinStack();
 * obj.push(value);
 * obj.pop();
 * int param_3 = obj.top();
 * int param_4 = obj.getMin();
 */