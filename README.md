# Coding Exercises

Java coding exercises and a dependency-cycle checker, built with Gradle.

## Requirements

JDK 17 or newer. The Gradle Wrapper downloads and runs the pinned Gradle version, so a separate Gradle installation is not needed.

## Build and run

```sh
./gradlew build
./gradlew run
```

Application code is under `src/main/java/com/github/weitianyi1993/coding`. LeetCode solutions are organized into `leetcode.cn` and `leetcode.us` packages, and dependency graph utilities live in the `dependency` package.

## LeetCode Review List

Priority uses a 1–5 scale, where 5 is the highest. The two problems added today are rated 5; earlier additions start at 2. Update the level as review priorities change.

| Level | Region | Problem | Solution |
|---:|:---:|---|---|
| 5 | CN | 1871. 跳跃游戏 VII | [Java](src/main/java/com/github/weitianyi1993/coding/leetcode/cn/JumpGameVII.java) · [LeetCode](https://leetcode.cn/problems/jump-game-vii/) |
| 5 | CN | 1793. 好子数组的最大分数 | [Java](src/main/java/com/github/weitianyi1993/coding/leetcode/cn/MaximumScoreOfAGoodSubarray.java) · [LeetCode](https://leetcode.cn/problems/maximum-score-of-a-good-subarray/) |
| 5 | CN | 26. 删除有序数组中的重复项 | [Java](src/main/java/com/github/weitianyi1993/coding/leetcode/cn/RemoveDuplicatesFromSortedArray.java) · [LeetCode](https://leetcode.cn/problems/remove-duplicates-from-sorted-array/) |
| 4 | CN | 374. 猜数字大小 | [Java](src/main/java/com/github/weitianyi1993/coding/leetcode/cn/GuessNumberHigherOrLower.java) · [LeetCode](https://leetcode.cn/problems/guess-number-higher-or-lower/) |
| 5 | CN | 69. x 的平方根 | [Java](src/main/java/com/github/weitianyi1993/coding/leetcode/cn/SqrtX.java) · [LeetCode](https://leetcode.cn/problems/sqrtx/) |
| 5 | CN | 275. H 指数 II | [Java](src/main/java/com/github/weitianyi1993/coding/leetcode/cn/HIndexII.java) · [LeetCode](https://leetcode.cn/problems/h-index-ii/) |
| 5 | CN | 668. 乘法表中第 k 小的数 | [Java](src/main/java/com/github/weitianyi1993/coding/leetcode/cn/KthSmallestNumberInMultiplicationTable.java) · [LeetCode](https://leetcode.cn/problems/kth-smallest-number-in-multiplication-table/) |
| 5 | CN | 1539. 第 k 个缺失的正整数 | [Java](src/main/java/com/github/weitianyi1993/coding/leetcode/cn/KthMissingPositiveNumber.java) · [LeetCode](https://leetcode.cn/problems/kth-missing-positive-number/) |
| 5 | CN | 4008. 击败所有怪物的最小初始强度 | [Java](src/main/java/com/github/weitianyi1993/coding/leetcode/cn/MinimumInitialStrengthToDefeatAllMonsters.java) · [LeetCode](https://leetcode.cn/problems/minimum-initial-strength-to-defeat-all-monsters/) |
| 5 | CN | 2576. 找出最多标记下标 | [Java](src/main/java/com/github/weitianyi1993/coding/leetcode/cn/FindTheMaximumNumberOfMarkedIndices.java) · [LeetCode](https://leetcode.cn/problems/find-the-maximum-number-of-marked-indices/) |
| 5 | CN | 2444. 固定界限子数组的数目 | [Java](src/main/java/com/github/weitianyi1993/coding/leetcode/cn/CountSubarraysWithFixedBounds.java) · [LeetCode](https://leetcode.cn/problems/count-subarrays-with-fixed-bounds/) |
| 5 | CN | 1234. 替换子串得到平衡字符串 | [Java](src/main/java/com/github/weitianyi1993/coding/leetcode/cn/ReplaceTheSubstringForBalancedString.java) · [LeetCode](https://leetcode.cn/problems/replace-the-substring-for-balanced-string/) |
| 5 | CN | 1574. 删除最短的子数组使剩余数组有序 | [Java](src/main/java/com/github/weitianyi1993/coding/leetcode/cn/ShortestSubarrayToBeRemovedToMakeArraySorted.java) · [LeetCode](https://leetcode.cn/problems/shortest-subarray-to-be-removed-to-make-array-sorted/) |
| 4 | CN | 3936. 将 0 移到末尾的最少交换次数 | [Java](src/main/java/com/github/weitianyi1993/coding/leetcode/cn/MinimumSwapsToMoveZerosToEnd.java) · [LeetCode](https://leetcode.cn/problems/minimum-swaps-to-move-zeros-to-end/) |
| 4 | CN | 2825. 循环增长使字符串子序列等于另一个字符串 | [Java](src/main/java/com/github/weitianyi1993/coding/leetcode/cn/MakeStringASubsequenceUsingCyclicIncrements.java) · [LeetCode](https://leetcode.cn/problems/make-string-a-subsequence-using-cyclic-increments/) |
| 4 | CN | 350. 两个数组的交集 II | [Java](src/main/java/com/github/weitianyi1993/coding/leetcode/cn/IntersectionOfTwoArraysII.java) · [LeetCode](https://leetcode.cn/problems/intersection-of-two-arrays-ii/) |
| 5 | CN | 2762. 不间断子数组 | [Java](src/main/java/com/github/weitianyi1993/coding/leetcode/cn/ContinuousSubarrays.java) · [LeetCode](https://leetcode.cn/problems/continuous-subarrays/) |
| 3 | CN | 3694. 删除子字符串后不同的终点 | [Java](src/main/java/com/github/weitianyi1993/coding/leetcode/cn/DistinctPointsReachableAfterSubstringRemoval.java) · [LeetCode](https://leetcode.cn/problems/distinct-points-reachable-after-substring-removal/) |
| 4 | CN | 3439. 重新安排会议得到最多空余时间 I | [Java](src/main/java/com/github/weitianyi1993/coding/leetcode/cn/RescheduleMeetingsForMaximumFreeTimeI.java) · [LeetCode](https://leetcode.cn/problems/reschedule-meetings-for-maximum-free-time-i/) |
| 3 | CN | 2904. 最短且字典序最小的美丽子字符串 | [Java](src/main/java/com/github/weitianyi1993/coding/leetcode/cn/ShortestAndLexicographicallySmallestBeautifulSubstring.java) · [LeetCode](https://leetcode.cn/problems/shortest-and-lexicographically-smallest-beautiful-string/) |
| 2 | US | 388. Longest Absolute File Path | [Java](src/main/java/com/github/weitianyi1993/coding/leetcode/us/LongestAbsoluteFilePath.java) |
| 4 | CN | 278. 第一个错误的版本 | [Java](src/main/java/com/github/weitianyi1993/coding/leetcode/cn/FirstBadVersion.java) · [LeetCode](https://leetcode.cn/problems/first-bad-version/) |
| 2 | US | 269. Alien Dictionary | [Java](src/main/java/com/github/weitianyi1993/coding/leetcode/us/AlienDictionary.java) |
| 2 | US | 207. Course Schedule | [Java](src/main/java/com/github/weitianyi1993/coding/leetcode/us/CourseSchedule.java) |
| 2 | US | 210. Course Schedule II | [Java](src/main/java/com/github/weitianyi1993/coding/leetcode/us/CourseScheduleII.java) |
| 2 | US | 802. Find Eventual Safe States | [Java](src/main/java/com/github/weitianyi1993/coding/leetcode/us/FindEventualSafeStates.java) |
| 2 | US | 165. Compare Version Numbers | [Java](src/main/java/com/github/weitianyi1993/coding/leetcode/us/CompareVersionNumbers.java) |
| 2 | CN | 1456. 定长子串中元音的最大数目 | [Java](src/main/java/com/github/weitianyi1993/coding/leetcode/cn/MaximumNumberOfVowelsInSubstringOfGivenLength.java) |
| 2 | CN | 35. 搜索插入位置 | [Java](src/main/java/com/github/weitianyi1993/coding/leetcode/cn/SearchInsertPosition.java) · [LeetCode](https://leetcode.cn/problems/search-insert-position/) |
| 3 | CN | 704. 二分查找 | [Java](src/main/java/com/github/weitianyi1993/coding/leetcode/cn/BinarySearch.java) · [LeetCode](https://leetcode.cn/problems/binary-search/) |
| 3 | CN | 410. 分割数组的最大值 | [Java](src/main/java/com/github/weitianyi1993/coding/leetcode/cn/SplitArrayLargestSum.java) · [LeetCode](https://leetcode.cn/problems/split-array-largest-sum/) |
| 3 | CN | 2529. 正整数和负整数的最大计数 | [Java](src/main/java/com/github/weitianyi1993/coding/leetcode/cn/MaximumCountOfPositiveAndNegativeInteger.java) · [LeetCode](https://leetcode.cn/problems/maximum-count-of-positive-integer-and-negative-integer/) |
| 3 | CN | 2080. 区间内查询数字的频率 | [Java](src/main/java/com/github/weitianyi1993/coding/leetcode/cn/RangeFreqQuery.java) · [LeetCode](https://leetcode.cn/problems/range-frequency-queries/) |
| 3 | CN | 1898. 可移除字符的最大数目 | [Java](src/main/java/com/github/weitianyi1993/coding/leetcode/cn/MaximumNumberOfRemovableCharacters.java) · [LeetCode](https://leetcode.cn/problems/maximum-number-of-removable-characters/) |
| 4 | CN | 3488. 距离最小相等元素查询 | [Java](src/main/java/com/github/weitianyi1993/coding/leetcode/cn/ClosestEqualElementQueries.java) · [LeetCode](https://leetcode.cn/problems/closest-equal-element-queries/) |
| 3 | CN | 3296. 移山所需的最少秒数 | [Java](src/main/java/com/github/weitianyi1993/coding/leetcode/cn/MinimumNumberOfSecondsToMakeMountainHeightZero.java) · [LeetCode](https://leetcode.cn/problems/minimum-number-of-seconds-to-make-mountain-height-zero/) |
| 4 | CN | 1802. 有界数组中指定下标处的最大值 | [Java](src/main/java/com/github/weitianyi1993/coding/leetcode/cn/MaximumValueAtAGivenIndexInABoundedArray.java) · [LeetCode](https://leetcode.cn/problems/maximum-value-at-a-given-index-in-a-bounded-array/) |
| 5 | CN | 131. 分割回文串（两种解法，重点复习选或不选） | [Java](src/main/java/com/github/weitianyi1993/coding/leetcode/cn/PalindromePartitioning.java) · [LeetCode](https://leetcode.cn/problems/palindrome-partitioning/) |
| 4 | CN | 46. 全排列 | [Java](src/main/java/com/github/weitianyi1993/coding/leetcode/cn/Permutations.java) · [LeetCode](https://leetcode.cn/problems/permutations/) |
| 3 | CN | 90. 子集 II | [Java](src/main/java/com/github/weitianyi1993/coding/leetcode/cn/SubsetsII.java) · [LeetCode](https://leetcode.cn/problems/subsets-ii/) |
| 3 | CN | 77. 组合 | [Java](src/main/java/com/github/weitianyi1993/coding/leetcode/cn/Combinations.java) · [LeetCode](https://leetcode.cn/problems/combinations/) |
| 4 | CN | 216. 组合总和 III | [Java](src/main/java/com/github/weitianyi1993/coding/leetcode/cn/CombinationSumIII.java) · [LeetCode](https://leetcode.cn/problems/combination-sum-iii/) |
| 4 | CN | 805. 数组的均值分割 | [Java](src/main/java/com/github/weitianyi1993/coding/leetcode/cn/SplitArrayWithSameAverage.java) · [LeetCode](https://leetcode.cn/problems/split-array-with-same-average/) |
| 4 | CN | 3376. 破解锁的最少时间 I | [Java](src/main/java/com/github/weitianyi1993/coding/leetcode/cn/MinimumTimeToBreakLocksI.java) · [LeetCode](https://leetcode.cn/problems/minimum-time-to-break-locks-i/) |
| 3 | CN | 491. 非递减子序列 | [Java](src/main/java/com/github/weitianyi1993/coding/leetcode/cn/NonDecreasingSubsequences.java) · [LeetCode](https://leetcode.cn/problems/non-decreasing-subsequences/) |
| 5 | CN | 3850. 统计结果等于 K 的序列数目（记忆化搜索） | [Java](src/main/java/com/github/weitianyi1993/coding/leetcode/cn/CountSequencesToK.java) · [LeetCode](https://leetcode.cn/problems/count-sequences-to-k/) |
| 5 | CN | 1079. 活字印刷 | [Java](src/main/java/com/github/weitianyi1993/coding/leetcode/cn/LetterTilePossibilities.java) · [LeetCode](https://leetcode.cn/problems/letter-tile-possibilities/) |
| 3 | CN | 3566. 等积子集的划分方案 | [Java](src/main/java/com/github/weitianyi1993/coding/leetcode/cn/PartitionArrayIntoTwoEqualProductSubsets.java) · [LeetCode](https://leetcode.cn/problems/partition-array-into-two-equal-product-subsets/) |
| 4 | CN | 2850. 将石头分散到网格图的最少移动次数 | [Java](src/main/java/com/github/weitianyi1993/coding/leetcode/cn/MinimumMovesToSpreadStonesOverGrid.java) · [LeetCode](https://leetcode.cn/problems/minimum-moves-to-spread-stones-over-grid/) |
| 3 | CN | 2044. 统计按位或能得到最大值的子集数目 | [Java](src/main/java/com/github/weitianyi1993/coding/leetcode/cn/CountNumberOfMaximumBitwiseOrSubsets.java) · [LeetCode](https://leetcode.cn/problems/count-number-of-maximum-bitwise-or-subsets/) |
| 2 | CN | 687. 最长同值路径 | [Java](src/main/java/com/github/weitianyi1993/coding/leetcode/cn/LongestUnivaluePath.java) · [LeetCode](https://leetcode.cn/problems/longest-univalue-path/) |
| 2 | CN | 113. 路径总和 II | [Java](src/main/java/com/github/weitianyi1993/coding/leetcode/cn/PathSumII.java) · [LeetCode](https://leetcode.cn/problems/path-sum-ii/) |
| 5 | CN | 654. 最大二叉树 | [Java](src/main/java/com/github/weitianyi1993/coding/leetcode/cn/MaximumBinaryTree.java) · [LeetCode](https://leetcode.cn/problems/maximum-binary-tree/) |
| 4 | CN | 834. 树中距离之和 | [Java](src/main/java/com/github/weitianyi1993/coding/leetcode/cn/SumOfDistancesInTree.java) · [LeetCode](https://leetcode.cn/problems/sum-of-distances-in-tree/) |
| 4 | CN | 1457. 二叉树中的伪回文路径 | [Java](src/main/java/com/github/weitianyi1993/coding/leetcode/cn/PseudoPalindromicPathsInABinaryTree.java) · [LeetCode](https://leetcode.cn/problems/pseudo-palindromic-paths-in-a-binary-tree/)
| 5 | CN | 1123. 最深叶节点的最近公共祖先 | [Java](src/main/java/com/github/weitianyi1993/coding/leetcode/cn/LowestCommonAncestorOfDeepestLeaves.java) · [LeetCode](https://leetcode.cn/problems/lowest-common-ancestor-of-deepest-leaves/) |
| 4 | CN | 998. 最大二叉树 II | [Java](src/main/java/com/github/weitianyi1993/coding/leetcode/cn/MaximumBinaryTreeII.java) · [LeetCode](https://leetcode.cn/problems/maximum-binary-tree-ii/) |
| 3 | CN | 968. 监控二叉树（太难了，不太值得记忆） | [Java](src/main/java/com/github/weitianyi1993/coding/leetcode/cn/BinaryTreeCameras.java) · [LeetCode](https://leetcode.cn/problems/binary-tree-cameras/) |
| 2 | CN | 2385. 感染二叉树需要的总时间 | [Java](src/main/java/com/github/weitianyi1993/coding/leetcode/cn/AmountOfTimeForBinaryTreeToBeInfected.java) · [LeetCode](https://leetcode.cn/problems/amount-of-time-for-binary-tree-to-be-infected/) |
| 3 | CN | 437. 路径总和 III | [Java](src/main/java/com/github/weitianyi1993/coding/leetcode/cn/PathSumIII.java) · [LeetCode](https://leetcode.cn/problems/path-sum-iii/) |
| 4 | CN | 2096. 从二叉树一个节点到另一个节点每一步的方向 | [Java](src/main/java/com/github/weitianyi1993/coding/leetcode/cn/StepByStepDirectionsFromABinaryTreeNodeToAnother.java) · [LeetCode](https://leetcode.cn/problems/step-by-step-directions-from-a-binary-tree-node-to-another/) |
| 4 | CN | 1008. 前序遍历构造二叉搜索树 | [Java](src/main/java/com/github/weitianyi1993/coding/leetcode/cn/ConstructBinarySearchTreeFromPreorderTraversal.java) · [LeetCode](https://leetcode.cn/problems/construct-binary-search-tree-from-preorder-traversal/) |
| 5 | CN | 743. 网络延迟时间（两种解法） | [朴素 Dijkstra](src/main/java/com/github/weitianyi1993/coding/leetcode/cn/NetworkDelayTime.java) · [优先队列 Dijkstra](src/main/java/com/github/weitianyi1993/coding/leetcode/cn/NetworkDelayTimePriorityQueue.java) · [LeetCode](https://leetcode.cn/problems/network-delay-time/) |
| 4 | CN | 892. 三维形体的表面积 | [Java](src/main/java/com/github/weitianyi1993/coding/leetcode/cn/SurfaceAreaOf3DShapes.java) · [LeetCode](https://leetcode.cn/problems/surface-area-of-3d-shapes/) |
| 4 | CN | 2290. 到达角落需要移除障碍物的最小数目（复习 0-1 BFS） | [Java](src/main/java/com/github/weitianyi1993/coding/leetcode/cn/MinimumObstacleRemovalToReachCorner.java) · [LeetCode](https://leetcode.cn/problems/minimum-obstacle-removal-to-reach-corner/) |
| 1 | CN | 1091. 二进制矩阵中的最短路径 | [Java](src/main/java/com/github/weitianyi1993/coding/leetcode/cn/ShortestPathInBinaryMatrix.java) · [LeetCode](https://leetcode.cn/problems/shortest-path-in-binary-matrix/) |
| 1 | CN | 3015. 按距离统计房屋对数目 I | [Java](src/main/java/com/github/weitianyi1993/coding/leetcode/cn/CountTheNumberOfHousesAtACertainDistanceI.java) · [LeetCode](https://leetcode.cn/problems/count-the-number-of-houses-at-a-certain-distance-i/) |
| 4 | CN | 547. 省份数量 | [Java](src/main/java/com/github/weitianyi1993/coding/leetcode/cn/NumberOfProvinces.java) · [LeetCode](https://leetcode.cn/problems/number-of-provinces/) |
| 4 | CN | 2115. 从给定原材料中找到所有可以做出的菜 | [Java](src/main/java/com/github/weitianyi1993/coding/leetcode/cn/FindAllPossibleRecipesFromGivenSupplies.java) · [LeetCode](https://leetcode.cn/problems/find-all-possible-recipes-from-given-supplies/) |
| 5 | CN | 3600. Maximize Spanning Tree Stability with Upgrades | [Java](src/main/java/com/github/weitianyi1993/coding/leetcode/cn/MaximizeSpanningTreeStabilityWithUpgrades.java) · [LeetCode](https://leetcode.cn/problems/maximize-spanning-tree-stability-with-upgrades/) |
| 4 | CN | 3112. 访问消失节点的最少时间 | [Java](src/main/java/com/github/weitianyi1993/coding/leetcode/cn/MinimumTimeToVisitDisappearingNodes.java) · [LeetCode](https://leetcode.cn/problems/minimum-time-to-visit-disappearing-nodes/) |
| 1 | CN | 1162. 地图分析 | [Java](src/main/java/com/github/weitianyi1993/coding/leetcode/cn/AsFarFromLandAsPossible.java) · [LeetCode](https://leetcode.cn/problems/as-far-from-land-as-possible/) |
| 1 | CN | 3619. 总价值可以被 K 整除的岛屿数目 | [Java](src/main/java/com/github/weitianyi1993/coding/leetcode/cn/CountIslandsWithTotalValueDivisibleByK.java) · [LeetCode](https://leetcode.cn/problems/count-islands-with-total-value-divisible-by-k/) |
| 5 | CN | 1129. 颜色交替的最短路径 | [Java](src/main/java/com/github/weitianyi1993/coding/leetcode/cn/ShortestPathWithAlternatingColors.java) · [LeetCode](https://leetcode.cn/problems/shortest-path-with-alternating-colors/) |
| 1 | CN | 797. All Paths From Source to Target | [Java](src/main/java/com/github/weitianyi1993/coding/leetcode/cn/AllPathsFromSourceToTarget.java) · [LeetCode](https://leetcode.cn/problems/all-paths-from-source-to-target/) |
| 5 | CN | 2039. 网络空闲的时刻（偏数学推导） | [Java](src/main/java/com/github/weitianyi1993/coding/leetcode/cn/TheTimeWhenTheNetworkBecomesIdle.java) · [LeetCode](https://leetcode.cn/problems/the-time-when-the-network-becomes-idle/) |
| 2 | CN | 3604. 有向图中到达终点的最少时间 | [Java](src/main/java/com/github/weitianyi1993/coding/leetcode/cn/MinimumTimeToReachDestinationInDirectedGraph.java) · [LeetCode](https://leetcode.cn/problems/minimum-time-to-reach-destination-in-directed-graph/) |
| 5 | CN | 416. Partition Equal Subset Sum（两种解法） | [Java](src/main/java/com/github/weitianyi1993/coding/leetcode/cn/PartitionEqualSubsetSum.java) · [LeetCode](https://leetcode.cn/problems/partition-equal-subset-sum/) |
| 2 | CN | 322. 零钱兑换（两种解法） | [Java](src/main/java/com/github/weitianyi1993/coding/leetcode/cn/CoinChange.java) · [LeetCode](https://leetcode.cn/problems/coin-change/) |
| 5 | CN | 300. 最长递增子序列 | [Java](src/main/java/com/github/weitianyi1993/coding/leetcode/cn/LongestIncreasingSubsequence.java) · [LeetCode](https://leetcode.cn/problems/longest-increasing-subsequence/) |
| 1 | CN | 746. 使用最小花费爬楼梯 | [Java](src/main/java/com/github/weitianyi1993/coding/leetcode/cn/MinCostClimbingStairs.java) · [LeetCode](https://leetcode.cn/problems/min-cost-climbing-stairs/) |
| 1 | CN | 122. 买卖股票的最佳时机 II | [Java](src/main/java/com/github/weitianyi1993/coding/leetcode/cn/BestTimeToBuyAndSellStockII.java) · [LeetCode](https://leetcode.cn/problems/best-time-to-buy-and-sell-stock-ii/) |
| 5 | CN | 494. 目标和 | [Java](src/main/java/com/github/weitianyi1993/coding/leetcode/cn/TargetSum.java) · [LeetCode](https://leetcode.cn/problems/target-sum/) |
| 2 | CN | 198. 打家劫舍 | [Java](src/main/java/com/github/weitianyi1993/coding/leetcode/cn/HouseRobber.java) · [LeetCode](https://leetcode.cn/problems/house-robber/) |
| 3 | CN | 583. 两个字符串的删除操作 | [Java](src/main/java/com/github/weitianyi1993/coding/leetcode/cn/DeleteOperationForTwoStrings.java) · [LeetCode](https://leetcode.cn/problems/delete-operation-for-two-strings/) |
| 5 | CN | 2915. 和为目标值的最长子序列的长度（容易搞错状态转换） | [Java](src/main/java/com/github/weitianyi1993/coding/leetcode/cn/LengthOfTheLongestSubsequenceThatSumsToTarget.java) · [LeetCode](https://leetcode.cn/problems/length-of-the-longest-subsequence-that-sums-to-target/) |
| 2 | CN | 712. 两个字符串的最小ASCII删除和 | [Java](src/main/java/com/github/weitianyi1993/coding/leetcode/cn/MinimumASCIIDeleteSumForTwoStrings.java) · [LeetCode](https://leetcode.cn/problems/minimum-ascii-delete-sum-for-two-strings/) |
| 5 | CN | 2826. 将三个组排序（容易跟 LIS 混淆） | [Java](src/main/java/com/github/weitianyi1993/coding/leetcode/cn/SortingThreeGroups.java) · [LeetCode](https://leetcode.cn/problems/sorting-three-groups/) |
| 4 | CN | 3877. 达到目标异或值的最少删除次数 | [Java](src/main/java/com/github/weitianyi1993/coding/leetcode/cn/MinimumRemovalsToAchieveTargetXor.java) · [LeetCode](https://leetcode.cn/problems/minimum-removals-to-achieve-target-xor/) |
| 1 | CN | 3693. 爬楼梯 II | [Java](src/main/java/com/github/weitianyi1993/coding/leetcode/cn/ClimbingStairsII.java) · [LeetCode](https://leetcode.cn/problems/climbing-stairs-ii/) |
| 5 | CN | 3592. 硬币面值还原 | [Java](src/main/java/com/github/weitianyi1993/coding/leetcode/cn/InverseCoinChange.java) · [LeetCode](https://leetcode.cn/problems/inverse-coin-change/) |
| 4 | CN | 3676. 碗子数组的数目 | [Java](src/main/java/com/github/weitianyi1993/coding/leetcode/cn/CountBowlSubarrays.java) · [LeetCode](https://leetcode.cn/problems/count-bowl-subarrays/) |
| 5 | CN | 907. 子数组的最小值之和 | [Java](src/main/java/com/github/weitianyi1993/coding/leetcode/cn/SumOfSubarrayMinimums.java) · [LeetCode](https://leetcode.cn/problems/sum-of-subarray-minimums/) |
| 5 | CN | 456. 132 模式 | [Java](src/main/java/com/github/weitianyi1993/coding/leetcode/cn/Pattern132.java) · [LeetCode](https://leetcode.cn/problems/132-pattern/) |
| 5 | CN | 2104. 子数组范围和（最大值-最小值） | [Java](src/main/java/com/github/weitianyi1993/coding/leetcode/cn/SumOfSubarrayRanges.java) · [LeetCode](https://leetcode.cn/problems/sum-of-subarray-ranges/) |
| 5 | CN | 1438. 绝对差不超过限制的最长连续子数组 | [Java](src/main/java/com/github/weitianyi1993/coding/leetcode/cn/LongestContinuousSubarrayWithAbsoluteDiffLessThanOrEqualToLimit.java) · [LeetCode](https://leetcode.cn/problems/longest-continuous-subarray-with-absolute-diff-less-than-or-equal-to-limit/) |
| 5 | CN | 221. 最大正方形 | [Java](src/main/java/com/github/weitianyi1993/coding/leetcode/cn/MaximalSquare.java) · [LeetCode](https://leetcode.cn/problems/maximal-square/) |
| 5 | CN | 1856. 子数组最小乘积的最大值 | [Java](src/main/java/com/github/weitianyi1993/coding/leetcode/cn/MaximumSubarrayMinProduct.java) · [LeetCode](https://leetcode.cn/problems/maximum-subarray-min-product/) |
| 2 | CN | 239. 滑动窗口最大值 | [Java](src/main/java/com/github/weitianyi1993/coding/leetcode/cn/SlidingWindowMaximum.java) · [LeetCode](https://leetcode.cn/problems/sliding-window-maximum/) |
| 2 | CN | 3829. 设计共享出行系统 | [Java](src/main/java/com/github/weitianyi1993/coding/leetcode/cn/RideSharingSystem.java) · [LeetCode](https://leetcode.cn/problems/design-ride-sharing-system/) |
| 4 | CN | 2866. 美丽塔 II | [Java](src/main/java/com/github/weitianyi1993/coding/leetcode/cn/BeautifulTowersII.java) · [LeetCode](https://leetcode.cn/problems/beautiful-towers-ii/) |
| 2 | CN | 4016. 两个不重叠子正方形的最大面积 | [Java](src/main/java/com/github/weitianyi1993/coding/leetcode/cn/MaximumAreaOfTwoNonOverlappingSquareSubmatrices.java) · [LeetCode](https://leetcode.cn/problems/maximum-area-of-two-non-overlapping-square-submatrices/) |
| 4 | CN | 3589. 计数质数间隔平衡子数组 | [Java](src/main/java/com/github/weitianyi1993/coding/leetcode/cn/CountPrimeGapBalancedSubarrays.java) |
| 1 | CN | 1504. 统计全 1 子矩形 | [Java](src/main/java/com/github/weitianyi1993/coding/leetcode/cn/CountSubmatricesWithAllOnes.java) · [LeetCode](https://leetcode.cn/problems/count-submatrices-with-all-ones/) |
| 2 | CN | 649. Dota2 参议院 | [Java](src/main/java/com/github/weitianyi1993/coding/leetcode/cn/Dota2Senate.java) · [LeetCode](https://leetcode.cn/problems/dota2-senate/) |
| 5 | CN | 1277. 统计全为 1 的正方形子矩阵 | [Java](src/main/java/com/github/weitianyi1993/coding/leetcode/cn/CountSquareSubmatricesWithAllOnes.java) · [LeetCode](https://leetcode.cn/problems/count-square-submatrices-with-all-ones/) |
| 2 | CN | 1130. 叶值的最小代价生成树 | [Java](src/main/java/com/github/weitianyi1993/coding/leetcode/cn/MinimumCostTreeFromLeafValues.java) · [LeetCode](https://leetcode.cn/problems/minimum-cost-tree-from-leaf-values/) |
| 3 | CN | 901. 股票价格跨度 | [Java](src/main/java/com/github/weitianyi1993/coding/leetcode/cn/StockSpanner.java) · [LeetCode](https://leetcode.cn/problems/online-stock-span/) |
| 3 | CN | 1727. 重新排列后的最大子矩阵 | [Java](src/main/java/com/github/weitianyi1993/coding/leetcode/cn/LargestSubmatrixWithRearrangements.java) · [LeetCode](https://leetcode.cn/problems/largest-submatrix-with-rearrangements/) |
| 2 | CN | 2289. 使数组按非递减顺序排列 | [Java](src/main/java/com/github/weitianyi1993/coding/leetcode/cn/StepsToMakeArrayNonDecreasing.java) · [LeetCode](https://leetcode.cn/problems/steps-to-make-array-non-decreasing/) |
| 5 | CN | 435. 无重叠区间 | [Java](src/main/java/com/github/weitianyi1993/coding/leetcode/cn/NonOverlappingIntervals.java) · [LeetCode](https://leetcode.cn/problems/non-overlapping-intervals/) |
| 5 | CN | 1433. 检查一个字符串是否可以打破另一个字符串 | [Java](src/main/java/com/github/weitianyi1993/coding/leetcode/cn/CheckIfAStringCanBreakAnotherString.java) · [LeetCode](https://leetcode.cn/problems/check-if-a-string-can-break-another-string/) |
| 4 | CN | 646. 最长数对链 | [Java](src/main/java/com/github/weitianyi1993/coding/leetcode/cn/MaximumLengthOfPairChain.java) · [LeetCode](https://leetcode.cn/problems/maximum-length-of-pair-chain/) |
| 5 | CN | 870. 优势洗牌 | [Java](src/main/java/com/github/weitianyi1993/coding/leetcode/cn/AdvantageShuffle.java) · [LeetCode](https://leetcode.cn/problems/advantage-shuffle/) |
| 2 | CN | 881. 救生艇 | [Java](src/main/java/com/github/weitianyi1993/coding/leetcode/cn/BoatsToSavePeople.java) · [LeetCode](https://leetcode.cn/problems/boats-to-save-people/) |
| 2 | CN | 2592. 最大化数组的伟大值 | [Java](src/main/java/com/github/weitianyi1993/coding/leetcode/cn/MaximizeGreatnessOfAnArray.java) · [LeetCode](https://leetcode.cn/problems/maximize-greatness-of-an-array/) |
| 4 | CN | 2982. 找出出现至少三次的最长特殊子字符串 II | [Java](src/main/java/com/github/weitianyi1993/coding/leetcode/cn/FindLongestSpecialSubstringThatOccursThriceII.java) · [LeetCode](https://leetcode.cn/problems/find-longest-special-substring-that-occurs-thrice-ii/) |
| 2 | CN | 2187. 完成旅途的最少时间 | [Java](src/main/java/com/github/weitianyi1993/coding/leetcode/cn/MinimumTimeToCompleteTrips.java) · [LeetCode](https://leetcode.cn/problems/minimum-time-to-complete-trips/) |
| 2 | CN | 1011. 在 D 天内送达包裹的能力 | [Java](src/main/java/com/github/weitianyi1993/coding/leetcode/cn/CapacityToShipPackagesWithinDDays.java) · [LeetCode](https://leetcode.cn/problems/capacity-to-ship-packages-within-d-days/) |
| 1 | CN | 2226. 每个小孩最多能分到多少糖果 | [Java](src/main/java/com/github/weitianyi1993/coding/leetcode/cn/MaximumCandiesAllocatedToKChildren.java) · [LeetCode](https://leetcode.cn/problems/maximum-candies-allocated-to-k-children/) |
| 1 | CN | 2300. 咒语和药水的成功对数 | [Java](src/main/java/com/github/weitianyi1993/coding/leetcode/cn/SuccessfulPairsOfSpellsAndPotions.java) · [LeetCode](https://leetcode.cn/problems/successful-pairs-of-spells-and-potions/) |
| 1 | CN | 1170. 比较字符串最小字母出现频次 | [Java](src/main/java/com/github/weitianyi1993/coding/leetcode/cn/CompareStringsByFrequencyOfTheSmallestCharacter.java) · [LeetCode](https://leetcode.cn/problems/compare-strings-by-frequency-of-the-smallest-character/) |
| 2 | CN | 643. 子数组最大平均数 I | [Java](src/main/java/com/github/weitianyi1993/coding/leetcode/cn/MaximumAverageSubarrayI.java) |
| 2 | CN | 2697. 字典序最小回文串 | [Java](src/main/java/com/github/weitianyi1993/coding/leetcode/cn/LexicographicallySmallestPalindrome.java) · [LeetCode](https://leetcode.cn/problems/lexicographically-smallest-palindrome/) |
| 2 | CN | 1052. 爱生气的书店老板 | [Java](src/main/java/com/github/weitianyi1993/coding/leetcode/cn/GrumpyBookstoreOwner.java) |
| 2 | CN | 209. 长度最小的子数组 | [Java](src/main/java/com/github/weitianyi1993/coding/leetcode/cn/MinimumSizeSubarraySum.java) |
| 2 | CN | 27. 移除元素 | [Java](src/main/java/com/github/weitianyi1993/coding/leetcode/cn/RemoveElement.java) |
| 2 | CN | 713. 乘积小于 K 的子数组 | [Java](src/main/java/com/github/weitianyi1993/coding/leetcode/cn/SubarrayProductLessThanK.java) |
| 2 | CN | 3649. 完美对的数目 | [Java](src/main/java/com/github/weitianyi1993/coding/leetcode/cn/NumberOfPerfectPairs.java) · [LeetCode](https://leetcode.cn/problems/number-of-perfect-pairs/) |
| 2 | CN | 3679. 使库存平衡的最少丢弃次数 | [Java](src/main/java/com/github/weitianyi1993/coding/leetcode/cn/MinimumNumberOfArrivalsToDiscard.java) · [LeetCode](https://leetcode.cn/problems/minimum-discards-to-balance-inventory/) |
| 2 | CN | 3795. 不同元素和至少为 K 的最短子数组长度 | [Java](src/main/java/com/github/weitianyi1993/coding/leetcode/cn/ShortestSubarrayWithDistinctSumAtLeastK.java) · [LeetCode](https://leetcode.cn/problems/minimum-length-subarray-with-distinct-sum-at-least-k/) |
