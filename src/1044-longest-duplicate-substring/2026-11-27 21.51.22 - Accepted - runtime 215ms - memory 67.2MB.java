import java.util.*;

class Solution {

    Long base = 31L;
    Long mod = 1_000_000_007L;

    public String longestDupSubstring(String s) {

        int left = 1;
        int right = s.length()-1;
        String ans="";
        String result = "";

        while(left <= right){
            int mid = left +(right-left)/2;
            ans = hasDuplicate(mid , s);
            
            if( ans.equals("")){
                right = mid-1;
            }else{
                left = mid+1;
                result = ans;
            }
        }

        return result;     
    }

    String hasDuplicate(int k , String s){
        Long hash = 0L;
        Long power = 1L;

        HashMap<Long , Integer> map = new HashMap<>();

        for(int i=0 ; i<k ; i++){
            int val = s.charAt(i)-'a'+1;
            hash = (hash*base + val) % mod;

            if(i < k-1){
                power = (power*base)%mod;
            }
        }

        map.put(hash , 0);
       
        for(int i=k ; i<s.length() ;i++){
            int outgoing = s.charAt(i-k)-'a'+1;
            int incoming = s.charAt(i)-'a'+1;

            hash = (hash- outgoing*power%mod + mod)%mod;
            hash = (hash*base +incoming)%mod;
            

            if(map.containsKey(hash)){
                int idx = map.get(hash);
                //return s.substring(idx , idx+k);
                if(s.substring(idx, idx+k).equals(s.substring(i-k+1, i+1))){
                    return s.substring(idx, idx+k);
                }
    
            }else{
                map.put(hash , i-k+1);
            }
        }

        return "";
    }
}