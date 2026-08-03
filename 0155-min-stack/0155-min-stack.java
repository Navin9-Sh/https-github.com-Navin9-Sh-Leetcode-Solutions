class MinStack {

Stack<Integer> st;
Stack<Integer> min_st;
    public MinStack() {
        st = new Stack<>();
        min_st = new Stack<>();
    }
    
    public void push(int val) {
        st.push(val);

        if(min_st.isEmpty() || min_st.peek() >= st.peek())
        min_st.push(val);
    }
    
    public void pop() {
        if(!st.isEmpty())
        {
            int val = st.pop();
            if(min_st.peek() == val)
            min_st.pop();
        }
    }
    
    public int top() {
        if(st.isEmpty())
        return -1;
        return st.peek();
    }
    
    public int getMin() {
        if(min_st.isEmpty()) return -1;
        else 
        return min_st.peek();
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