class Solution {
    public int maxIceCream(int[] costs, int coins) {
        int[] fq = new int[100001];
        for (int c : costs) {
            fq[c]++;
        }
        int res = 0;
        for (int i = 1; i < fq.length; i++) {
            if (coins < i) {
                break;
            }
            if (i * fq[i] <= coins) {
                res += fq[i];
                coins -= fq[i] * i;
            } else {
                res += coins / i;
                break;
            }
        }
        return res;
    }
}