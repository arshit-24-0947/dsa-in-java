
import java.util.Arrays;

class Solution {

    private static final int MOD = 1_000_000_007;
    private long[][] memo;

    public int numMusicPlaylists(int n, int goal, int k) {

        memo = new long[goal + 1][n + 1];

        for (long[] row : memo) {
            Arrays.fill(row, -1);
        }

        return (int) solve(0, 0, n, goal, k);
    }

    private long solve(int pos, int used, int n, int goal, int k) {

        if (pos == goal) {
            return used == n ? 1 : 0;
        }

        if (used > n || pos > goal) {
            return 0;
        }

        if (n - used > goal - pos) {
            return 0;
        }

        if (memo[pos][used] != -1) {
            return memo[pos][used];
        }

        long ways = 0;

        // Choose a new song
        if (used < n) {
            ways = (ways + (long)(n - used) *
                    solve(pos + 1, used + 1, n, goal, k)) % MOD;
        }

        // Replay an eligible song
        int replayChoices = Math.max(0, used - k);

        ways = (ways + (long) replayChoices *
                solve(pos + 1, used, n, goal, k)) % MOD;

        return memo[pos][used] = ways;
    }
}
