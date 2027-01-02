import java.util.*;

class Solution {
    public int minCostToMoveChips(int[] position) {

        // cost to move btw 2 odds = 0
        // cost to move btw 2 even = 0
        // cost to move btw an odd and an even = 1 

        int even  = 0;
        int odd = 0;
        for(int i : position){
            if(i%2 == 0){
                even ++;
            }
            else{ odd ++; }
        }
        return Math.min(even , odd);
        
    }
}