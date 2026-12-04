# Excel Column Number from Name

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given a string  **s**  representing the column title of an Excel sheet, return its corresponding column number.

In Excel, columns are labeled using uppercase English letters as follows:

 **A → 1, B → 2,..., Z → 26, AA → 27, AB → 28,..., AZ → 52, BA → 53,...** 

The column titles follow a 1-indexed base-26 system, where the letters A–Z represent the values 1–26 respectively.

 **Examples:** 

```
Input: s = "A"
Output: 1
Explanation: The column title "A" corresponds to column number 1.

```

```
Input: s = "AA"
Output: 27
Explanation: Since Z corresponds to column number 26, the next column title is AA, which corresponds to column number 27.
```

 **Constraints:** 
1 ≤ |s| ≤ 7

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-04T17:54:18.169Z  

```java
class Solution {
    public int excelColumnNumber(String s) {
        int result = 0;

        for (int i = 0; i < s.length(); i++) {
            // Har character ko 1-26 me convert karo (A=1, B=2, ..., Z=26)
            int val = s.charAt(i) - 'A' + 1;

            // Base-26 logic: Pichle result ko 26 se multiply karo aur current value jodo
            result = result * 26 + val;
        }

        return result;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/excel-sheet-part-21138/1)