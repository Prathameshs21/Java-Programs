public class TwoSum {
    public static void main(String[] args) {
        int[] nums = {2, 7, 11, 15}; // input array
        int target = 9;              // target sum
        
        // Outer loop
        for (int i = 0; i < 4; i++) {
            // Inner loop
            for (int j = i + 1; j < 4; j++) {
                if (nums[i] + nums[j] == target) {
                    System.out.println("Indices: " + i + " and " + j);
                    System.out.println("Numbers: " + nums[i] + " and " + nums[j]);
                }
            }
        }
    }
}
