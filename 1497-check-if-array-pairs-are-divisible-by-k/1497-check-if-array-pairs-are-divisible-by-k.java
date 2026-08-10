class Solution {
     public boolean canArrange(int[] arr, int k) {
        HashMap<Integer,Integer> map = new HashMap<>();
        
        for (int i = 0; i < arr.length; i++) {
            int ele = arr[i]%k;
            if(ele<0) ele += k;// to handle the negative elements
            // int ele = ((arr[i]%k)+k)%k; //--> we can also write this instead of upper two lines both have same meaning 
            if(map.containsKey(ele)){
                int freq = map.get(ele);
                map.put(ele,freq+1);
            }
            else map.put(ele,1);
        }
        
        if(map.containsKey(0)){ //if 0 as a remainder is present in map as multiples of 5 will give 0 in this  [int ele = arr[i]%k;]  so for 5,10 integer we are getting false which is not right so we have to check this condn
            if(map.get(0)%2!=0) return false; //if 0 is present check it is even or not it have the frequenecy 2 or not as we want pairs 
            map.remove(0);//here we have to remove 0 if present so that map would not check it and return false in below loop..
        }

        //this is case is not required but it is important , will helpful for understanding
        if(k%2==0 && map.containsKey(k/2)){  
            if(map.get(k/2)%2!=0) return false; 
            map.remove(k/2);
        }

        for(int key : map.keySet()){
            int rem = k - key;
            if(!map.containsKey(rem)) return false;
            int keyfreq = map.get(key);
            int remfreq = map.get(rem);
            if(keyfreq!=remfreq) return false;
        }
        return true;
    }
}