class Solution {
    public int maximumNumberOfStringPairs(String[] words) {
        //words = ["cd","ac","dc","ca","zz"]
        HashSet<String> set = new HashSet<>();
        int count = 0;
        for (int i = 0; i < words.length; i++) {
            String rev = reverse(words[i]);
            if(set.contains(rev))
            {
                count++;
                set.remove(rev); //this is not required but in this problem but if in case if question was "You are given a 0-indexed array words consisting of "indistinct" strings."
            }
            else
            {
                set.add(words[i]);
            }
        }
        return count;
    }
        public String reverse(String s){
            //here we are using stringBuilder as String is immutable and stringBuilder is comparatively easy to reverse string
            StringBuilder sb = new StringBuilder(s);
            sb.reverse();
            return sb.toString();
        }
}