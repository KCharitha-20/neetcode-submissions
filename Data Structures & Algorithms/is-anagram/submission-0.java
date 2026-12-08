class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length()!=t.length()) return false;
        Map<Character,Integer> smap=new HashMap<>();
        Map<Character,Integer> tmap=new HashMap<>();
        for(char x:s.toCharArray()){
            smap.put(x,smap.getOrDefault(x,0)+1);
        }
        for(char x:t.toCharArray()){
            tmap.put(x,tmap.getOrDefault(x,0)+1);
        }
        for(Map.Entry<Character,Integer> x:smap.entrySet()){
            char k=x.getKey();
            int v=x.getValue();
            if(tmap.getOrDefault(k,0)==0 || tmap.getOrDefault(k,0)!=v){
                return false;
            }
        }
        return true;
    }
}
