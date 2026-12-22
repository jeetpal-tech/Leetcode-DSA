// class Solution {
//     public void moveZeroes(int[] nums) {
//         int n = nums.length;
//         int i=0;
//         int j=1;
//         int temp=0;
//         while(i<n-1 && j<n){
//             if(nums[i]==0 && nums[j]==0){
//                 //i++;
//                 j++;
//                 temp=nums[i];
//                 nums[i]=nums[j];
//                 nums[j]=temp;
//             }
//             else if(nums[i] == 0){
//                temp=nums[i];
//                nums[i]=nums[j];
//                nums[j]=temp;
//             }i++;j++;
//         }return ;
//     }
// }


class Solution {
    public void moveZeroes(int[] nums) {
        int k = 0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] != 0) {
                int temp = nums[k];
                nums[k] = nums[i];
                nums[i] = temp;
                k++;
            }
        }
    }
}











