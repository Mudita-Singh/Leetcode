import java.util.*;

class MinStack {

    Stack<Integer> main ;
    Stack<Integer> min;


    public MinStack() {
        main = new Stack<>();
        min = new Stack<>();
        
    }
    
    public void push(int val) {

        main.push(val);

        minVal(val);
        
    }

    public void minVal(int val){
        if(min.isEmpty()) {
            min.push(val);
            return;
            }

        if(min.peek() > val){
            min.push(val);
        }else{
            min.push(min.peek());
        }
    }
    
    public void pop() {

        main.pop();
        min.pop();
        
        
    }
    
    public int top() {

        return main.peek();
        
    }
    
    public int getMin() {

        return min.peek();
        
    }
}

/**
 * Your MinStack object will be instantiated and called as such:
 * MinStack obj = new MinStack();
 * obj.push(val);
 * obj.pop();
 * int param_3 = obj.top();
 * int param_4 = obj.getMin();
 */