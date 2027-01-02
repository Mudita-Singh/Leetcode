import java.util.*;

class Solution {
    public boolean canAliceWin(int n) {

        if(n<10)return false;
        int k = 10;
        boolean alice = true;

        while(n>=k){
            n= n-k;
            k--;
            alice = !alice;
        }

        return !alice;
        
    }
}