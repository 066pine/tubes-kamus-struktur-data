package com.kamusgimmick.gimmick;

import java.awt.Color;
import java.awt.GradientPaint;
import java.awt.Graphics2D;
import java.util.Random;

/** Helper umum untuk scene animasi. */
public abstract class AbstractScene implements GimmickScene {
    protected int frame;
    protected int w;
    protected int h;
    protected final Random random = new Random();

    @Override
    public final void reset(int width, int height) {
        this.w = Math.max(1, width);
        this.h = Math.max(1, height);
        this.frame = 0;
        onReset();
    }

    @Override
    public final void tick() {
        frame++;
        onTick();
    }

    protected void onReset() { }
    protected void onTick() { }

    protected double rnd(double min, double max) {
        return min + random.nextDouble() * (max - min);
    }

    protected Color alpha(Color color, int a) {
        return new Color(color.getRed(), color.getGreen(), color.getBlue(),
                Math.max(0, Math.min(255, a)));
    }

    protected void background(Graphics2D g, Color top, Color bottom) {
        g.setPaint(new GradientPaint(0, 0, top, 0, h, bottom));
        g.fillRect(0, 0, w, h);
        g.setPaint(null);
    }
}
