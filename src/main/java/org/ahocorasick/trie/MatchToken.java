package org.ahocorasick.trie;

public class MatchToken extends Token {

    private final Emit emit;

    public MatchToken(final String fragment, final Emit emit) {
        super(fragment);
        this.emit = emit;
    }

    @Override
    public boolean isMatch() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Emit getEmit() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
