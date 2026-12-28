
class Solution {
    private Boolean[] t;
    int n;

    public boolean wordBreak(String s, List<String> wordDict) {

        n = s.length();
        t = new Boolean[s.length()];

        return solve(s, 0, wordDict);
    }

    private boolean solve(String s, int idx, List<String> wordDict) {

        if (idx == n) {
            return true;
        }

        if (t[idx] != null) {
            return t[idx];
        }

        for (int endI = idx + 1; endI <= n; endI++) {

            String split = s.substring(idx, endI);

            if (wordDict.contains(split) && solve(s, endI, wordDict)) {
                return t[idx] = true;
            }
        }

        return t[idx] = false;
    }
}
