Count Number of Nice Subarrays – Sliding Window Approach
1. Understanding the Problem
The problem is to find the number of nice subarrays that contain exactly k odd numbers, where k is given in the problem.

A nice subarray is a contiguous subarray that contains exactly k odd numbers.

Instead of directly finding all subarrays containing exactly k odd numbers, we use a different approach based on the sliding window technique.
2. My Approach
The idea is to find:
1. The count of all possible subarrays containing at most k odd numbers.
2. The count of all possible subarrays containing at most k - 1 odd numbers.
Then, subtract the second count from the first count.
\[
\text{Exactly}(k) = \text{AtMost}(k) - \text{AtMost}(k-1)
\]

Why does this work?
- AtMost(k) includes all subarrays containing 0, 1, 2, ..., k odd numbers.
- AtMost(k - 1) includes all subarrays containing 0, 1, 2, ..., k - 1 odd numbers.
- When we subtract both counts, all subarrays containing fewer than k odd numbers are eliminated.
Therefore, only subarrays containing exactly k odd numbers remain.
3. Sliding Window Implementation – AtMost(k)
We use two pointers, left and right, to maintain a sliding window.

We also maintain a variable called oddCount to track the number of odd elements inside the current window.

Step-by-step process:
1. Initially, both left and right point to the beginning of the array.
2. Move the right pointer forward to expand the window.
3. Whenever the element at right is odd, increment oddCount.
4. If oddCount exceeds the given limit k, we need to shrink the window.
5. Before moving the left pointer, check whether the element at left is odd.
   - If it is odd, decrement oddCount.
   - Otherwise, keep oddCount unchanged.
6. Move the left pointer forward until oddCount becomes less than or equal to k.
7. Once the current window satisfies the condition, calculate the number of valid subarrays ending at the current right index.
The number of valid subarrays ending at right is:
\[
right - left + 1
\]

Why do we add right - left + 1?

Because every subarray starting from an index between left and right and ending at right satisfies the condition of containing at most k odd numbers.

For example, these are the possible subarrays:
- [right]
- [right-1 ... right]
- [right-2 ... right]
- ...
- [left ... right]
Therefore, we add:
\[
count = count + (right - left + 1)
\]

We repeat this process for every right pointer position.
4. Java Code
class Solution {

    public int numberOfSubarrays(int[] nums, int k) {

        return atMost(nums, k) - atMost(nums, k - 1);
    }

    private int atMost(int[] nums, int k) {

        int left = 0;
        int oddCount = 0;
        int count = 0;

        for (int right = 0; right < nums.length; right++) {

            // Expand the window
            if (nums[right] % 2 != 0) {
                oddCount++;
            }

            // Shrink the window if oddCount exceeds k
            while (oddCount > k) {

                if (nums[left] % 2 != 0) {
                    oddCount--;
                }

                left++;
            }

            // Count all valid subarrays ending at right
            count += right - left + 1;
        }

        return count;
    }
}


5. Time and Space Complexity
Complexity	Explanation
Time	O(N)
Space	O(1)

Time Complexity: O(N)
- The right pointer traverses the array once.
- The left pointer also traverses the array at most once.
- Although we use a while loop inside the for loop, both pointers move only forward.
We call atMost() twice, once for k and once for k - 1.

Therefore, the overall time complexity is O(N).

Space Complexity: O(1)

We use only a few variables (left, right, oddCount, and count). No additional data structures are required.
6. Important Correction to Your Understanding
Your original explanation is logically correct. There are just two points to make precise:
1. We are not counting only subarrays with fewer than k odd numbers. We count subarrays with at most k odd numbers, including those with exactly k.
2. We add right - left + 1 only after shrinking the window enough to ensure that the current window contains at most k odd numbers.
Also, when k = 0, atMost(nums, k - 1) becomes atMost(nums, -1). The implementation handles this correctly because the window keeps shrinking until left moves beyond right, and the contribution becomes zero.

Interview explanation to remember:

The main idea is:
\[
\boxed{\text{Exactly}(k) = \text{AtMost}(k) - \text{AtMost}(k-1)}
\]

We use two pointers to maintain a window with at most k odd numbers. For every right position, right - left + 1 gives the number of valid subarrays ending at that position.

This preserves your original sliding-window thought process while making the explanation more precise and interview-ready
