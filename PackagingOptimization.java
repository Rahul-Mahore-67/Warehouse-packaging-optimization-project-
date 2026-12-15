import java.util.*;

// Warehouse Packaging Optimization
// Uses: array, sorting, greedy (first-fit decreasing), 0/1 knapsack
public class PackagingOptimization {

    // 1. Greedy packing: fewest boxes
    static List<List<Integer>> packItems(int[] items, int boxCapacity) {
        // sorting: largest first
        Integer[] sorted = Arrays.stream(items).boxed().toArray(Integer[]::new);
        Arrays.sort(sorted, Collections.reverseOrder());

        List<List<Integer>> boxes = new ArrayList<>();
        List<Integer> free = new ArrayList<>();      // free space in each box

        for (int item : sorted) {
            boolean placed = false;
            for (int i = 0; i < boxes.size(); i++) { // greedy: first box that fits
                if (free.get(i) >= item) {
                    boxes.get(i).add(item);
                    free.set(i, free.get(i) - item);
                    placed = true;
                    break;
                }
            }
            if (!placed) {                           // open a new box
                List<Integer> box = new ArrayList<>();
                box.add(item);
                boxes.add(box);
                free.add(boxCapacity - item);
            }
        }
        return boxes;
    }

    // 2. Knapsack: choose best items for limited capacity
    static int knapsack(int[] sizes, int[] values, int capacity) {
        int n = sizes.length;
        int[][] dp = new int[n + 1][capacity + 1];   // 2D array

        for (int i = 1; i <= n; i++) {
            for (int w = 0; w <= capacity; w++) {
                dp[i][w] = dp[i - 1][w];             // skip item
                if (sizes[i - 1] <= w) {             // take item
                    dp[i][w] = Math.max(dp[i][w],
                            dp[i - 1][w - sizes[i - 1]] + values[i - 1]);
                }
            }
        }
        return dp[n][capacity];
    }

    public static void main(String[] args) {
        int[] items = {8, 5, 4, 3, 2};
        List<List<Integer>> boxes = packItems(items, 10);
        System.out.println("Boxes used: " + boxes.size());
        for (int i = 0; i < boxes.size(); i++) {
            System.out.println("Box " + (i + 1) + ": " + boxes.get(i));
        }

        int[] sizes = {8, 5, 4, 3, 2};
        int[] values = {10, 7, 6, 4, 3};
        System.out.println("Best value in capacity 10: " + knapsack(sizes, values, 10));
    }
}