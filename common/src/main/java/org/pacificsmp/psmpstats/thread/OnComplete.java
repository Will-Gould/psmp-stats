package org.pacificsmp.psmpstats.thread;

@FunctionalInterface
public interface OnComplete<T> {

    void onComplete(T type);
}
