/* *****************************************************************************
 *  Name:
 *  Date:
 *  Description:
 **************************************************************************** */

package Eventdrivensimulation;

import edu.princeton.cs.algs4.MinPQ;
import edu.princeton.cs.algs4.StdDraw;

public class CollisionSystem {
    private MinPQ<Event> pq;      // the priority queue
    private double t = 0.0;       // simulation clock time
    private Particle[] particles; // array of particles

    public CollisionSystem(Particle[] particles) {
        this.particles = particles;
    }

    private void predict(Particle a, double limit) {
        if (a == null) return;
        for (int i = 0; i < particles.length; i++) {
            double dt = a.timeToHit(particles[i]);
            if (t + dt <= limit)
                pq.insert(new Event(t + dt, a, particles[i]));
        }

        double dtX = a.timeToHitVerticalWall();
        double dtY = a.timeToHitHorizontalWall();
        if (t + dtX <= limit) pq.insert(new Event(t + dtX, a, null));
        if (t + dtY <= limit) pq.insert(new Event(t + dtY, null, a));
    }

    private void redraw(double limit) {
        StdDraw.clear();
        for (int i = 0; i < particles.length; i++) {
            particles[i].draw();
        }
        StdDraw.show(50);
        StdDraw.pause(10);
        if (t < limit)
            pq.insert(new Event(t + 2.0, null, null));  // Redraw event
    }

    public void simulate(double limit) {
        pq = new MinPQ<Event>();
        for (int i = 0; i < particles.length; i++)
            predict(particles[i], limit);
        pq.insert(new Event(0, null, null));  // Initial redraw event

        while (!pq.isEmpty()) {
            Event e = pq.delMin();
            if (!e.isValid()) continue;
            Particle a = e.a;
            Particle b = e.b;

            // Update particle positions
            for (int i = 0; i < particles.length; i++)
                particles[i].move(e.time - t);
            t = e.time;

            if (a != null && b != null) a.bounceOff(b);  // particle-particle collision
            else if (a != null) a.bounceOffVerticalWall(); // particle-vertical wall collision
            else if (b != null) b.bounceOffHorizontalWall(); // particle-horizontal wall collision
            else redraw(limit);  // redraw event

            // Predict new events
            predict(a, limit);
            predict(b, limit);
        }
    }

    public static void main(String[] args) {
        int N = 200; // number of particles
        Particle[] particles = new Particle[N+1];
        for (int i = 0; i < N; i++) {
            double rx = Math.random();
            double ry = Math.random();
            double vx = 0.01 * (Math.random() - 0.5);
            double vy = 0.01 * (Math.random() - 0.5);
            double radius = 0.01;
            double mass = 0.5;
            particles[i] = new Particle(rx, ry, vx, vy, radius, mass);
        }
        particles[N] = new Particle(0.5,0.5,0,0,0.1,50);

        CollisionSystem system = new CollisionSystem(particles);
        system.simulate(10000); // simulate for 10,000 units of time
    }
}

