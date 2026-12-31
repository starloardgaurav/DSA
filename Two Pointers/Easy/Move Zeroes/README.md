# 283. Move Zeroes

**LeetCode:** [283. Move Zeroes](https://leetcode.com/problems/move-zeroes/)  
**Difficulty:** Easy  
**Topics:** Array, Two Pointers  
**Language:** Java  
**Solved On:** January 1, 2027  
**Runtime:** 2 ms  
**Memory:** 47.4 MB  
**Status:** Solved ✅

---

## Problem Statement

Given an integer array `nums`, move all `0`s to the end of the array while maintaining the relative order of the non-zero elements.

The operation must be performed **in-place**, without creating another array.

### Example 1

```text
Input: nums = [0,1,0,3,12]
Output: [1,3,12,0,0]
```

Explanation:

All non-zero elements are moved to the beginning while maintaining their original relative order. All zeros are moved to the end.

### Example 2

```text
Input: nums = [0]
Output: [0]
```

---

## Approach: Two Pointers + In-place Swapping

### Intuition

We use two pointers to move non-zero elements toward the beginning of the array.

- `i`: Traverses the entire array.
- `zero`: Tracks the position where the next non-zero element should be placed.

Whenever a non-zero element is found, swap it with the element at index `zero` and increment `zero`.

This automatically moves zeros toward the end without changing the relative order of non-zero elements.

### Algorithm

1. Initialize `zero = 0`.
2. Traverse the array using `i` from `0` to `n - 1`.
3. If `nums[i] != 0`:
   - Swap `nums[i]` with `nums[zero]`.
   - Increment `zero`.
4. Continue until the entire array is traversed.
5. The array now contains all non-zero elements first and zeros at the end.

---

## Java Solution

```java
class Solution {
    public void moveZeroes(int[] nums) {
        int zero = 0;

        for (int i = 0; i < nums.length; i++) {
            if (nums[i] != 0) {
                int temp = nums[zero];
                nums[zero] = nums[i];
                nums[i] = temp;
                zero++;
            }
        }
    }
}
```

---

## Dry Run

**Input:** `nums = [0, 1, 0, 3, 12]`

Initially:

`zero = 0`

| Step | i | nums[i] | Action | Array |
|---|---:|---:|---|---|
| 1 | 0 | 0 | Skip | `[0,1,0,3,12]` |
| 2 | 1 | 1 | Swap indices 0 and 1 | `[1,0,0,3,12]` |
| 3 | 2 | 0 | Skip | `[1,0,0,3,12]` |
| 4 | 3 | 3 | Swap indices 1 and 3 | `[1,3,0,0,12]` |
| 5 | 4 | 12 | Swap indices 2 and 4 | `[1,3,12,0,0]` |

**Final Output:**

`[1, 3, 12, 0, 0]`

---

## Complexity Analysis

Let `n` be the length of the array.

- **Time Complexity:** `O(n)` — the array is traversed exactly once.
- **Auxiliary Space Complexity:** `O(1)` — only a few variables are used, and the operation is performed in-place.

---

## Key Learnings

- Two pointers can efficiently rearrange array elements.
- In-place swapping avoids creating an additional array.
- Maintaining the relative order of non-zero elements is important.
- The `zero` pointer tracks the next available position for a non-zero element.
- A single traversal is sufficient to solve the problem.

## Interview Explanation

"I use two pointers. One pointer traverses the complete array, while the other tracks the position where the next non-zero element should be placed. Whenever I encounter a non-zero element, I swap it with the element at the placement pointer and increment that pointer. This moves all non-zero elements to the beginning while preserving their relative order. The remaining positions automatically contain zeros."

---

## Pattern

**Two Pointers + In-place Array Manipulation**

## Folder Structure

```text
Two Pointer/
└── Move-Zeroes-283/
    ├── README.md
    └── Solution.java
```

## Tags

`Java` `LeetCode` `Array` `Two Pointers` `In-place` `Easy`
