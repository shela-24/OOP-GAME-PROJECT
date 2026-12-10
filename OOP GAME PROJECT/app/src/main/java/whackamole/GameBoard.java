package whackamole;

import java.util.Random;

/** Owns the holes and decides what appears in them. */
public class GameBoard {
    private final Hole[] holes;
    private final Random random = new Random();

    public GameBoard(int size) {
        holes = new Hole[size];
        for (int i = 0; i < size; i++) holes[i] = new Hole();
    }

    public void spawn() {
        clearAll();
        holes[random.nextInt(holes.length)].show(randomTarget());
    }

    private Target randomTarget() {
        int roll = random.nextInt(100);
        if (roll < 65) return new Mole();
        if (roll < 80) return new GoldenMole();
        return new Bomb();
    }

    public void clearAll() { for (Hole h : holes) h.clear(); }
    public Hole getHole(int index) { return holes[index]; }
    public int size() { return holes.length; }
}
