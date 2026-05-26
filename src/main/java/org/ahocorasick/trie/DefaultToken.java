package org.ahocorasick.trie;

public class DefaultToken extends Token {

    private PayloadToken<String> payloadToken;

    public DefaultToken(PayloadToken<String> payloadToken) {
        super(payloadToken.getFragment());
        this.payloadToken = payloadToken;
    }

    public boolean isMatch() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Emit getEmit() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
