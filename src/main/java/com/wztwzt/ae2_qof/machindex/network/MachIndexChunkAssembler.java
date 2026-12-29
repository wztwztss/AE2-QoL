package com.wztwzt.ae2_qof.machindex.network;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/** Bounded, per-player assembly. Neither packet processing nor quest writes occur under its lock. */
final class MachIndexChunkAssembler {

    static final int MAX_CHUNKS = 256;
    static final int CHUNK_SIZE = 16 * 1024;
    static final int MAX_PLAYERS = 16;
    static final long TTL_NANOS = 120_000_000_000L;

    private final Map<UUID, Pending> pending = new HashMap<>();
    private long generation;

    static final class Completed {
        final long generation;
        final byte[] data;
        Completed(long generation, byte[] data) {
            this.generation = generation;
            this.data = data;
        }
    }

    private static final class Pending {
        final String id;
        final byte[][] chunks;
        final long created;
        int received;
        Pending(String id, int total, long created) {
            this.id = id;
            this.chunks = new byte[total][];
            this.created = created;
        }
    }

    synchronized Completed accept(UUID player, String id, int index, int total, byte[] data, long now) {
        pending.values().removeIf(p -> now - p.created >= TTL_NANOS);
        if (player == null || id == null || id.isEmpty() || id.length() > 64 || total < 1 || total > MAX_CHUNKS
            || index < 0 || index >= total || data == null || data.length == 0 || data.length > CHUNK_SIZE) return null;
        Pending p = pending.get(player);
        if (p != null && !p.id.equals(id)) {
            // New transfer can replace an abandoned transfer only from its first chunk.
            if (index != 0) return null;
            pending.remove(player);
            p = null;
        }
        if (p == null) {
            if (pending.size() >= MAX_PLAYERS) return null;
            p = new Pending(id, total, now);
            pending.put(player, p);
        } else if (p.chunks.length != total) {
            pending.remove(player);
            return null;
        }
        byte[] previous = p.chunks[index];
        if (previous != null) {
            if (!Arrays.equals(previous, data)) pending.remove(player);
            return null;
        }
        p.chunks[index] = data.clone();
        if (++p.received != p.chunks.length) return null;
        pending.remove(player);
        int length = 0;
        for (byte[] chunk : p.chunks) length += chunk.length;
        byte[] raw = new byte[length];
        int offset = 0;
        for (byte[] chunk : p.chunks) {
            System.arraycopy(chunk, 0, raw, offset, chunk.length);
            offset += chunk.length;
        }
        return new Completed(generation, raw);
    }

    synchronized void clear() {
        pending.clear();
        generation++;
    }

    synchronized boolean isCurrent(Completed completed) {
        return completed != null && completed.generation == generation;
    }

    synchronized int pendingCount() {
        return pending.size();
    }
}
