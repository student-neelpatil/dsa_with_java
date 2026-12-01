package Hashmap;

import java.util.HashMap;
import java.util.Map;

public class FirstNonRepeatingelement {
     public static void main(String[] args) {

        int []arr={1,2,4,1,1,4,3,2};
        int k=2;
        HashMap<Integer,Integer>map=new HashMap<>();

        for(int num:arr){
            if(map.containsKey(num)){
                map.put(num,map.get(num)+1);
            }
            else{
                map.put(num,1);
            }
        }
//1st way
        for(Map.Entry<Integer,Integer>entry:map.entrySet()){
            if(entry.getValue()==1){
              System.out.println(entry.getKey()+"->"+entry.getValue());
            }
        }
// 2nd way
        for(int num:arr){
           if (map.get(num)==1){
            System.out.println(num+"->"+map.get(num));
          }
        }
        // System.out.println(map);

}}
