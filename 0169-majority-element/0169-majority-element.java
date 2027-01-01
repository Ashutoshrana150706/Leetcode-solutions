class Solution {
    public int majorityElement(int[] nums) {
        int count =0;
        int element =0;
        for(int i =0;i<nums.length;i++)
        {
            if(count == 0)
            {
                count =1;
                element = nums[i];
            }
            else if(element == nums[i])
            count++;
            else
            count--;
            
        }
        int c1=0;
        for(int i =0;i<nums.length;i++)
        {
            if(nums[i] == element)
            c1++;
        }
        if(c1>nums.length/2)
        return element;
        else
        return -1;
    }
}