package org.ahocorasick.trie;

import java.util.*;

/**
 * <p>
 * A state has various important tasks it must attend to:
 * </p>
 * <ul>
 * <li>success; when a character points to another state, it must return that state</li>
 * <li>failure; when a character has no matching state, the algorithm must be able to fall back on a
 * state with less depth</li>
 * <li>emits; when this state is passed and keywords have been matched, the matches must be
 * 'emitted' so that they can be used later on.</li>
 * </ul>
 * <p>
 * The root state is special in the sense that it has no failure state; it cannot fail. If it 'fails'
 * it will still parse the next character and start from the root node. This ensures that the algorithm
 * always runs. All other states always have a fail state.
 * </p>
 *
 * @author Robert Bor
 */
public class State {

    /**
     * effective the size of the keyword
     */
    private final int depth;

    /**
     * only used for the root state to refer to itself in case no matches have been found
     */
    private final State rootState;

    /**
     * referred to in the white paper as the 'goto' structure. From a state it is possible to go
     * to other states, depending on the character passed.
     */
    private final Map<Character, State> success = new HashMap<>();

    /**
     * if no matching states are found, the failure state will be returned
     */
    private State failure;

    /**
     * whenever this state is reached, it will emit the matches keywords for future reference
     */
    private Set<String> emits;

    public State() {
        this(0);
    }

    public State(final int depth) {
        this.depth = depth;
        this.rootState = depth == 0 ? this : null;
    }

    private State nextState(final Character character, final boolean ignoreRootState) {
        State nextState = this.success.get(character);
        if (!ignoreRootState && nextState == null && this.rootState != null) {
            nextState = this.rootState;
        }
        return nextState;
    }

    public State nextState(final Character character) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public State nextStateIgnoreRootState(Character character) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public State addState(String keyword) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public State addState(Character character) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getDepth() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addEmit(String keyword) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addEmit(Collection<String> emits) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Collection<String> emit() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public State failure() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setFailure(State failState) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Collection<State> getStates() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Collection<Character> getTransitions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
