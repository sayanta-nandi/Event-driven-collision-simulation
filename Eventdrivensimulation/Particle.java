/* *****************************************************************************
 *  Name:
 *  Date:
 *  Description:
 **************************************************************************** */

package Eventdrivensimulation;

import edu.princeton.cs.algs4.StdDraw;
import edu.princeton.cs.algs4.StdOut;

public class Particle {
    private double rx, ry;        // position
    private double vx, vy;        // velocity
    private final double radius;  // radius
    private final double mass;    // mass
    private int count;            // number of collisions

    public Particle(double rx, double ry, double vx, double vy, double radius, double mass) {
        this.rx = rx;
        this.ry = ry;
        this.vx = vx;
        this.vy = vy;
        this.radius = radius;
        this.mass = mass;
    }

    public void move(double dt) {
        rx += vx * dt;
        ry += vy * dt;
    }

    public void draw() {
        StdDraw.filledCircle(rx, ry, radius);
    }

    public double timeToHit(Particle that) {
        if (this == that) return Double.POSITIVE_INFINITY;
        double dx = that.rx - this.rx, dy = that.ry - this.ry; // diff bwt positions
        double dvx = that.vx - this.vx, dvy = that.vy - this.vy; // diff btw velocities
        double dvdr = dx * dvx + dy * dvy;
        if (dvdr > 0) return Double.POSITIVE_INFINITY;
        double dvdv = dvx * dvx + dvy * dvy;
        double drdr = dx * dx + dy * dy;
        double sigma = this.radius + that.radius;
        double d = (dvdr * dvdr) - dvdv * (drdr - sigma * sigma);
        if (d < 0) return Double.POSITIVE_INFINITY;
        return -(dvdr + Math.sqrt(d)) / dvdv;
    }

    public double timeToHitVerticalWall() {
        if(this.vx == 0) return Double.POSITIVE_INFINITY;
        if(this.vx < 0){
            return (radius - this.rx)/this.vx;
        }
        return (1 - radius - this.rx)/this.vx;
    }

    public double timeToHitHorizontalWall() {
        if(this.vy == 0) return Double.POSITIVE_INFINITY;
        if(this.vy < 0){
            return (radius - this.ry)/this.vy;
        }
        return (1 - radius - this.ry)/this.vy;
    }

    public void bounceOff(Particle that) {
        double dx = that.rx - this.rx, dy = that.ry - this.ry; // diff bwt positions
        double dvx = that.vx - this.vx, dvy = that.vy - this.vy; // diff btw velocities
        double dvdr = dx * dvx + dy * dvy;
        double dist = this.radius + that.radius;
        double J = 2 * this.mass * that.mass * dvdr / ((this.mass + that.mass) * dist);
        double Jx = J * dx / dist;
        double Jy = J * dy / dist;
        this.vx += Jx / this.mass;
        this.vy += Jy / this.mass;
        that.vx -= Jx / that.mass;
        that.vy -= Jy / that.mass;
        this.count++;
        that.count++;
    }

    public void bounceOffVerticalWall() {
        // Handle bounce off vertical wall
        vx = -vx;
        count++;
    }

    public void bounceOffHorizontalWall() {
        // Handle bounce off horizontal wall
        vy = -vy;
        count++;
    }

    public int count() {
        return count;
    }
}
