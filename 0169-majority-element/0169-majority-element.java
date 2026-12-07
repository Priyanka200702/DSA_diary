class Solution {
    public int majorityElement(int[] nums) {
        HashMap<Integer,Integer> map=new HashMap<>();
        int temp,major=-1;
        for(int val:nums)
        {
            if(map.containsKey(val))
                map.put(val,map.get(val)+1);
            else
                map.put(val,1);

        }
        for(Map.Entry<Integer,Integer> e: map.entrySet())
        {
         if(e.getValue()>(nums.length/2))
               return e.getKey();
        }
        return -1;
    }
}