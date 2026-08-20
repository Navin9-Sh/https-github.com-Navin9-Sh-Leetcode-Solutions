import java.util.ArrayList;

class Solution {
    public int[] resultArray(int[] nums) {
        int n = nums.length;
        
        ArrayList<Integer> arr1 = new ArrayList<>();
        ArrayList<Integer> arr2 = new ArrayList<>();
        
        arr1.add(nums[0]);
        if (n > 1) {
            arr2.add(nums[1]);
        }
        
        for (int i = 2; i < n; i++) {
            int last1 = arr1.get(arr1.size() - 1);
            int last2 = arr2.get(arr2.size() - 1);
            
            if (last1 > last2) {
                arr1.add(nums[i]);
            } else {
                arr2.add(nums[i]);
            }
        }
        
        int[] result = new int[n];
        int index = 0;
        
        // 1. Copy everything from arr1 into the result array
        for (int i = 0; i < arr1.size(); i++) {
            int num = arr1.get(i);       // Get the element at index i
            result[index] = num;         // Store it in the result array
            index = index + 1;           // Move the result index to the next empty spot
        }

        // 2. Copy everything from arr2 into the result array right after arr1
        for (int j = 0; j < arr2.size(); j++) {
            int num = arr2.get(j);       // Get the element at index j
            result[index] = num;         // Store it in the result array
            index = index + 1;           // Move the result index to the next empty spot
        }
        
        return result;
    }
}
