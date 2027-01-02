class Solution {
    public long maximumSubarraySum(int[] nums, int k) {
        HashSet<Integer> set=new HashSet<>();
        long sum=0;
        long maxsum=0;
        int left=0;
        
        for(int right=0;right <nums.length;right++){
            while(set.contains(nums[right])){
                set.remove(nums[left]);
                sum-=nums[left];
                left++;
            }
            set.add(nums[right]);
            sum+=nums[right];

            if(right-left+1>k){
                set.remove(nums[left]);
                sum-=nums[left];
                left++;
            }
            if(right-left+1==k){
                maxsum=Math.max(maxsum,sum);
            }
        }
        return maxsum;
    }
}