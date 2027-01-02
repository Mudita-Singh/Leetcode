import java.util.*;

class TimeMap {

   HashMap<String , ArrayList<Pair>> map ;

    public TimeMap() {
        map = new HashMap<>();
  
    }
    
    public void set(String key, String value, int timestamp) {

        if(!map.containsKey(key)){
            map.put(key , new ArrayList<>());
        }

        map.get(key).add(new Pair(value , timestamp));
        
    }
    
    public String get(String key, int timestamp) {
        if(!map.containsKey(key)){
            return "";
        }

        String ans = "";

        int start = 0;

        ArrayList<Pair> list = map.get(key);
        int end = list.size()-1;

        while(start <= end){
            int mid = start +(end - start)/2;

            if(list.get(mid).timestamp  > timestamp){
                end = mid -1;
            }else{
                start = mid+1;
                ans = list.get(mid).val;
            }
        }

        return ans;
        
    }

    public class Pair{
        String val ;
        int timestamp;

        Pair(String val  , int timestamp){
            this.val = val;
            this.timestamp = timestamp;
        }
    }
}

/**
 * Your TimeMap object will be instantiated and called as such:
 * TimeMap obj = new TimeMap();
 * obj.set(key,value,timestamp);
 * String param_2 = obj.get(key,timestamp);
 */