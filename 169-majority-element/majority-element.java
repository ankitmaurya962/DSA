class Solution {
    public int majorityElement(int[] nums) {
        HashMap<Integer, Integer>mp = new HashMap<>();

        for(int num : nums){
            mp.put(num, mp.getOrDefault(num, 0) + 1);
        }

        int half = nums.length/2;
        for(int it: mp.keySet()){
            if(mp.get(it) > half){
                return it;
            }
        }

        return 0;
    }
}