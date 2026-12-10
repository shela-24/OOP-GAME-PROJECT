package whackamole;

import javafx.scene.Group;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;

/** Base class for everything that pops out of a hole (Inheritance). */
public abstract class Target implements Hittable {
    private final String name;
    private final int points;

    protected Target(String name, int points) {
        this.name = name;
        this.points = points;
    }

    @Override
     public String getName() {
         return name;
         }
    @Override 
    public int onHit() {
         return points; 
        }
    
    public abstract String getSymbol();
    public abstract Color getColor();

    /** Each target draws itself (Polymorphism). Default look = a mole face. */
    public Group createFace() {
        Circle body = new Circle(0, 0, 48, getColor());
        body.setStroke(Color.BLACK);
        Circle eyeL = new Circle(-16, -10, 8, Color.WHITE);
        Circle eyeR = new Circle(16, -10, 8, Color.WHITE);
        Circle pupilL = new Circle(-16, -10, 3.5, Color.BLACK);
        Circle pupilR = new Circle(16, -10, 3.5, Color.BLACK);
        Circle nose = new Circle(0, 10, 9, Color.PINK);
        return new Group(body, eyeL, eyeR, pupilL, pupilR, nose);
    }
}
