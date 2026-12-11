import java.util.*;

public class Main {
    static int[] twoSum(int[] numbers, int target) {
        int l = 0;
        int r = numbers.length - 1;

        while (l < r) {
            int sum = numbers[l] + numbers[r];
            if (sum == target) return new int[] {l + 1, r + 1};
            if (sum > target) r--;
            else l++;
        }

        return new int[] {-1, -1};
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String[] numsStr = scanner.nextLine().split(",");
        int[] numbers = new int[numsStr.length];
        for (int i = 0; i < numsStr.length; i++) {
            numbers[i] = Integer.parseInt(numsStr[i].trim());
        }
        int target = Integer.parseInt(scanner.nextLine().trim());
        int[] result = twoSum(numbers, target);
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < result.length; i++) {
            if (i > 0) sb.append(",");
            sb.append(result[i]);
        }
        System.out.println(sb);
    }
}
