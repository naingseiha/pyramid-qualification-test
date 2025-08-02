package com.ncr.test.pyramid.solver.impl;

import com.ncr.test.pyramid.data.Pyramid;
import com.ncr.test.pyramid.solver.PyramidSolver;

/**
 * TASK: Fixed multiple issues in the naive solver.
 * <p>
 * - The original version traversed the pyramid top-down, assuming a normal pyramid.
 *   However, this problem is based on an inverted pyramid, so we must start from the bottom
 *   and move upwards, always choosing between two adjacent elements above.
 * <p>
 * - The original base case returned 0 when row == 0, which skipped the top value and produced
 *   incorrect results. This was changed to return the value at the topmost row when reached.
 * <p>
 * - An additional defensive check was added to prevent out-of-bounds errors when accessing columns.
 */

public class NaivePyramidSolver implements PyramidSolver {
    @Override
    public long pyramidMaximumTotal(Pyramid pyramid) {
        return getMaxPath(pyramid.getRows() - 1, 0, pyramid);
    }

    private long getMaxPath(int row, int col, Pyramid pyramid) {
        if (row < 0 || col >= pyramid.getRows()) {
            return 0;
        }

        int myValue = pyramid.get(row, col);

        if (row == 0) {
            return myValue;
        }

        long leftPath = getMaxPath(row - 1, col, pyramid);
        long rightPath = getMaxPath(row - 1, col + 1, pyramid);

        return myValue + Math.max(leftPath, rightPath);
    }
}