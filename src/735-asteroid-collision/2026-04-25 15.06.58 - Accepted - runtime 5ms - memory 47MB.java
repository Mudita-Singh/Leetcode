import java.util.*;

class Solution {
    public int[] asteroidCollision(int[] asteroids) {

        Stack<Integer> st = new Stack<>();

        int i = 0, num = 0;
        boolean destroy;

        while(i < asteroids.length){
            num = asteroids[i];
            destroy = false;

            while(!st.isEmpty() && st.peek() > 0 && num < 0){

                if(Math.abs(st.peek()) == Math.abs(num)){
                    destroy = true;
                    st.pop();
                    break;
                }
                else if(Math.abs(st.peek()) > Math.abs(num)){
                    destroy = true;
                    break;
                }
                else{
                    st.pop();
                }
            }

            
            if(!destroy){
                st.push(num);
            }

            i++;
        }

        int[] result = new int[st.size()];
        i = st.size() - 1;

        while(!st.isEmpty()){
            result[i--] = st.pop();
        }

        return result;
    }
}