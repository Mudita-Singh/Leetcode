import java.util.*;

class Solution {
    public int minDeletion(String s, int k) {
        
       /* HashMap<Character, Integer> map = new HashMap<>();
        int count=0;

        for(int i=0 ; i<s.length() ; i++){
            char ch = s.charAt(i);
            map.put(ch , map.getOrDefault(ch ,0)+1);
        }

        ArrayList<Character> list = new ArrayList<>(map.keySet());
        Collections.sort(list , (a, b) -> map.get(a)- map.get(b));

        for(int i=0 ; i<map.size()-k ; i++){
            count+= map.get(list.get(i));
        }

        return count;*/

        int count=0;
        HashMap<Character , Integer> map = new HashMap<>();

        for(int i=0 ; i<s.length(); i++){
            char ch = s.charAt(i);
            map.put(ch ,map.getOrDefault(ch , 0)+1);
        }


        ArrayList<Map.Entry<Character , Integer>> list = new ArrayList<>(map.entrySet());
        Collections.sort(list , (a , b)-> a.getValue()- b.getValue());

        for(int i=0 ; i<map.size()-k ; i++){
            count += list.get(i).getValue();
        }

        return count;


        
    }
}