package com.chinaex123.elementum_core.util.freezing;

import java.nio.ByteBuffer;

public final class IceMesh {

    public static final int STRIDE = 5;
    public static final int MAX_VERTICES = 32768;
    public static final int MAX_FLOATS = 163840;
    private static final int MAGIC = -1991687355;
    private static final int VERSION = 2;
    private static final float MAX_UV = 32768.0F;
    public static final int MAX_BYTES = 1048576;
    public static final int CHUNK_BYTES = 24576;
    public static final int MAX_CHUNKS = 43;

    public static final IceMesh EMPTY = new IceMesh(new float[0]);

    private final float[] vertices;

    private IceMesh(float[] vertices) {
        this.vertices = vertices;
    }

    public static IceMesh of(float[] positions, float width, float height) {
        if (positions.length == 0 || positions.length % 12 != 0) {
            return EMPTY;
        }
        float[] data = new float[positions.length / 3 * STRIDE];
        for (int i = 0; i < positions.length / 3; i++) {
            System.arraycopy(positions, i * 3, data, i * STRIDE, 3);
            data[i * STRIDE + 3] = i % 4 < 2 ? 0.0F : 1.0F;
            data[i * STRIDE + 4] = i % 4 != 0 && i % 4 != 3 ? 0.0F : 1.0F;
        }
        return textured(data, width, height);
    }

    public static IceMesh textured(float[] data, float width, float height) {
        if (data.length == 0 || data.length % (STRIDE * 4) != 0 || data.length > MAX_FLOATS) {
            return EMPTY;
        }
        float limit = Math.max(4.0F, Math.max(width, height) * 4.0F);
        for (int i = 0; i < data.length; i++) {
            if (!Float.isFinite(data[i]) || Math.abs(data[i]) > (i % STRIDE < 3 ? limit : MAX_UV)) {
                return EMPTY;
            }
        }
        return new IceMesh(data.clone());
    }

    public static IceMesh decode(byte[] data, float width, float height) {
        if (data.length == 0 || data.length % 4 != 0) {
            return EMPTY;
        }
        int[] bits = new int[data.length / 4];
        ByteBuffer.wrap(data).asIntBuffer().get(bits);
        return load(bits, width, height);
    }

    public byte[] encode() {
        int[] bits = save();
        byte[] data = new byte[bits.length * 4];
        ByteBuffer.wrap(data).asIntBuffer().put(bits);
        return data;
    }

    public int[] save() {
        int[] bits = new int[this.vertices.length + 2];
        bits[0] = MAGIC;
        bits[1] = VERSION;
        for (int i = 0; i < this.vertices.length; i++) {
            bits[i + 2] = Float.floatToIntBits(this.vertices[i]);
        }
        return bits;
    }

    public static IceMesh load(int[] bits, float width, float height) {
        boolean versioned = bits.length > 0 && bits[0] == MAGIC;
        if (versioned && (bits.length < 2 || bits[1] != VERSION)) {
            return EMPTY;
        }
        int start = versioned ? 2 : 0;
        if (bits.length - start > MAX_FLOATS) {
            return EMPTY;
        }
        float[] data = new float[bits.length - start];
        for (int i = 0; i < data.length; i++) {
            data[i] = Float.intBitsToFloat(bits[i + start]);
        }
        return versioned ? textured(data, width, height) : of(data, width, height);
    }

    public boolean isEmpty() {
        return this.vertices.length == 0;
    }

    public int vertexCount() {
        return this.vertices.length / STRIDE;
    }

    public int quadCount() {
        return vertexCount() / 4;
    }

    public float coordinate(int vertex, int axis) {
        return this.vertices[vertex * STRIDE + axis];
    }

    public float u(int vertex) {
        return this.vertices[vertex * STRIDE + 3];
    }

    public float v(int vertex) {
        return this.vertices[vertex * STRIDE + 4];
    }

    public static IceMesh box(float width, float height) {
        float r = width / 2.0F;
        float[] positions = {
                -r, 0.0F, -r, -r, height, -r, r, height, -r, r, 0.0F, -r,
                r, 0.0F, r, r, height, r, -r, height, r, -r, 0.0F, r,
                -r, 0.0F, r, -r, height, r, -r, height, -r, -r, 0.0F, -r,
                r, 0.0F, -r, r, height, -r, r, height, r, r, 0.0F, r,
                -r, height, -r, -r, height, r, r, height, r, r, height, -r,
                -r, 0.0F, r, r, 0.0F, r, r, 0.0F, -r, -r, 0.0F, -r
        };
        return of(positions, width, height);
    }

    public static final class Assembly {

        private final byte[][] chunks;
        private int received;
        private int bytes;

        public Assembly(int total) {
            if (total < 1 || total > MAX_CHUNKS) {
                throw new IllegalArgumentException("Invalid chunk count");
            }
            this.chunks = new byte[total][];
        }

        public boolean add(int index, int total, byte[] data) {
            if (total != this.chunks.length || index < 0 || index >= total || this.chunks[index] != null
                    || data.length == 0 || data.length > CHUNK_BYTES
                    || (index < total - 1 && data.length != CHUNK_BYTES)
                    || this.bytes + data.length > MAX_BYTES) {
                return false;
            }
            this.chunks[index] = data.clone();
            this.bytes += data.length;
            this.received++;
            return true;
        }

        public boolean complete() {
            return this.received == this.chunks.length;
        }

        public byte[] finish() {
            if (!complete()) {
                throw new IllegalStateException("Incomplete mesh");
            }
            byte[] result = new byte[this.bytes];
            int offset = 0;
            for (byte[] chunk : this.chunks) {
                System.arraycopy(chunk, 0, result, offset, chunk.length);
                offset += chunk.length;
            }
            return result;
        }
    }
}