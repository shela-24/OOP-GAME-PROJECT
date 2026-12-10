package whackamole;

import javafx.scene.Group;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Line;

/** Hitting a bomb costs points - same interface, different behaviour (Polymorphism). */
public class Bomb extends Target {
    public Bomb() { 
    super("Bomb", -20); 
    }
    @Override
     public String getSymbol() {
         return "BOMB"; 
        }
    @Override 
    public Color getColor() {
         return Color.rgb(200, 50, 50); 
    }

    @Override
    public Group createFace() {
        Circle body = new Circle(0, 8, 42, Color.rgb(35, 35, 35));
        body.setStroke(Color.BLACK);
        Circle shine = new Circle(-14, -4, 8, Color.rgb(90, 90, 90));
        Line fuse = new Line(0, -34, 14, -52);
        fuse.setStroke(Color.SADDLEBROWN);
        fuse.setStrokeWidth(5);
        Circle spark = new Circle(16, -55, 7, Color.ORANGE);
        return new Group(body, shine, fuse, spark);
    }
}