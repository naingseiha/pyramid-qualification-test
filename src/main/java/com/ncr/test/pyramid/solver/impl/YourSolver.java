package com.ncr.test.pyramid.solver.impl;

import com.ncr.test.pyramid.data.Pyramid;
import com.ncr.test.pyramid.solver.PyramidSolver;

/**
 * TASK 3: Efficient dynamic programming solution for the inverted pyramid problem.
 * <p>
 * This implementation uses a bottom-up approach to compute the maximum sum path
 * from the bottom row to the top row, only allowing movement to adjacent cells above.
 * <p>
 * - It avoids recursion, ensuring good performance for large pyramids.
 * - It uses a 1D array (O(n) space) to hold intermediate results row by row.
 */

public class YourSolver implements PyramidSolver {

    @Override
    public long pyramidMaximumTotal(Pyramid pyramid) {
        if (pyramid == null || pyramid.getRows() == 0) {
            return 0;
        }

        int rows = pyramid.getRows();
        long[] dp = new long[rows];

        // Start with bottom row values (row = 0)
        for (int col = 0; col < rows; col++) {
            dp[col] = pyramid.get(0, col);
        }

        // Build up from row 1 to top (inverted pyramid)
        for (int row = 1; row < rows; row++) {
            for (int col = 0; col < rows - row; col++) {
                dp[col] = pyramid.get(row, col) + Math.max(dp[col], dp[col + 1]);
            }
        }

        return dp[0];
    }
}

