# MINSIM - Rating 1475

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Minimum Similar Substring

Given two strings $s$,$t$, Alice calls a string $t$ similar to string $s$ if all the characters(including duplicates) present in the string $t$ are present in string $s$.

Find the shortest substring of the string $s$ which is similar to $t$ to make Alice happy. If there is no such substring, print “IMPOSSIBLE” without the quotes.

String $a$ is a substring of string $b$ if it is possible to choose several consecutive letters in $b$ in such a way that they form $a$.

### Input Format
- The first line will contain 2 integers $|S|,|T|$
- The second line contains the string $S$.
- The third line contains the string $T$.
### Output Format

Output the length of the shortest similar substring and the substring as well on different lines. If multiple answers are possible then output the earliest substring of the string $s$. If there is no such substring, print “IMPOSSIBLE” without the quotes.

### Constraints
- $1 \leq |S|,|T| \leq 10^5$
### Subtasks
- 30 points : $1 \leq |S|,|T| \leq 10^3$
- 70 points : $1 \leq |S|,|T| \leq 10^5$
### Sample 1:
Input
Output
```
8 2
aabcbcde
ad

```
```
6
abcbcd

```
### Explanation:

Substrings {abcbcde,abcbcd} follow the similar substring condition out of which abcbcd is the shortest.

## Solution

**Language:** Java  
**Runtime:** 0.28 s  
**Memory:** N/A  
**Submitted:** 2026-12-24T15:57:03.990Z  

```java
import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef {
    public static void main(String[] args) throws java.lang.Exception {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        String s = sc.next();
        String t = sc.next();

        if (m > n) {
            System.out.println("IMPOSSIBLE");
            return;
        }

        Map<Character, Integer> need = new HashMap<>();
        for (int i = 0; i < m; i++) {
            char c = t.charAt(i);
            need.put(c, need.getOrDefault(c, 0) + 1);
        }

        Map<Character, Integer> window = new HashMap<>();
        int required = need.size();
        int formed = 0;
        int left = 0;
        int minLen = Integer.MAX_VALUE;
        int start = 0;

        for (int right = 0; right < n; right++) {
            char c = s.charAt(right);
            window.put(c, window.getOrDefault(c, 0) + 1);

            if (need.containsKey(c) && window.get(c).intValue() == need.get(c).intValue()) {
                formed++;
            }

            while (formed == required) {
                if (right - left + 1 < minLen) {
                    minLen = right - left + 1;
                    start = left;
                }

                char leftChar = s.charAt(left);
                window.put(leftChar, window.get(leftChar) - 1);
                if (need.containsKey(leftChar) && window.get(leftChar) < need.get(leftChar)) {
                    formed--;
                }
                left++;
            }
        }

        if (minLen == Integer.MAX_VALUE) {
            System.out.println("IMPOSSIBLE");
        } else {
            System.out.println(minLen);
            System.out.println(s.substring(start, start + minLen));
        }
    }
}
```

---

[View on CodeChef](https://www.codechef.com/problems/MINSIM)