# Problem log

| Date | Problem | Pattern | Alone? | Insight |
| --- | --- | --- | --- | --- |
| 8 Nov | 643 Maximum Average Subarray I | Sliding window, fixed size | Yes | the trick was to add the next element and remove the prev element so we can move forward with k window and that's how we get O(n) |
| 9 Nov | 3 Longest Substring Without Repeating Characters | Sliding window, grow and shrink | hints | In this problem the main concept was to keep moving forward (high) and when you find any duplicate character you have to move forward the low .Low removes each letter it passes from the set, until the duplicate is gone. |
| 15 Nov | 209 Minimum Size Subarray Sum | Sliding window, shortest (shrink while valid) | hints | Keep adding on the right; while sum >= target, record the length and push left forward, stopping at the exact point where dropping left makes the sum less than target. |
| 15 Nov | 1004 Max Consecutive Ones III | Sliding window, longest (at most k zeros) | hints | I already have this length, so to reach the next best one I remove elements from the left with a while loop until the window is back to at most k zeros, then record. |
| 15 Nov | 53 Maximum Subarray | Kadane | hints | At each number, compare carrying the running sum against starting fresh here; a negative running sum only hurts, so drop it. Start sum and best at nums[0] so all-negative arrays work. |
| 16 Nov | 918 Maximum Sum Circular Subarray | Kadane (max and min together) | hints, re-solve | The best subarray either sits in the middle (normal Kadane) or wraps round the ends; if it wraps, it is total minus the smallest middle piece (min-Kadane). Take the bigger; if every number is negative, return the normal max. |
| 17 Dec | 303 Range Sum Query - Immutable | Prefix sums (n+1 array, built once in the constructor) | hints | Build prefix once in the constructor with prefix[0] = 0, so sumRange(left, right) = prefix[right+1] - prefix[left] in O(1), and left = 0 needs no special case. |
| 17 Dec | 724 Find Pivot Index | Prefix sums (left sum vs right sum) | hints | Index j is the pivot when the left sum prefix[j] equals the right sum total - prefix[j+1]; return the first j that works. |
| 17 Dec | 560 Subarray Sum Equals K | Prefix sums + hash map (count of each running sum) | hints, re-solve | At each running sum, add how many earlier sums equal sum - k (getOrDefault 0), then record the sum by adding 1 to its count; start the map with {0:1}. Still fuzzy: re-solve from a blank file. |
| 18 Dec | 560 Subarray Sum Equals K (re-solve, running sum) | Prefix sums + hash map | yes, one hint (line order) | Update the running sum first, then look up sum - k, then record the sum; no prefix array needed. |
| 19 Dec | 217 Contains Duplicate | Hashing, seen set | yes | Keep a HashSet of numbers seen so far; the first number already in the set is a duplicate. O(n) time, O(n) space. |
| 29 Dec | Subset Sum (Smart Interviews) | Recursion, take or skip | hints | Remember only idx and the sum so far; at the end return sum == k; a call is true if take or skip is true. 30 of 150 points: 2^N is too slow for N = 100, so add a memo table later. |
