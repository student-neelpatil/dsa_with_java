package strings;

import java.util.HashMap;

public class LargestSubstring {
    
    public int maxLengthBetweenEqualCharacters(String s) {
        
        HashMap<Character,Integer>map=new HashMap<>();

        int maxlen=-1;

        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(map.containsKey(ch)){
                int length=i-map.get(ch)-1;
                maxlen=Math.max(length,maxlen);
                
            }else{
                map.put(ch,i);
            }

        }
        return maxlen;
    }
}

