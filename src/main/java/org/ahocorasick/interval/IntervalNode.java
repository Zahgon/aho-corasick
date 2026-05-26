package org.ahocorasick.interval;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class IntervalNode {

    private enum Direction {

        LEFT, RIGHT
    }

    private IntervalNode left;

    private IntervalNode right;

    private int point;

    private List<Intervalable> intervals = new ArrayList<>();

    public IntervalNode(final List<Intervalable> intervals) {
        this.point = determineMedian(intervals);
        final List<Intervalable> toLeft = new ArrayList<>();
        final List<Intervalable> toRight = new ArrayList<>();
        for (Intervalable interval : intervals) {
            if (interval.getEnd() < this.point) {
                toLeft.add(interval);
            } else if (interval.getStart() > this.point) {
                toRight.add(interval);
            } else {
                this.intervals.add(interval);
            }
        }
        if (toLeft.size() > 0) {
            this.left = new IntervalNode(toLeft);
        }
        if (toRight.size() > 0) {
            this.right = new IntervalNode(toRight);
        }
    }

    public int determineMedian(final List<Intervalable> intervals) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<Intervalable> findOverlaps(final Intervalable interval) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void addToOverlaps(final Intervalable interval, final List<Intervalable> overlaps, final List<Intervalable> newOverlaps) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected List<Intervalable> checkForOverlapsToTheLeft(final Intervalable interval) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected List<Intervalable> checkForOverlapsToTheRight(final Intervalable interval) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected List<Intervalable> checkForOverlaps(final Intervalable interval, final Direction direction) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected List<Intervalable> findOverlappingRanges(IntervalNode node, Intervalable interval) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
