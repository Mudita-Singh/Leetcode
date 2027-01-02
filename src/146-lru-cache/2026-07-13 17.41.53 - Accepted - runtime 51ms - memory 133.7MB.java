import java.util.*;

class LRUCache {

    class Node{
        int key;
        int value;
        Node prev;
        Node next;

        Node(int key , int value ){
            this.key = key;
            this.value = value;
        }
    }

    HashMap<Integer , Node> map = new HashMap<>();
    int capacity;
    Node tail , head;

    public LRUCache(int capacity) {

        this.capacity = capacity;

        tail = new Node(-1,-1);
        head = new Node(-1 ,-1);

        head.next = tail;
        tail.prev = head; 
        
    }

    void insert(Node node){
        node.next = head.next;
        head.next = node;
        node.prev = head;
        node.next.prev = node;
    }

    void remove(Node node){
        node.prev.next = node.next;
        node.next.prev = node.prev;
    }
    
    public int get(int key) {
        if(!map.containsKey(key)) return -1;
        remove(map.get(key));
        insert(map.get(key));

        return map.get(key).value;       
    }
    
    public void put(int key, int value) {

        if(map.containsKey(key)){
            map.get(key).value = value;
            remove(map.get(key));
            insert(map.get(key));
        }
        else if(map.size() == capacity){

            Node lru = tail.prev;
            remove(lru);
            map.remove(lru.key);
            
            Node n = new Node(key , value);
            insert(n);
            map.put(key , n);
        }
        else{
            Node n = new Node(key , value);
            insert(n);
            map.put(key , n);

        }    
    }
}

/**
 * Your LRUCache object will be instantiated and called as such:
 * LRUCache obj = new LRUCache(capacity);
 * int param_1 = obj.get(key);
 * obj.put(key,value);
 */