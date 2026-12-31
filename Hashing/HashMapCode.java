package Hashing;

import java.util.LinkedList;

public class HashMapCode {
    static  class HashMap<K,V>{
        private class Node{
            K key;
            V value;
            public Node(K key2, V value2){
                this.key=key2;
                this.value=value2;
            }
        }
        private int n;
        private int N;
        private LinkedList<Node> buckets[];
        @SuppressWarnings("unchecked")
        public HashMap(){
            this.n=0;
            this.N =4;
            this.buckets = new LinkedList[4];
            for(int i=0;i<4;i++){
                this.buckets[i] = new LinkedList<>();
            }
        }
        private int hashFunction(K key){
            int hc = key.hashCode();
            return  Math.abs(hc) % N;
           
        }
        private int SearchINLL(K key , int bi){
            LinkedList<Node> ll = buckets[bi];
            int di=0;
            for(int i=0;i<ll.size();i++){
                Node node =ll.get(i);
                if(node.key == key){
                    return di;
                }
                di++;
            }
            return -1;
        }
        @SuppressWarnings("unchecked")
        private void rehash(){
            LinkedList<Node> oldbuck[] = buckets;
            buckets = new LinkedList[n*2];
            N=2*N;
            for(int i=0;i<buckets.length;i++){
                buckets[i] = new LinkedList<>();
            }
            for(int i=0;i< oldbuck.length;i++){
                LinkedList<Node> ll =oldbuck[i];
                for(int j=0;j<ll.size();j++){
                    Node node = ll.remove();
                    put(node.key,node.value);
                }
            }

        }
        public void put(K key , V value){
            int bi=hashFunction(key);
            int di=SearchINLL(key,bi);
            if(di != -1){
                Node node = buckets[bi].get(di);
                node.value = value;

            }else{
                buckets[bi].add(new Node(key,value));
                n++;
            }
            double lambda = (double)n/N;
            if(lambda >2.0){
                rehash();
            }
        }

    }
}
