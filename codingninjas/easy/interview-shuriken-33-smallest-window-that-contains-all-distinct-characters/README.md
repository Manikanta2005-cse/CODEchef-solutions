# Smallest window that contains all distinct characters

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

# Smallest window that contains all distinct characters
Moderate
0/80
4 upvotes
Asked in company
## Problem statement
Send feedback

This question was asked by Microsoft, Amazon and DailyHunt.

You are given a string. You have to find the smallest substring which contains all the distinct characters of the given string.

Follow Up: Try solving this question in O(n), using the sliding window technique.

Detailed explanation (Input/output format, Notes, Images)
 **Constraints:** ```
Time limit: 1 second

``` **Output format:** ```
The first and only line of output contains the smallest substring with all the distinct characters of given substring. If there are two or more substrings of same length, then print the one with smallest starting index.  

```
 **Sample Input:** ```
aaab

``` **Sample Output:** ```
ab

``` **Explanation:** ```
ab of length 2 is the smallest window with highest number of distinct characters.

```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-18T15:33:33.716Z  

```java
import java.util.HashMap;
import java.util.HashSet;
import java.util.Scanner;

public class Main {
    public static String smallestWindow(String s) {
        HashSet<Character> distinct = new HashSet<>();
        for (int i = 0; i < s.length(); i++) {
            distinct.add(s.charAt(i));
        }
        int required = distinct.size();

        HashMap<Character, Integer> freq = new HashMap<>();
        int left = 0;
        int formed = 0;
        int minLen = Integer.MAX_VALUE;
        int start = 0;

        for (int right = 0; right < s.length(); right++) {
            char c = s.charAt(right);
            freq.put(c, freq.getOrDefault(c, 0) + 1);
            if (freq.get(c) == 1) {
                formed++;
            }

            while (formed == required) {
                int len = right - left + 1;
                if (len < minLen) {
                    minLen = len;
                    start = left;
                }

                char leftChar = s.charAt(left);
                freq.put(leftChar, freq.get(leftChar) - 1);
                if (freq.get(leftChar) == 0) {
                    formed--;
                }
                left++;
            }
        }

        return s.substring(start, start + minLen);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (sc.hasNextLine()) {
            String s = sc.nextLine().trim();
            System.out.println(smallestWindow(s));
        }
    }
}
```

---

[View on Coding Ninjas](https://www.naukri.com/code360/problems/interview-shuriken-33-smallest-window-that-contains-all-distinct-characters_188409?leftPanelTabValue=SUBMISSION)