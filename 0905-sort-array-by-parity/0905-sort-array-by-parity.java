class Solution {
    public int[] sortArrayByParity(int[] nums) {
       int n = nums.length;
       int[] arr = new int[n];
       int a =0,b = n-1;
       for(int num:nums){
        if (num%2==0){
            arr[a] = num;
            a++;
        }else{
            arr[b]= num;
            b--;
        }
       }return arr;

    }
}





//wrong approach
// class Solution {
//     public int[] sortArrayByParity(int[] nums) {
//         int n=nums.length;
//         int i=0, j=n-1, k=0;
//         while(k<n && i<n && j>0){
//             if(nums[k]%2 == 0){
//                 nums[k] = nums[i];
//                 i++;
//             }else {
//                 nums[k] = nums[j];
//                 j--;
//             }k++;
//         }
//         return nums;
//     }
// }
