# Count With K Different Characters

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

# Count With K Different Characters
Moderate
0/80
Average time to solve is 15m
Contributed by
Yash
207 upvotes
Asked in companies
## Problem statement
Send feedback

You are given a string ***'str'** *of lowercase alphabets and an integer ***'k'*** .

Your task is to return the count all the possible substrings that have exactly 'k' distinct characters.

For example:

```
'str' = abcad and 'k' = 2. 

We can see that the substrings {ab, bc, ca, ad} are the only substrings with 2 distinct characters. 

Therefore, the answer will be 4.    

```
Detailed explanation (Input/output format, Notes, Images)
#### Sample Input 1 :
```
aacfssa    
3

```
#### Sample Output 1 :
```
5    

```
#### Explanation of The Sample Input 1:
```
Given 'str' = “aacfssa”. We can see that the substrings with only 3 distinct characters are {aacf, acf, cfs, cfss, fssa}. 

Therefore, the answer will be 5.

```
#### Sample Input 2 :
```
qffds
4

```
#### Sample Output 2 :
```
1

```
#### Constraints:
```
1 <= |str| <= 10^5
1 <= k <= 26

Time Limit: 1 second

```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-18T15:25:10.222Z  

```java
import java.util.HashMap;

public class Solution {
    public static int countSubStrings(String str, int k) {
        return atMostK(str, k) - atMostK(str, k - 1);
    }

    private static int atMostK(String str, int k) {
        if (k < 0) {
            return 0;
        }
        HashMap<Character, Integer> freq = new HashMap<>();
        int left = 0;
        int count = 0;

        for (int right = 0; right < str.length(); right++) {
            char ch = str.charAt(right);
            freq.put(ch, freq.getOrDefault(ch, 0) + 1);

            while (freq.size() > k) {
                char leftChar = str.charAt(left);
                freq.put(leftChar, freq.get(leftChar) - 1);
                if (freq.get(leftChar) == 0) {
                    freq.remove(leftChar);
                }
                left++;
            }

            count += right - left + 1;
        }

        return count;
    }
}
```

---

[View on Coding Ninjas](https://www.naukri.com/code360/problems/count-with-k-different-characters_1214627?leftPanelTabValue=SUBMISSION)