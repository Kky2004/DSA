
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.TreeMap;

public class hashmap {
    static class HashMap<K,V>{
        private class Node{
            K key;
            V val;

            public Node(K key,V val){
                this.key=key;
                this.val=val;
            }
        }

        private int n;
        private int N;
        private LinkedList<Node>[] buckets;

        @SuppressWarnings("unchecked")
        public HashMap(){
            this.N=4;
            this.buckets=new LinkedList[4];
            for(int i=0;i<buckets.length;i++){
                buckets[i]=new LinkedList<>();
            }
        }
        private int Hashfunction(K key){
            int hc=key.hashCode();
            return Math.abs(hc)%N;
        }

        private int searchinLL(int bi,K key){
            LinkedList<Node> ll=buckets[bi];
            int di=0;
            for(int i=0;i<ll.size();i++){
                Node node=ll.get(i);
                if(node.key==key){
                    return di;
                }
                di++;
            }
            return -1;

        }

        @SuppressWarnings("unchecked")
        private void rehash(){
            LinkedList<Node>[] oldbuck =buckets;
            buckets=new LinkedList[N*2];
            N=N*2;
            for(int i=0;i<buckets.length;i++){
                buckets[i]=new LinkedList<>();
            }
            for(int i=0;i<oldbuck.length;i++){
                LinkedList<Node> ll=oldbuck[i];
                for(int j=0;j<ll.size();j++){
                    Node node=ll.remove();
                    put(node.key, node.val);
                }
            }

        }

        public void put(K key,V val){
             int bi=Hashfunction(key);
             int di=searchinLL(bi,key);

             if(di!=-1){
                Node node=buckets[bi].get(di);
                node.val=val;
             }else{
                buckets[bi].add(new Node(key, val));
                n++;
             }

             double lambda=(double)n/N;
             if(lambda>2.0){
                rehash();
             }

        }

        public boolean containsKey(K key){
            int bi=Hashfunction(key);
            int di=searchinLL(bi, key);

            if(di!=-1){
                return true;
            }else{
                return false;
            }
        }

        public V remove(K key){
            int bi=Hashfunction(key);
            int di=searchinLL(bi, key);

            if(di!=-1){
                Node node=buckets[bi].remove(di);
                return node.val;
             }else{
                return null;
             }


        }

        public V get(K key){
            int bi=Hashfunction(key);
            int di=searchinLL(bi, key);

            if(di!=-1){
                Node node = buckets[bi].get(di);
                n--;
                return node.val;
            }else{
                return null;
            }

        }
        
        public ArrayList<K> Keyset(){
            ArrayList<K> keys=new ArrayList<>();

            for(int i=0;i<buckets.length;i++){
                LinkedList<Node> ll=buckets[i];
                for (Node node : ll) {
                    keys.add(node.key);
                    
                }
            }
            return keys;
        }

    }

    public static void main(String[] args) {
        HashMap<String,Integer> hm=new HashMap();
        LinkedHashMap<String,Integer> lhm=new LinkedHashMap<>();
        TreeMap<String,Integer> tm=new TreeMap<>();

        hm.put("India", 100);
        hm.put("bhutan", 100);
        hm.put("australia", 100);
        hm.put("usa", 100);

        lhm.put("India", 100);
        lhm.put("bhutan", 100);
        lhm.put("australia", 100);
        lhm.put("usa", 100);

        tm.put("India", 100);
        tm.put("bhutan", 100);
        tm.put("australia", 100);
        tm.put("usa", 100);



        System.out.println(hm);
        System.out.println(lhm);
        System.out.println(tm);



      

    }
    
}
