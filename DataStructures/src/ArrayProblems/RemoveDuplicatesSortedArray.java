package ArrayProblems;
//Given a sorted array nums, remove the duplicates in-place such that each element
//appears only once and returns the new length. Do not allocate extra space for another array;
//you must do this by modifying the input array in-place with O(1) extra memory.
//Input: nums = [1, 1, 2]
//Output: 2
public class RemoveDuplicatesSortedArray {
    public static void main(String[] args) {
        System.out.println(removeDuplicates(new int[]{1, 1, 2, 2, 2, 4, 4}));
    }

    public static int removeDuplicates(int[] nums) {
        int length = nums.length;
        int index = 0;

        if(length == 0) {
            return 0;
        }

        for(int j = 1; j < length; j++) {
            if(nums[index] != nums[j]){
                index++;
                nums[index] = nums[j];
            }
        }
        return index + 1;
    }

}
