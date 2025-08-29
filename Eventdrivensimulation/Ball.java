package Eventdrivensimulation;

import edu.princeton.cs.algs4.StdDraw;
import edu.princeton.cs.algs4.StdRandom;

/**
 * Ball
 */
public class Ball {

    private double rx, ry;
    private double vx, vy;
    private final double radius;

    public Ball(Double radius) {
        this.radius = radius;
        rx = StdRandom.uniformDouble(radius, 1.0 - radius);
        ry = StdRandom.uniformDouble(radius, 1.0 - radius);
        vx = StdRandom.uniformDouble(-0.01, 0.01);
        vy = StdRandom.uniformDouble(-0.01, 0.01);
    }

    public void move(double dt) {
        // collision with walls
        if ((rx + vx * dt < radius) || (rx + vx * dt > 1.0 - radius))
            vx = -vx;
        if ((ry + vy * dt < radius) || (ry + vy * dt > 1.0 - radius))
            vy = -vy;
        rx += vx * dt;
        ry += vy * dt;
    }

    public void draw() {
        StdDraw.filledCircle(rx, ry, radius);
    }
}