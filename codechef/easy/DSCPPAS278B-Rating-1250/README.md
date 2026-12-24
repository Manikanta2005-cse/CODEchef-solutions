# DSCPPAS278B - Rating 1250

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

### K Sum

Given an array arr of positive integers and an integer $k$, write a program that returns the maximum possible sum of $k$ elements taken from either the start of the array, the end of the array, or a combination of both.

### Input Format
- The first line contains two positive integers $n$ and $k$ representing the size of $arr$ and number of elements whose sum is to be taken.
- Next line contains $n$ elements of the array.
### Output Format

Print the maximum sum that can be achieved by taking $k$ elements.

### Constraints
- $1 \leq n \leq 10^5$
- $1 \leq k \leq n$
- $1 \leq arr[i] \leq 10^6$
### Sample 1:
Input
Output
```
5 3
4 2 1 5 1
```
```
10
```
### Explanation:

Take one element from the start of the array and take 2 elements from the end of the array. the sum will be 4+1+5=10.

### Sample 2:
Input
Output
```
3 3
1 2 3
```
```
6
```
### Explanation:

Take all three elements from the array, the sum will be 1+2+3=6.

## Solution

**Language:** Java  
**Runtime:** 0.40 s  
**Memory:** N/A  
**Submitted:** 2026-12-24T05:44:23.879Z  

```java
import java.util.Scanner;

public class Main {
    public static long maxsum(long[] a, int k) {
        int n = a.length;
        long total = 0;
        for (long x : a) {
            total += x;
        }
        if (k == n) {
            return total;
        }

        int w = n - k;
        long sum = 0;
        for (int i = 0; i < w; i++) {
            sum += a[i];
        }

        long minsum = sum;
        for (int i = w; i < n; i++) {
            sum += a[i] - a[i - w];
            if (sum < minsum) {
                minsum = sum;
            }
        }

        return total - minsum;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int k = sc.nextInt();
        long[] a = new long[n];
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextLong();
        }
        System.out.println(maxsum(a, k));
    }
}
```

---

[View on CodeChef](https://www.codechef.com/problems/DSCPPAS278B)