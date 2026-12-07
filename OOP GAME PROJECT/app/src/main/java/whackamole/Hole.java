package whackamole;

import javafx.animation.ScaleTransition;
import javafx.scene.Group;
import javafx.scene.Node;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Ellipse;
import javafx.scene.shape.Rectangle;
import javafx.util.Duration;

/** One hole on the board: knows what is inside it and how it looks. */
public class Hole {
    public static final double SIZE = 140;

    private final Rectangle box = new Rectangle(SIZE, SIZE);
    private final Ellipse dirt = new Ellipse(58, 30);
    private final Group content = new Group();
    private final StackPane view = new StackPane(box, dirt, content);
    private Target target;               // null = empty

    public Hole() {
        box.setArcWidth(30);
        box.setArcHeight(30);
        box.setFill(Color.rgb(90, 150, 70));
        box.setStroke(Color.BLACK);
        dirt.setFill(Color.rgb(70, 45, 25));
        dirt.setTranslateY(36);
    }

    public void show(Target t) {
        target = t;
        content.getChildren().setAll(t.createFace());
        content.setTranslateY(-6);

        ScaleTransition pop = new ScaleTransition(Duration.millis(120), content);
        pop.setFromX(0.2);
        pop.setFromY(0.2);
        pop.setToX(1);
        pop.setToY(1);
        pop.play();
    }

    public void clear() {
        target = null;
        content.getChildren().clear();
    }

    public Target getTarget()           { return target; }
    public Node getView()               { return view; }
    public void setOnClick(Runnable r)  { view.setOnMouseClicked(e -> r.run()); }
}