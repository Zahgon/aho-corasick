package org.ahocorasick.trie;

public abstract class Token {

    private String fragment;

    public Token(String fragment) {
        this.fragment = fragment;
    }

    public String getFragment() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public abstract boolean isMatch();

    public abstract Emit getEmit();
}
