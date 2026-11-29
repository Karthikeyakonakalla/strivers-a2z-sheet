class Solution {
    public int subarraysWithKDistinct(int[] nums, int k) {
        
        return countAtMost(nums,k)-countAtMost(nums,k-1);
    }
    public int countAtMost(int[] nums,int k){
        int left=0;
        int countOfK=0;
        int countOfGood=0;
        HashMap<Integer,Integer> map=new HashMap<>();

        for(int right=0;right<nums.length;right++){
            int value=nums[right];
            map.put(value,map.getOrDefault(value,0)+1);
            while(map.size()>k){
                map.put(nums[left],map.get(nums[left])-1);

                if(map.get(nums[left])==0){
                    map.remove(nums[left]);
                }
                 left++;
            }
            countOfGood+=right-left+1;
        }
        return countOfGood;
    }
}
