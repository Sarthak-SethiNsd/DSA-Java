public class L3894_Traffic_Signal_Color {
    // Using Conditional Checks
    // Intuition: Directly map the given timer value to its corresponding traffic signal color
    // using the problem rules (0 -> Green, 30 -> Orange, (30, 90] -> Red, otherwise Invalid).
    // Time Complexity: O(1)
    // Space Complexity: O(1)
    public String trafficSignal(int timer) {
        if(timer == 0) return "Green";
        else if(timer == 30) return "Orange";
        else if(timer > 30 && timer <= 90) return "Red";
        return "Invalid";
    }
}
