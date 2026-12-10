package whackamole;

/** Encapsulation: fields are private, changed only through controlled methods. */
public class Player {
    private final String name;
    private int score;
    private int hits;
    private int misses;
    private int bombsHit;

    public Player(String name) {
        this.name = (name == null || name.isBlank()) ? "Player" : name.trim();
    }

    /** Polymorphism: works with ANY Hittable (Mole, GoldenMole, Bomb, future types...). */
    public void whack(Hittable target) {
        int points = target.onHit();
        if (points < 0) 
        bombsHit++; 
    else
         hits++;
        score = Math.max(0, score + points);   // score can never go below 0
    }

    public void miss() { 
        misses++;
     }

    // Read-only access - no setScore() on purpose
    public String getName()  { 
    return name; 
    }
    public int getScore()   { 
        return score; 
    }
    public int getHits()   { 
        return hits;
     }
    public int getMisses()   { 
        return misses; 
    }
    public int getBombsHit() { 
        return bombsHit;
     }

    public double getAccuracy() {
        int total = hits + misses + bombsHit;
        return total == 0 ? 0 : (hits * 100.0) / total;
    }
}
