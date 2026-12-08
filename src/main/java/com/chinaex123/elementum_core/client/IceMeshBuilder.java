package com.chinaex123.elementum_core.client;

import com.chinaex123.elementum_core.util.freezing.IceMesh;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public final class IceMeshBuilder {

    private static final int MAX_FLOATS = IceMesh.MAX_FLOATS;
    private static final int MAX_SAMPLES = 1 << 20;

    private final float[] data = new float[MAX_FLOATS];
    private final Set<List<String>> faces = new HashSet<>();
    private final List<Vertex> polygon = new ArrayList<>(4);
    private int size;
    private int samples;
    private boolean failed;

    public void reject() {
        this.failed = true;
    }

    public IceMesh finish(float width, float height) {
        return this.failed ? IceMesh.EMPTY : IceMesh.textured(java.util.Arrays.copyOf(this.data, this.size), width, height);
    }

    public void beginQuad() {
        this.polygon.clear();
    }

    public void vertex(float x, float y, float z, float u, float v) {
        if (this.polygon.size() < 4) {
            this.polygon.add(new Vertex(x, y, z, u, v));
        }
    }

    public void endQuad() {
        if (this.polygon.size() == 4) {
            write(this.polygon);
        }
        this.polygon.clear();
    }

    private void write(List<Vertex> quad) {
        if (this.failed) {
            return;
        }
        this.samples++;
        if (this.samples > MAX_SAMPLES) {
            reject();
            return;
        }
        Vertex a = quad.get(0);
        Vertex b = quad.get(1);
        Vertex c = quad.get(2);
        float nx = (b.y - a.y) * (c.z - a.z) - (b.z - a.z) * (c.y - a.y);
        float ny = (b.z - a.z) * (c.x - a.x) - (b.x - a.x) * (c.z - a.z);
        float nz = (b.x - a.x) * (c.y - a.y) - (b.y - a.y) * (c.x - a.x);
        if (nx * nx + ny * ny + nz * nz < 1.0E-16F) {
            return;
        }
        List<String> key = quad.stream()
                .map(p -> Math.round(p.x * 1000000.0F) + ":" + Math.round(p.y * 1000000.0F) + ":" + Math.round(p.z * 1000000.0F))
                .sorted()
                .toList();
        if (!this.faces.add(key)) {
            return;
        }
        if (this.size + 20 > this.data.length) {
            reject();
            return;
        }
        for (Vertex p : quad) {
            this.data[this.size++] = p.x;
            this.data[this.size++] = p.y;
            this.data[this.size++] = p.z;
            this.data[this.size++] = p.u;
            this.data[this.size++] = p.v;
        }
    }

    public record Vertex(float x, float y, float z, float u, float v) {
    }
}
