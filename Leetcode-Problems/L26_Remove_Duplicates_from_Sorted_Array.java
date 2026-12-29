public class L26_Remove_Duplicates_from_Sorted_Array {
    // Using Two Pointers
    // Intuition: Because the array is sorted, duplicate elements are adjacent.
    // Pointer `k` tracks the next position for a unique element, while `i` scans the array.
    // Whenever nums[i] != nums[i - 1], we found a new unique value: place it at nums[k] and increment `k`.
    // Time Complexity: O(n) — single pass through the array.
    // Space Complexity: O(1) — modified in-place with constant extra space.
    public int removeDuplicates(int[] nums) {
        int k=1;
        for(int i=1;i<nums.length;i++){
            if(nums[i]!=nums[i-1]){
                nums[k]=nums[i];
                k++;
            }
        }
        return k;
    }
}
