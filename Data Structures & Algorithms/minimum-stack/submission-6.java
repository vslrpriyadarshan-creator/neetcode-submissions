class MinStack {

    Deque<Integer> minStack = new ArrayDeque<>();
    Deque<Integer> stack = new ArrayDeque<>();
    public MinStack() {
        
    }
    
    public void push(int val) {
        stack.push(val);
        if(!minStack.isEmpty() && minStack.peek() > val){
        minStack.push(val); 
        }
        else if(!minStack.isEmpty()){
            minStack.push(minStack.peek());
        }
        else{
            minStack.push(val); 
        }
    }
    
    public void pop() {
        minStack.pop();
        stack.pop();
    }
    
    public int top() {
            return stack.peek();
        
    }
    
    public int getMin() {
            return minStack.peek();

    }
}
