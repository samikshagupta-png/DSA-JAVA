 package Hashing;

import java.util.HashMap;

class classroom {
    public static void main(String[] args) {
        HashMap<String,Integer> hm = new HashMap<>();
        hm.put("I", 1);
        hm.put("C",2);
        hm.put("A",9);
        System.out.println(hm);
        System.out.println(hm.containsKey("I"));
        System.out.println(hm.size());
        System.out.println(hm.isEmpty());
        hm.clear();
        System.out.println(hm.isEmpty());
    }
    
}