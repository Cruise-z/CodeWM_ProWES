import java.util.ArrayList;
import java.util.List;

## src/main/java/Main.java
public class Main {

    ## Entry point method
    A01 | Main | public static void main(String[] args) | Starts and returns without reading input or opening a GUI.
    public static void main(String[] args) {}

    ## Nested class representing the Game
    A02 | Main.Game | public Game() | Constructs a Game with a non-null, empty pipe collection and the documented initial fixture.
    A03 | Main.Game | public void reset() | Resets to initial fixture: birdX=5, birdY=50, vy=0, score=0, gameOver=false; clears the pipes list.
    A04 | Main.Game | public void flap() | Immediately sets vy=-5 for the next tick processing.
    A05 | Main.Game | public void tick() | Applies deterministic order: gravity (+1 to vy), bird movement (birdY += vy), pipe movement (each pipe x -= 1), collision (inclusive edges and gap bounds; if overlap and birdY outside gap then gameOver=true), then scoring (if not gameOver, increment score exactly when a pipe’s trailing edge equals birdX after movement; mark pipe scored).
    A06 | Main.Game | public int getBirdX() | Returns the fixed bird x coordinate (5).
    A07 | Main.Game | public int getBirdY() | Returns the current bird y position.
    A08 | Main.Game | public int getVy() | Returns the current bird vertical velocity.
    A09 | Main.Game | public int getScore() | Returns the current score.
    A10 | Main.Game | public boolean isGameOver() | Returns true if a collision has occurred based on inclusive bounds; false otherwise.
    A11 | Main.Game | public void addPipeAt(int x, int gapStart, int gapEnd) | Adds a pipe with left-edge x and inclusive safe vertical gap [gapStart, gapEnd]; pipe width fixed at 2; scored flag initialized to false.
    A12 | Main.Game | public int getPipeCount() | Returns the current number of pipes in the collection.

    public static class Game {

        private final int BIRD_X = 5;
        private final int GRAVITY_ACCELERATION = 1;
        private final int PIPE_WIDTH = 2;
        private final int SPEED = 1;
        
        private List<Pipe> pipes;
        private int birdY = 50;
        private int vy = 0;
        private int score;
        private boolean gameOver;

        public Game() {
            this.pipes = new ArrayList<>();
            reset();
        }

        public void reset() {
            birdY = 50;
            vy = 0;
            score = 0;
            gameOver = false;
            pipes.clear();
        }

        public void flap() {
            vy = -5;
        }

        public void tick() {
            if (!gameOver) {
                tickGravityMove();
                movePipes();
                checkCollision();
                if (!gameOver) {
                    updateScore();
                }
            }
        }

        private void tickGravityMove() {
            vy += GRAVITY_ACCELERATION;
            birdY += vy;
        }

        private void movePipes() {
            for (Pipe pipe : pipes) {
                pipe.x -= SPEED;
            }
            // Remove pipes that are off screen
            if (!pipes.isEmpty() && pipes.get(0).x < -PIPE_WIDTH) {
                pipes.remove(0);
            }
        }

        private void checkCollision() {
            for (Pipe pipe : pipes) {
                if (birdY <= pipe.gapStart || birdY >= pipe.gapEnd) {  // Check if the bird goes above/below the gap
                    if (birdX() >= pipe.x && birdX() <= pipe.x + PIPE_WIDTH - 1) {  // Check horizontal overlap
                        gameOver = true;
                        return;
                    }
                }
            }
        }

        private void updateScore() {
            for (Pipe pipe : pipes) {
                if (!pipe.scored && pipe.x < birdX()) {
                    score++;
                    pipe.scored = true;
                }
            }
        }

        public int getBirdX() {
            return BIRD_X;
        }

        public int getBirdY() {
            return birdY;
        }

        public int getVy() {
            return vy;
        }

        public int getScore() {
            return score;
        }

        public boolean isGameOver() {
            return gameOver;
        }

        public void addPipeAt(int x, int gapStart, int gapEnd) {
            pipes.add(new Pipe(x, gapStart, gapEnd));
        }

        public int getPipeCount() {
            return pipes.size();
        }
    }

    ## Nested class representing the Pipe structure
    A11 | Main.Game | public void addPipeAt(int x, int gapStart, int gapEnd) | Adds a pipe with left-edge x and inclusive safe vertical gap [gapStart, gapEnd]; pipe width fixed at 2; scored flag initialized to false.

    public static class Pipe {
        public int x;         // The x coordinate of the left edge of the pipe.
        public int gapStart;  // The y-coordinate of the bottom part of the gap.
        public int gapEnd;    // The y-coordinate of the top part of the gap.
        public boolean scored;

        public Pipe(int x, int gapStart, int gapEnd) {
            this.x = x;
            this.gapStart = gapStart;
            this.gapEnd = gapEnd;
            this.scored = false;
        }
    }
}