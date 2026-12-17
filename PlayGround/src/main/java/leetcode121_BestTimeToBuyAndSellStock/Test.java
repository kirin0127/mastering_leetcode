package leetcode121_BestTimeToBuyAndSellStock;

import java.util.Arrays;

public class Test {
    public static void main(String[] args) {
        Test test = new Test();
        test.testCase1();
        test.testCase2();
        test.testCase3();
    }

    void testCase1() {
        check(1, new int[]{7, 1, 5, 3, 6, 4}, 5);
    }

    void testCase2() {
        check(2, new int[]{7, 6, 4, 3, 1}, 0);
    }

    void testCase3() {
        check(3, new int[]{2, 4, 1}, 2);
    }

    private void check(int example, int[] prices, int expected) {
        String input = Arrays.toString(prices);
        try {
            int actual = new Solution().maxProfit(prices);
            System.out.println("Example " + example
                    + (actual == expected ? " passed" : " failed")
                    + ". Input: " + input + ", expected: " + expected + ", actual: " + actual);
        } catch (UnsupportedOperationException e) {
            System.out.println("Example " + example
                    + ("Not implemented yet".equals(e.getMessage()) ? " unfinished: " : " error: ") + e);
        } catch (Exception e) {
            System.out.println("Example " + example + " error: " + e);
            e.printStackTrace(System.out);
        }
    }
}
