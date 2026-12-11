import java.util.*;

public class Main {
    static int longestConsecutive(int[] nums) {
        HashSet<Integer> numsH = new HashSet<>();
        for (int i : nums) numsH.add(i);


        int maxCount = 0;
        for (int n : numsH) {
            if (numsH.contains(n - 1)) continue;
            int count = 1;
            while (numsH.contains(n + count)) count++;
            maxCount = Math.max(count, maxCount);
        }

        return maxCount;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String line = scanner.nextLine();
        int[] nums;
        if (line.trim().isEmpty()) {
            nums = new int[0];
        } else {
            String[] numsStr = line.split(",");
            nums = new int[numsStr.length];
            for (int i = 0; i < numsStr.length; i++) {
                nums[i] = Integer.parseInt(numsStr[i].trim());
            }
        }
        System.out.println(longestConsecutive(nums));
    }
}
