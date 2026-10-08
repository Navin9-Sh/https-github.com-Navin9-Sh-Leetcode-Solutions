class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        
        int []sortedArr=new int[m+n];
        int i=0,j=0,k=0;

        while(i<m && j<n){

            if(nums1[i]<=nums2[j]){
                sortedArr[k]=nums1[i];
                i++;
                k++;
            }
            else{
                sortedArr[k]=nums2[j];
                j++;
                k++;
            }
        }

        while(i<m){
            sortedArr[k]=nums1[i];
            i++;
            k++;
        }

        while(j<n){
            sortedArr[k]=nums2[j];
            j++;
            k++;
        }


       for(int o=0;o<sortedArr.length;o++){
        if(o<nums1.length){
            nums1[o]=sortedArr[o];
        }
       }
    }
}