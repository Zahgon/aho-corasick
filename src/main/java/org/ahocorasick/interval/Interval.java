package org.ahocorasick.interval;

import org.ahocorasick.trie.Emit;
import org.ahocorasick.trie.PayloadEmit;

/**
 * Responsible for tracking the start and end bounds, which are reused by
 * both {@link Emit} and {@link PayloadEmit}.
 */
public class Interval implements Intervalable {

    private final int start;

    private final int end;

    /**
     * Constructs an interval with a start and end position.
     *
     * @param start The interval's starting text position.
     * @param end   The interval's ending text position.
     */
    public Interval(final int start, final int end) {
        this.start = start;
        this.end = end;
    }

    /**
     * Returns the starting offset into the text for this interval.
     *
     * @return A number between 0 (start of text) and the text length.
     */
    @Override
    public int getStart() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the ending offset into the text for this interval.
     *
     * @return A number between getStart() + 1 and the text length.
     */
    @Override
    public int getEnd() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the length of the interval.
     *
     * @return The end position less the start position, plus one.
     */
    @Override
    public int size() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Answers whether the given interval overlaps this interval
     * instance.
     *
     * @param other the other interval to check for overlap
     * @return true The intervals overlap.
     */
    public boolean overlapsWith(final Interval other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean overlapsWith(int point) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int compareTo(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the starting offset and ending offset separated
     * by a full colon (:).
     *
     * @return A non-null String, never empty.
     */
    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
