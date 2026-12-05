# Week 18 Record

| Day | Date | Problem | Type | Solved Independently | Should Solve Again | What I Learned Today |
| --- | --- | --- | --- | --- | --- | --- |
| Day120 | 2026-11-30 | [Kama 46. 0/1 Knapsack](https://github.com/youngyangyang04/leetcode-master/blob/master/problems/%E8%83%8C%E5%8C%85%E7%90%86%E8%AE%BA%E5%9F%BA%E7%A1%8001%E8%83%8C%E5%8C%85-1.md) | Dynamic Programming / 0/1 Knapsack | No | Yes | 只想到用backtracking，但是效能太差 |
| Day121 | 2026-12-01 | [416. Partition Equal Subset Sum](https://leetcode.com/problems/partition-equal-subset-sum/) | Dynamic Programming / 0/1 Knapsack / Subset Sum | No | Yes | 想不出來，就算看完AI解釋還是一知半解 |
| Day122 | 2026-12-02 | [1049. Last Stone Weight II](https://leetcode.com/problems/last-stone-weight-ii/) | Dynamic Programming / 0/1 Knapsack / Partition | No | Yes | 跟昨天那題概念一模一樣，只不過需要先轉換一下，比較難 |
| Day123 | 2026-12-03 | [494. Target Sum](https://leetcode.com/problems/target-sum/) | Dynamic Programming / 0/1 Knapsack / Subset Sum | No | Yes | 還是想不出來 |
| Day124 | 2026-12-04 | [474. Ones and Zeroes](https://leetcode.com/problems/ones-and-zeroes/) | Dynamic Programming / 2D Capacity Knapsack | No | Yes | AI大略提點後有感覺大概怎麼解，不過在loop dp的時候常常迴圈條件搞錯 |
| Day125 | 2026-12-05 | [Kama 52. Complete Knapsack](https://github.com/youngyangyang04/leetcode-master/blob/master/problems/%E8%83%8C%E5%8C%85%E9%97%AE%E9%A2%98%E7%90%86%E8%AE%BA%E5%9F%BA%E7%A1%80%E5%AE%8C%E5%85%A8%E8%83%8C%E5%8C%85.md) | Dynamic Programming / Complete Knapsack |  |  |  |
| Day126 | 2026-12-06 | Sunday targeted review | Review |  |  | Compare two-dimensional and one-dimensional knapsack; explain capacity iteration direction. Use flagged problems if a coding review is needed. |

<br>

# Kamacoder 46: 携带研究材料 (0/1 Knapsack)

Link: https://kamacoder.com/problempage.php?pid=1046

## Problem
There are `M` items, each with a weight (space) and a value. The bag has capacity `N`.
Each item is taken **once or not at all**. Find the maximum total value.

- Input: `M N`, then `M` weights, then `M` values
- Limits: `M`, `N` up to 5000

## Key idea
For each item, either **skip** it or **take** it (if it fits), and keep the better result.

`dfs(i, remain)` = the max value obtainable from items `i` to the end, with `remain` space left.

- `i` is the item's **index**, not its weight
- Base case: `i == M` returns 0
- Skip: `dfs(i + 1, remain)`
- Take: `value[i] + dfs(i + 1, remain - weight[i])`
- Start: `dfs(0, N)`. No outer loop is needed.

## Mistakes in my first backtracking attempt
1. A `HashMap` keyed by weight overwrote items with the same weight.
2. Weight and value were mixed up in `sum`.
3. `map.get(i)` used the index as the key.
4. The best value wasn't recorded on every call.
5. It didn't compile (`myMap`, `Integer::parseInt`, `Arrays.stream` on a `List`).

Even when fixed, backtracking takes up to O(2^M) time, which is too slow for large inputs.

## Main solution: recursion + memo
Different earlier choices can reach the same `(i, remain)`. Its answer is always the same, so compute it once and cache it. `-1` means "not computed yet".

```java
int dfs(int i, int remain) {
    if (i == weight.length) return 0;
    if (memo[i][remain] != -1) return memo[i][remain];

    int skip = dfs(i + 1, remain);
    int take = 0;
    if (weight[i] <= remain) {
        take = value[i] + dfs(i + 1, remain - weight[i]);
    }

    memo[i][remain] = Math.max(skip, take);
    return memo[i][remain];
}
```

Before calling it, create `memo = new int[M][N + 1]`, fill it with `-1`, then call `dfs(0, N)`.

Time: O(M × N). Space: O(M × N).
At the largest limits, the memo holds about 25 million integers (about 100 MB for the data alone). If it exceeds the memory limit, use the 1D version.

## Later: 2D DP (bottom-up)
This replaces the recursive calls with a table. `dp[i][remain]` means the same as `dfs(i, remain)`.

```java
int[][] dp = new int[M + 1][N + 1]; // dp[M][*] = 0 is the base case

for (int i = M - 1; i >= 0; i--) {
    for (int remain = 0; remain <= N; remain++) {
        int skip = dp[i + 1][remain];
        int take = 0;
        if (weight[i] <= remain) {
            take = value[i] + dp[i + 1][remain - weight[i]];
        }
        dp[i][remain] = Math.max(skip, take);
    }
}
// answer: dp[0][N]
```

`i` goes **backward** because row `i` needs row `i + 1`.

Time: O(M × N). Space: O(M × N).

## Later: 1D DP
This is the same idea using loops and less memory, O(N).

```java
int[] dp = new int[N + 1];
for (int i = 0; i < M; i++) {
    for (int remain = N; remain >= weight[i]; remain--) {
        dp[remain] = Math.max(dp[remain], value[i] + dp[remain - weight[i]]);
    }
}
// answer: dp[N]
```

`remain` goes **backward** so that each item is used only once.

Learning path: backtracking → memo → 2D DP → 1D DP

## Similar LeetCode problems
| Problem | What changes |
|---|---|
| [416. Partition Equal Subset Sum](https://leetcode.com/problems/partition-equal-subset-sum/) | Can a subset reach `sum / 2`? (`sum` must be even) |
| [1049. Last Stone Weight II](https://leetcode.com/problems/last-stone-weight-ii/) | Get as close to `sum / 2` as possible |
| [2915. Longest Subsequence That Sums to Target](https://leetcode.com/problems/length-of-the-longest-subsequence-that-sums-to-target/) | Maximize the count with an exact sum |
| [494. Target Sum](https://leetcode.com/problems/target-sum/) | Count the ways |
| [474. Ones and Zeroes](https://leetcode.com/problems/ones-and-zeroes/) | Two capacity limits |
| [879. Profitable Schemes](https://leetcode.com/problems/profitable-schemes/) | Count plans with a minimum profit |
| [2291. Maximum Profit From Trading Stocks](https://leetcode.com/problems/maximum-profit-from-trading-stocks/) (Premium) | Closest match: budget and profit |