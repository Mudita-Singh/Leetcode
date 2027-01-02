import java.util.*;

class Solution {
    public boolean isGoodArray(int[] nums) {
        
        int GCD =  nums[0];

        for( int i = 0 ; i < nums.length ; i++){
            GCD = gcd(GCD , nums[i]);

            if(GCD == 1){ return true;}

        }
         return false;
    }

    public static int gcd( int a , int b){
        if(b == 0){
        return a;
    }
    return gcd(b, a % b); 
}

}

/* 

The problem asks whether we can form 1 by multiplying array elements with any integers and adding them:
→ This is a linear combination: a₁x₁ + a₂x₂ + ... + aₙxₙ = 1

Bézout's Identity:
For integers a and b, ax + by = gcd(a, b) has integer solutions iff gcd(a, b) divides the right side
→ So to form 1, the GCD must be 1

We calculate GCD of the whole array:
If gcd(nums) == 1, then 1 can be formed using some combination of array elements and integers
→ Hence, array is good

Analogy: Water Jug Problem
You can measure exactly z liters using two jugs of sizes a and b iff z is divisible by gcd(a, b).
→ Same idea here: to get z = 1, gcd must be 1

*/