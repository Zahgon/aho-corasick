package org.ahocorasick.trie;

/**
 * Contains the matched keyword and some payload data.
 *
 * @author Daniel Beck
 * @param <T> The type of the wrapped payload data.
 */
public class Payload<T> implements Comparable<Payload<T>> {

    private final String keyword;

    private final T data;

    public Payload(final String keyword, final T data) {
        super();
        this.keyword = keyword;
        this.data = data;
    }

    public String getKeyword() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public T getData() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int compareTo(Payload<T> other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
