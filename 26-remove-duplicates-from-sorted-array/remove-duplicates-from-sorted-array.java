class Solution {
    public int removeDuplicates(int[] nums) {
        ArrayList<Integer>arr = new ArrayList<>();

        for(int num: nums){
            arr.add(num);
        }

        for(int i = 1; i<arr.size(); i++){
            if(arr.get(i).equals(arr.get(i-1))){
                arr.remove(i);
                i--;
            }
        }
        for(int i= 0; i<arr.size(); i++){
            nums[i] = arr.get(i); 
        }

        return arr.size();
    }
}