class Solution {
    //using HashMap
    public int countNicePairs(int[] nums) {
        int count = 0;
        HashMap<Integer,Integer> map = new HashMap<>();
        int n = nums.length;
        for(int i=0; i<n; i++){
            int key = nums[i] - rev(nums[i]);
            if(map.containsKey(key)){
                int freq = map.get(key);
                count = count + freq; //IMPORTANT LINE
                count = count % 1000000007; //Return the number of nice pairs of indices. Since that number can be too large, return it modulo 109 + 7.
                map.put(key,freq+1);
            }
            else map.put(key,1);
        }
        return count;
    }
    public int rev(int n){
        int r = 0;
        while(n!=0){
            r = r*10 + n%10;
            n /= 10;
        }
        return r;
    }
}