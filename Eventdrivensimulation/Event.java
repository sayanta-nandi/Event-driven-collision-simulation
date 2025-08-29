/* *****************************************************************************
 *  Name:
 *  Date:
 *  Description:
 **************************************************************************** */

package Eventdrivensimulation;

public class Event implements Comparable<Event> {
    public final double time;         // Time of the event
    public final Particle a, b;       // Particles involved in the event (null if a wall collision)
    public final int countA, countB;  // Collision counts for particles at the time of event

    public Event(double t, Particle a, Particle b) {
        this.time = t;
        this.a = a;
        this.b = b;
        if (a != null) countA = a.count();
        else countA = -1;
        if (b != null) countB = b.count();
        else countB = -1;
    }

    public int compareTo(Event that) {
        return Double.compare(this.time, that.time);
    }

    public boolean isValid() {
        if (a != null && a.count() != countA) return false;
        if (b != null && b.count() != countB) return false;
        return true;
    }

    public double time() {
        return this.time;
    }
}

