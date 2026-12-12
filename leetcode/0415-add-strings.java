// LeetCode 415 — Add Strings | Easy
// Digit addition with carry. Time O(max(m,n)), space O(max(m,n)).
class Solution {
    public String addStrings(String num1, String num2) {
        int i = num1.length() - 1, j = num2.length() - 1, carry = 0;
        StringBuilder out = new StringBuilder();
        while (i >= 0 || j >= 0 || carry != 0) {
            int sum = carry;
            if (i >= 0) sum += num1.charAt(i--) - '0';
            if (j >= 0) sum += num2.charAt(j--) - '0';
            out.append(sum % 10);
            carry = sum / 10;
        }
        return out.reverse().toString();
    }
}