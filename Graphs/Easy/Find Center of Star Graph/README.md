# Find Center of Star Graph - LeetCode 1791

| Field | Value |
|---|---|
| **Platform** | LeetCode |
| **Difficulty** | Easy |
| **Topic** | Graph |
| **Language** | Java |
| **Solved On** | January 1, 2027 |
| **Runtime** | 4 ms |
| **Memory** | 110.7 MB |
| **Problem Link** | [Find Center of Star Graph](https://leetcode.com/problems/find-center-of-star-graph/) |

## Problem Description

You are given an undirected star graph with `n` nodes labeled from `1` to `n`.

A star graph contains one center node connected to every other node using exactly `n - 1` edges.

Given a 2D array `edges`, return the center node of the star graph.

## Example 1

**Input:**
```text
edges = [[1,2],[2,3],[4,2]]
```

**Output:**
```text
2
```

**Explanation:**

Node `2` is common to every edge, so it is the center.

## Example 2

**Input:**
```text
edges = [[1,2],[5,1],[1,3],[1,4]]
```

**Output:**
```text
1
```

## Approach: Compare the First Two Edges

### Intuition

In a star graph, the center node is connected to every other node. Therefore, it must appear in every edge.

We only need to compare the first two edges because they must share the center node.

- If `edges[0][0]` matches either endpoint of the second edge, it is the center.
- Otherwise, `edges[0][1]` is the center.

### Algorithm

1. Take the first two edges.
2. Compare the first node of the first edge with both nodes of the second edge.
3. If a match is found, return that node.
4. Otherwise, return the second node of the first edge.

## Java Solution

```java
class Solution {
    public int findCenter(int[][] edges) {
        int u = edges[0][0];
        int v = edges[0][1];

        if (u == edges[1][0] || u == edges[1][1]) {
            return u;
        }

        return v;
    }
}
```

## Dry Run

**Input:**
```text
edges = [[1,2],[2,3],[4,2]]
```

Consider the first two edges:

```text
First Edge  = [1, 2]
Second Edge = [2, 3]
```

Comparison:

```text
edges[0][0] == edges[1][0]
1 == 2  -> false

edges[0][0] == edges[1][1]
1 == 3  -> false
```

Both conditions are false, so return:

```text
edges[0][1] = 2
```

**Output:** `2`

## Complexity Analysis

| Complexity | Value | Explanation |
|---|---|---|
| **Time Complexity** | O(1) | Only the first two edges are checked. |
| **Space Complexity** | O(1) | No additional data structure is used. |

## Key Learnings

- A star graph has exactly one center node.
- The center node appears in every edge.
- Only the first two edges are sufficient to identify the center.
- Reading graph properties carefully can eliminate unnecessary traversal.
- Not every graph problem requires DFS or BFS.

## Pattern

**Graph - Property-Based Observation**

This problem demonstrates how understanding a graph's structure can lead to a constant-time solution without traversing the graph.

## Folder Structure

```text
Graphs/
└── Find-Center-of-Star-Graph-1791/
    └── README.md
```

## Tags

`Java` `LeetCode` `Easy` `Graph` `Star Graph` `Observation` `O(1)` `Constant Time`
