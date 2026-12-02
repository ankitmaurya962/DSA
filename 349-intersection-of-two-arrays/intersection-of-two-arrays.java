class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        ArrayList<Integer>arr = new ArrayList<>();
        HashMap<Integer, Integer>mp = new HashMap<>();

        for(int i = 0; i<nums1.length; i++){
            mp.put(nums1[i], 1);
        }

        for(int i = 0; i<nums2.length; i++){
            if(mp.containsKey(nums2[i])){
                arr.add(nums2[i]);
                mp.remove(nums2[i]);
            }
        }
        int[] ans = new int[arr.size()];
       for(int i = 0; i<arr.size(); i++){
        ans[i] = arr.get(i);
       }

       return ans;
    }
}