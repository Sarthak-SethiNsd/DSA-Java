/* The isBadVersion API is defined in the parent class VersionControl.
   boolean isBadVersion(int version); */

public class L278_First_Bad_Version extends VersionControl {
    // Using Binary Search
    // Intuition: Versions follow a monotonic pattern [good, ..., good, bad, ..., bad].
    // Use binary search with `mid = low + (high - low) / 2` to avoid overflow:
    // if `mid` is bad, the first bad version is at or before `mid` (`high = mid`);
    // otherwise it must be after `mid` (`low = mid + 1`).
    // Time Complexity: O(log n) — search space is halved each iteration.
    // Space Complexity: O(1) — only constant extra pointers are used.
    public int firstBadVersion(int n) {
        int low=1,high=n;
        while(low<high){
            int mid=low+(high-low)/2;
            if(isBadVersion(mid)) high=mid;
            else low=mid+1;
        }
        return low;
    }
}
