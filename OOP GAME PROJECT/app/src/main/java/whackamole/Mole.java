package whackamole;

import javafx.scene.paint.Color;

public class Mole extends Target {
    public Mole() {
         super("Mole", 10);
     }
    @Override 
    public String getSymbol() {
    return "MOLE";
   }
    @Override
     public Color getColor()  {
        return Color.rgb(160, 110, 60); 
    }
}
