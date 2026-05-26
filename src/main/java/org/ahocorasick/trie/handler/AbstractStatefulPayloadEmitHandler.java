package org.ahocorasick.trie.handler;

import java.util.ArrayList;
import java.util.List;
import org.ahocorasick.trie.PayloadEmit;

public abstract class AbstractStatefulPayloadEmitHandler<T> implements StatefulPayloadEmitHandler<T> {

    private final List<PayloadEmit<T>> emits = new ArrayList<>();

    public void addEmit(final PayloadEmit<T> emit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<PayloadEmit<T>> getEmits() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
