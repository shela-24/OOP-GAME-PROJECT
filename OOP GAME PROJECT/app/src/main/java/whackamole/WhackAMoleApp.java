package whackamole;
import javafx.animation.FadeTransition;
import javafx.animation.ParallelTransition;
import javafx.animation.TranslateTransition;
import javafx.util.Duration;
import com.almasb.fxgl.app.GameApplication;
import com.almasb.fxgl.app.GameSettings;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;

import static com.almasb.fxgl.dsl.FXGL.*;

public class WhackAMoleApp extends GameApplication {

    private static final int GRID = 3;
    private static final double GAME_SECONDS = 30;
    private static final double SPAWN_SECONDS = 0.8;

    private final GameBoard board = new GameBoard(GRID * GRID);
    private final Text scoreText = new Text();
    private final Text timeText = new Text();

    private Player player = new Player("Player");
    private double timeLeft;
    private double spawnClock;
    private boolean running = false;

    @Override
    protected void initSettings(GameSettings settings) {
        settings.setWidth(520);
        settings.setHeight(620);
        settings.setTitle("Whack-a-Mole");
        settings.setVersion("1.0");
    }

    @Override
    protected void initGame() {
        getGameScene().setBackgroundColor(Color.rgb(45, 90, 39));

        // Put the 9 holes on screen as FXGL entities
        for (int i = 0; i < board.size(); i++) {
            final int index = i;
            Hole hole = board.getHole(i);
            hole.setOnClick(() -> onHoleClicked(index));

            double x = 30 + (i % GRID) * (Hole.SIZE + 15);
            double y = 110 + (i / GRID) * (Hole.SIZE + 15);
            entityBuilder().at(x, y).view(hole.getView()).buildAndAttach();
        }
    }
        

       @Override
    protected void initUI() {
        scoreText.setFont(Font.font("System", FontWeight.BOLD, 22));
        scoreText.setFill(Color.WHITE);
        timeText.setFont(Font.font("System", FontWeight.BOLD, 22));
        timeText.setFill(Color.WHITE);
        addUINode(scoreText, 30, 60);
        addUINode(timeText, 380, 60);

        startRound();      // <-- replaces the whole Platform.runLater(...) block
    }
    

       @Override
    protected void onUpdate(double tpf) {
        if (!running) return;

        timeLeft -= tpf;
        spawnClock += tpf;

        double interval = Math.max(0.35, SPAWN_SECONDS - (GAME_SECONDS - timeLeft) * 0.015);
        if (spawnClock >= interval) {
            spawnClock = 0;
            board.spawn();
        }
        updateUI();

        if (timeLeft <= 0) endRound();
    }

    private void startRound() {
        player = new Player(player.getName());   // fresh stats, same name
        timeLeft = GAME_SECONDS;
        spawnClock = 0;
        board.clearAll();
        running = true;
        updateUI();
    }

       private void onHoleClicked(int index) {
        if (!running) return;

        Hole hole = board.getHole(index);
        Target t = hole.getTarget();
        if (t == null) {
            player.miss();
            showPopup(index, "MISS", Color.WHITE);
        } else {
            int pts = t.onHit();
            player.whack(t);      // Player doesn't care which Target type it is
            hole.clear();
            showPopup(index, (pts > 0 ? "+" : "") + pts, pts > 0 ? Color.GOLD : Color.RED);
        }
        updateUI();
    }

    private void showPopup(int index, String message, Color color) {
        double x = 30 + (index % GRID) * (Hole.SIZE + 15) + 40;
        double y = 110 + (index / GRID) * (Hole.SIZE + 15) + 50;

        Text popup = new Text(message);
        popup.setFont(Font.font("System", FontWeight.BOLD, 34));
        popup.setFill(color);
        popup.setStroke(Color.BLACK);
        addUINode(popup, x, y);

        TranslateTransition rise = new TranslateTransition(Duration.millis(700), popup);
        rise.setByY(-60);
        FadeTransition fade = new FadeTransition(Duration.millis(700), popup);
        fade.setFromValue(1);
        fade.setToValue(0);
        ParallelTransition anim = new ParallelTransition(rise, fade);
        anim.setOnFinished(e -> removeUINode(popup));
        anim.play();
    }

    private void endRound() {
        running = false;
        board.clearAll();
        timeLeft = 0;
        updateUI();

        String msg = String.format(
            "Final score: %d%nMoles hit: %d%nBombs hit: %d%nMisses: %d%nAccuracy: %.1f%%%n%nPlay again?",
            player.getScore(), player.getHits(), player.getBombsHit(),
            player.getMisses(), player.getAccuracy());

        getDialogService().showConfirmationBox(msg, playAgain -> {
            if (playAgain) startRound();
            else getGameController().exit();
        });
    }

    private void updateUI() {
        scoreText.setText(player.getName() + " - Score: " + player.getScore());
        timeText.setText("Time: " + (int) Math.ceil(Math.max(timeLeft, 0)) + "s");
    }

    public static void main(String[] args) {
        launch(args);
    }
}
