# SPSBTR - Rating 1620

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Special Substring

Chef gave you a string $S$ of size $N$ which contains only lowercase English letters and asked you to find the length of the longest substring of the string which satisfies the following condition:

- Each character $\beta$ should appear at most $f(\beta)$ times.

Here $f(\beta)$ denotes the index of the character $\beta$ in the alphabet series. For example $f('a')$ = $1$, $f('b')$ = $2$ and so on.

 **Note:** A substring of a string is a contiguous subsequence of that string.

## Function Declaration
### Function Name

$longestValidSubstring$ – This function finds the length of the longest substring such that each character appears at most a limited number of times based on its alphabetical position.

### Parameters
- $s$ : A reference to a string containing only lowercase English letters. Represents the input string from which the substring is selected.
### Return Value
-

Returns an integer representing the **maximum length** of a valid substring where:

- Each character `β` appears **at most `f(β)` times** 
- `f(β)` is the **1-based alphabetical index** of the character (e.g., `a → 1`, `b → 2`,..., `z → 26`)
## Constraints
- $1 \leq T \leq 2500$
- $1 \leq N \leq 10^5, \sum N \leq 5\cdot10^5$
- The string contains only lowercase english letters
### Input Format
- First-line will contain $T$ - the number of test cases. Then the test cases follow.
- Each test case contains two lines of input.
- The first line of every test case contains an integer $N$ - the size of the string.
- The second line of every test case contains a string $S$ of size $N$.
### Output Format

For each testcase, output in a single line - the answer to the $i$-th test case.

### Sample 1:
Input
Output
```
2
6
jyjerm
4
abbb
```
```
6
3
```
### Explanation:
-

 **Test Case $1$** : Every character appears less than its index in the English alphabet so we can consider the entire string.

-

 **Test Case $2$** : We can consider 'b' at most 2 times, therefore, the answer is $3$.

## Solution

**Language:** Java  
**Runtime:** 0.13 s  
**Memory:** N/A  
**Submitted:** 2026-12-24T06:04:06.521Z  

```java
static int longestValidSubstring(String s) {
    int[] f = new int[26];
    int l = 0, mx = 0;

    for (int r = 0; r < s.length(); r++) {
        int c = s.charAt(r) - 'a';
        f[c]++;

        while (f[c] > c + 1) {
            f[s.charAt(l) - 'a']--;
            l++;
        }

        mx = Math.max(mx, r - l + 1);
    }

    return mx;
}
```

---

[View on CodeChef](https://www.codechef.com/problems/SPSBTR)