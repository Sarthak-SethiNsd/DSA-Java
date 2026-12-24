public class L319_Bulb_Switcher {
    // Using Math (Perfect Squares)
    // Intuition: Bulb k is toggled once for each of its divisors. It stays ON only if toggled an odd number of times,
    // which happens if and only if k is a perfect square. The count of perfect squares <= n is floor(sqrt(n)).
    // Time Complexity: O(1)
    // Space Complexity: O(1)
    public int bulbSwitch(int n) {
        return (int)Math.sqrt(n);
    }
}
