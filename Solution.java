class Solution {
    public int[] twoSum(int[] nums, int target) {
        int out[];
        int m,n,sum=0;
        for(int i=0;i<=nums.length;i++){
            for(int j=0;j<nums.length;j++){
                if(i==j){
                    continue;
                }
                else{
                    sum=nums[i]+nums[j];
                    if(sum==target){
                    m=i;
                    n=j;
                    break;
                    }
                }
            }
        }
        System.out.println(m+","+n);
    }
}