class Solution {
    public int missingNumber(int[] nums) {
        int count=0;
        Arrays.sort(nums);
        for(int i=0;i<nums.length;i++){
          if(i==nums[i]){
             count=i+1;
          }

            }
            
        
        return count;
    }
    }
