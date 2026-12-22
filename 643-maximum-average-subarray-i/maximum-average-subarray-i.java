class Solution {
    public double findMaxAverage(int[] nums, int k) {
       int sum =0;
       int l=0;
       int r=k-1;
       for(int i=l;i<=r;i++){
        sum+=nums[i];
       } 
       int max= sum;
       while(r < nums.length-1){
        sum = sum-nums[l];
        l++;
        r++;
        sum = sum+nums[r];
        max=Math.max(max,sum);
       }
       return (double)max/k;
}
}