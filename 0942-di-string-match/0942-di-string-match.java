class Solution {

    public int[] diStringMatch(String S) {
        int n = S.length();
        int a = 0, b = n;
        int[] ans = new int[n + 1];
        for (int i = 0; i < n; ++i) {
            if (S.charAt(i) == 'I') ans[i] = a++;
            else ans[i] = b--;
        }

        ans[n] = a;
        return ans;
    }
}