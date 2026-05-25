package com.antkorwin.xsync;

import java.util.Objects;

/**
 * Created on 14.06.2018.
 * <p>
 * Internal synchronization primitive which use by XSync
 *
 * @author Korovin Anatoliy
 */
public class XMutex<KeyT> {

    private final KeyT key;

    public XMutex(KeyT key) {
        this.key = key;
    }

    /**
     * Static factory method to create a new {@link XMutex} instance
     *
     * @param key object which value will be use as a key
     * @param <KeyT> type of a key
     * @return XMutex instance
     */
    public static <KeyT> XMutex<KeyT> of(KeyT key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public KeyT getKey() {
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
}
