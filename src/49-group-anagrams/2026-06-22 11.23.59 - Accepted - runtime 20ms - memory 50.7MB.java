import java.util.*;

class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {

       HashMap<String ,List<String>> map = new HashMap<>();

       for(String s : strs){
        int[] ch = new int[26];
        for(int i=0 ; i<s.length() ;i++){
            ch[s.charAt(i)-'a']++;
        }

        String key = Arrays.toString(ch);

        if(!map.containsKey(key)){
            map.put(key , new ArrayList<>());
        }

        map.get(key).add(s);
       }

       List<List<String>> list = new ArrayList<>();

       for(Map.Entry<String ,List<String>> m : map.entrySet()){
         list .add(m.getValue());

       }

       return list; 
    }
}