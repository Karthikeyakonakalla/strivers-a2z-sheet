Subarrays with K Different Integers – Sliding Window Approach
1. Understanding the Problem
The problem is to find the number of subarrays that contain exactly k distinct integers, where k is given in the problem.

A valid subarray must be contiguous and contain exactly k different elements.

Instead of directly finding all subarrays containing exactly k distinct integers, we use a different approach based on the sliding window technique.
2. My Approach
The idea is to find:
1. The count of all possible subarrays containing at most k distinct integers.
2. The count of all possible subarrays containing at most k - 1 distinct integers.
Then, subtract the second count from the first count.
\[
\text{Exactly}(k)=\text{AtMost}(k)-\text{AtMost}(k-1)
\]

Why does this work?
- AtMost(k) includes all subarrays containing 1, 2, 3, ..., k distinct integers, as well as the empty-count case conceptually.
- AtMost(k - 1) includes all subarrays containing fewer than k distinct integers.
- When we subtract both counts, all subarrays containing fewer than k distinct integers are eliminated.
Therefore, only subarrays containing exactly k distinct integers remain.
3. Sliding Window Implementation – AtMost(k)
We use two pointers, left and right, to maintain a sliding window.

We also use a HashMap to maintain the frequency of each element inside the current window.

Step-by-step process:
1. Initially, left points to the beginning of the array.
2. Move the right pointer forward to expand the window.
3. Whenever we encounter a new element at the right index, insert it into the HashMap or increase its frequency if it already exists.
4. The size of the HashMap represents the number of distinct elements in the current window because the map stores only elements whose frequencies are greater than zero.
5. If the size of the HashMap exceeds the given limit k, we need to shrink the window.
6. To shrink the window:
   - Decrease the frequency of the element at the left index.
   - If its frequency becomes zero, remove that element from the HashMap.
   - Move the left pointer forward.
7. Continue shrinking until the number of distinct elements becomes less than or equal to k.
8. Once the current window satisfies the condition, calculate the number of valid subarrays ending at the current right index.
The number of valid subarrays ending at right is:
\[
right-left+1
\]

Why do we add right - left + 1?

Because every subarray starting from an index between left and right and ending at right contains at most k distinct integers.

For example:
- [right]
- [right-1 ... right]
- [right-2 ... right]
- ...
- [left ... right]
All these subarrays satisfy the condition.

Therefore, we add:
\[
countOfGood += right-left+1
\]

We repeat this process for every right pointer position.

5. Time and Space Complexity
Complexity	Explanation
Time	O(N) average
Space	O(N)

Time Complexity: O(N) average
- The right pointer traverses the array once.
- The left pointer also traverses the array at most once.
- HashMap insertion, lookup, deletion, and size operations take O(1) average time.
We call countAtMost() twice, once for k and once for k - 1.

Therefore, the overall average time complexity is:
\[
O(N)+O(N)=O(N)
\]

Space Complexity: O(N)

In the worst case, the HashMap can store up to N distinct elements.

Therefore, the space complexity is O(N).
