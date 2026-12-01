class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer,Integer> map= new HashMap<>();
        int k=0;
        int[] ans=new int [2];
        for(int i=0;i<nums.length;i++)
        {
            int compli=target-nums[i];
            if(map.containsKey(compli))
            {
                ans[k++]=map.get(compli);
                ans[k]=i;
                return ans;
            }
            map.put(nums[i],i);
        }
        return ans;
    }
}