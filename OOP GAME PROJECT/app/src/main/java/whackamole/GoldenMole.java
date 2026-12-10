package whackamole;

import javafx.scene.Group;
import javafx.scene.paint.Color;
import javafx.scene.shape.Polygon;

public class GoldenMole extends Target {
    public GoldenMole() {
        super("Golden Mole", 30); 
    }
    @Override 
    public String getSymbol() { 
    return "GOLD"; 
    }
    @Override
    public Color getColor() { 
    return Color.rgb(240, 190, 30); 
    }

    @Override
    public Group createFace() {
        Group face = super.createFace();           // reuse the mole face
        Polygon crown = new Polygon(-22, -40, -22, -62, -11, -50, 0, -66,
                                    11, -50, 22, -62, 22, -40);
        crown.setFill(Color.CRIMSON);
        crown.setStroke(Color.BLACK);
        face.getChildren().add(crown);
        return face;
    }
}
