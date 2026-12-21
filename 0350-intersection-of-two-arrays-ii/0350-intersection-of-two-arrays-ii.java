class Solution {
    public int[] intersect(int[] nums1, int[] nums2) {
        Arrays.sort(nums1);//Sort both arrays to compare elements using two pointers
        Arrays.sort(nums2);

        ArrayList<Integer> list=new ArrayList<>();//Store common elements dynamically as their count is unknown

        int i=0,j=0;//Initialize pointers for both arrays from index 0
        while(i<nums1.length && j<nums2.length){//Continue while both pointers are within valid array indices
            if(nums1[i] == nums2[j]){//If elements match, store the element and move both pointers
                list.add(nums1[i]);
                i++;
                j++;
            }
            else if(nums1[i] < nums2[j]){//If nums1 element is smaller, move 'i' to find a possible match
                i++;
            }
            else{//If nums2 element is smaller, move 'j' to find a possible match
                j++;
            }
        }
        int[] result=new int[list.size()];//Create an integer array with exactly enough space for the result

        for(int k=0;k<result.length;k++){//Copy each element from ArrayList into the integer array
            result[k]=list.get(k);
        }
        return result;
    }
}
/* Practical Approach:
Sort both arrays in ascending order
Initialize two pointers i and j at index 0.
If elements are equal, add to ans and increment both pointers
If nums1[i] < nums2[j], increment i
If nums1[i] > nums2[j], increment j
Continue while both pointers are within array boundaries
Convert the ArrayList into an integer array and return it */