import java.util.ArrayList;
import java.util.List;

## src/main/java/Main.java
public class Main {

    // Entry point
    public static void main(String[] args) {}

    // Game state and logic
    public static class Game {
        // Constants
        public static final int BIRD_X = 5;
        public static final int PIPE_WIDTH = 2;
        public static final int SPEED = 1;

        // Game state variables
        private int birdY;
        private int vy;
        private int score;
        private boolean gameOver;
        private List<Pipe> pipes;

        // Constructor
        public Game() {
            pipes = new ArrayList<>();
            reset();
        }

        // Reset game to initial state
        public void reset() {
            birdY = 50;
            vy = 0;
            score = 0;
            gameOver = false;
            pipes.clear();
        }

        // Simulate a flap
        public void flap() {
            if (!gameOver) {
                vy = -5;
            }
        }

        // Process one tick
        public void tick() {
            if (gameOver) {
                return;
            }

            // Apply gravity and update bird movement
            tickGravityMove();

            // Move pipes to the left
            movePipes();

            // Check for collisions
            checkCollision();

            // Update score if applicable
            if (!gameOver) {
                updateScore();
            }
        }

        // Getters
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

        public int getPipeCount() {
            return pipes.size();
        }

        // Add pipe with given parameters
        public void addPipeAt(int x, int gapStart, int gapEnd) {
            pipes.add(new Pipe(x, gapStart, gapEnd));
        }

        // Helper methods
        private void tickGravityMove() {
            vy += 1; // Gravity
            birdY += vy; // Bird movement
        }

        private void movePipes() {
            for (Pipe pipe : pipes) {
                pipe.x -= SPEED; // Pipe movement
            }
        }

        private void checkCollision() {
            for (Pipe pipe : pipes) {
                if (birdX >= pipe.x && birdX < pipe.x + PIPE_WIDTH) {
                    if (birdY < pipe.gapStart || birdY > pipe.gapEnd) {
                        gameOver = true;
                        return;
                    }
                }
            }
        }

        private void updateScore() {
            for (Pipe pipe : pipes) {
                if (birdX == pipe.x + PIPE_WIDTH && !pipe.scored) {
                    score++;
                    pipe.scored = true;
                }
            }
        }
    }

    // Pipe data class
    public static class Pipe {
        public int x;
        public int gapStart;
        public int gapEnd;
        public boolean scored;

        // Constructor
        public Pipe(int x, int gapStart, int gapEnd) {
            this.x = x;
            this.gapStart = gapStart;
            this.gapEnd = gapEnd;
            this.scored = false;
        }
    }
}