import java.util.*;

class Solution {
    public String addStrings(String num1, String num2) {

        int a = 0 , b = 0 ;
        int sum = 0;
        int digit = 0;
        int carry = 0;

        int n = num1.length() -1 ;
        int m = num2.length() -1 ;


        StringBuilder sb = new StringBuilder();

        while(n>=0 || m>=0 || carry>0){

            if(n>=0){
            a = num1.charAt(n) - '0';}
            else {
                a = 0;
            }
            if(m>=0){
                b = num2.charAt(m) - '0';}
            else{
                b = 0;
            }

            sum = a + b + carry;
            digit = sum%10;

            sb.append(digit);

            carry = sum/10;

            n--;
            m--;
            }

        sb = sb.reverse();

        String num = sb.toString();

        return num;
        
            
    }
       
}