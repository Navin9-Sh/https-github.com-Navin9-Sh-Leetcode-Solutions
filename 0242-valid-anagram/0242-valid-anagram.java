class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length() != t.length()) return false;
        HashMap<Character,Integer> smap = new HashMap<>();
        for (int i = 0; i < s.length(); i++) {
            Character key = s.charAt(i);
            if(smap.containsKey(key)){
                int freq = smap.get(key);
                smap.put(key,freq+1);
            }
            else {
                smap.put(key,1);
            }
        }

        HashMap<Character,Integer> tmap = new HashMap<>();
        for (int i = 0; i < t.length(); i++) {
            Character key = t.charAt(i);
            if(tmap.containsKey(key)){
                int freq = tmap.get(key);
                tmap.put(key,freq+1);
            }
            else {
                tmap.put(key,1);
            }
        }

        //we can travel any of the one string to check 
        for(char key : smap.keySet()){
            int val1 = smap.get(key);
            if(!tmap.containsKey(key)) return false; //if the key which is in smap but not in tmap then we should not check for other condn ,we can simply return false
            int val2 = tmap.get(key);
            if(val1!=val2) return false;
        }
        return true;

    }
}