class Solution {
    public int numberOfSubarrays(int[] nums, int k) {
        return countAtMost(nums,k)-countAtMost(nums,k-1);
    }

    public int countAtMost(int[] nums,int k){
        int countOfOdd=0;
        int countOfNice=0;
        if(k==0){
            return 0;
        }
        int left=0;
        for(int right=0;right<nums.length;right++){
            if(nums[right]%2==1)
            {
            countOfOdd++;
            }
            while(countOfOdd>k){
                
                if(nums[left]%2==1){
                    countOfOdd--;
                }
                left++;
            }
            countOfNice+=right-left+1;
        }    
        return countOfNice;    
    }
}
