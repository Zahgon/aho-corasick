package org.ahocorasick.trie.handler;

import java.util.ArrayList;
import java.util.List;
import org.ahocorasick.trie.Emit;

public abstract class AbstractStatefulEmitHandler implements StatefulEmitHandler {

    private final List<Emit> emits = new ArrayList<>();

    public void addEmit(final Emit emit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<Emit> getEmits() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
