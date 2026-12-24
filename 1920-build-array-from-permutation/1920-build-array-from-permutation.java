class Solution {
    public int[] buildArray(int[] nums) {
        int n=nums.length;
        int[] result=new int[n];//Create a new array of the same size to avoid modifying the original array
        for(int i=0;i<n;i++){//Traverse every index of the given array
            result[i]=nums[nums[i]];//First find nums[i], then use its value as an index to get the required element
        }
        return result;//Return the newly constructed array
    }
}
/* Practical Approach:
Create a new array of the same size as the given array
Traverse the given array using a for loop
Use nums[i] as an index to find the corresponding element in nums
Store the obtained element at index i of the new array
Return the new array */