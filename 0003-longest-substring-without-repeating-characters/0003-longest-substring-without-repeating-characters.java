class Solution {
        public int lengthOfLongestSubstring(String s) {
        //2 pointer approach i an j, sliding window from i to j
        int n = s.length();
        if(n<=1) return n;
        int maxlen = 0;
        int i = 0,j=0;
        HashMap<Character,Integer> map = new HashMap<>();
        while(j<n){
            char ch = s.charAt(j);
            if(map.containsKey(ch) && map.get(ch)>=i) //humko window me hi krna hai ,agr window ke bhaar hua to koi mtlb nhi
            {
                int len = j-i;
                maxlen = Math.max(maxlen,len);
                //i ko leke jaao ch ki purani position se aage
                while (s.charAt(i)!=ch) i++;
                i++; //ek aage nikalna hai
            }
            map.put(ch,j);
            j++;
        }

        int len = j-i; //important, as j string ke end ke baad pohoch jyega so humko ye do lines krni hai ,understand it concept of sliding window
        maxlen = Math.max(maxlen,len);
        return maxlen;
    }
}