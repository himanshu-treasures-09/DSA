class Solution {
    public int[] intersect(int[] nums1, int[] nums2) {
       Arrays.sort(nums1);
       Arrays.sort(nums2);
       int p1 = 0;
       int p2 = 0;
       int result[] = new int[1001];
       int k = 0;
       while(p1<nums1.length && p2<nums2.length){
        if(nums1[p1]==nums2[p2]){
            result[k] = nums1[p1];
            k++;
            p1++;
            p2++;
        }else if(nums1[p1]<=nums2[p2]){
            p1++;
        }else{
            p2++;
        }
       }
       return Arrays.copyOf(result,k); 
    }
}