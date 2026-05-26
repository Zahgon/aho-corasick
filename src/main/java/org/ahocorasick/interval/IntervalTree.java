package org.ahocorasick.interval;

import java.util.List;
import java.util.Set;
import java.util.TreeSet;
import static java.util.Collections.sort;

public class IntervalTree {

    private final IntervalNode rootNode;

    public IntervalTree(List<Intervalable> intervals) {
        this.rootNode = new IntervalNode(intervals);
    }

    public List<Intervalable> removeOverlaps(final List<Intervalable> intervals) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<Intervalable> findOverlaps(final Intervalable interval) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
