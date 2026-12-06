class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
       Arrays.sort(nums1);
       Arrays.sort(nums2);
       int n = 0;
       int m = 0;
       HashSet<Integer> set = new HashSet<>();
       while(n<nums1.length && m<nums2.length){
            if(nums1[n]==nums2[m]){
                set.add(nums1[n]);
                n++;
                m++;
            }else if(nums1[n]<=nums2[m]){
                n++;
            }else{
                m++;
            }
       }
       int k = set.size();
       int result[] = new int[k];
       int curr = 0;
       for(int x : set){
        result[curr++] = x;
       }
       return result;
    }
}