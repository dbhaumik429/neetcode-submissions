class Solution {
    public boolean hasDuplicate(int[] nums) {
        //Arrays.sort(nums);
        HashSet<Integer> set = new HashSet<>();

        for(int i=0; i< nums.length; i++){
            //System.out.println( nums[i] % 10 );
            if(set.contains(nums[i])){
                return true;

            }

            set.add(nums[i]);
        }

        return false;
    }
}