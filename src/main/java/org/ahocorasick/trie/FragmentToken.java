package org.ahocorasick.trie;

public class FragmentToken extends Token {

    public FragmentToken(String fragment) {
        super(fragment);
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
