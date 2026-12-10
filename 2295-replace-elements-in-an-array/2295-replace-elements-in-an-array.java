class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer,Integer> h=new HashMap<>();
        for(int i=0;i<nums.length;i++)
        {
            h.put(nums[i],i);
        }
        int ind=-1;
        for(int i=0;i<operations.length;i++)
        {
            if(h.containsKey(operations[i][0]))
            {
                ind=h.get(operations[i][0]);
                h.remove(operations[i][0]);
                h.put(operations[i][1],ind);
            }
        }
        for(int i : h.keySet())
        {
            nums[h.get(i)]=i;
        }
        return nums;
    }
}