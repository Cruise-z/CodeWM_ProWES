import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        // Start the game and immediately return without further actions
        Game game = new Game();
    }

    public static class Game {
        public static final int BIRD_X = 5;
        public static final int PIPE_WIDTH = 2;
        public static final int SPEED = 1;
        public static final int GRAVITY = 1;

        private int birdY = 50;
        private int vy = 0;
        private int score = 0;
        private boolean gameOver = false;
        private final List<Pipe> pipes = new ArrayList<>();

        public Game() {
            // Initialize pipes list to ensure it is non-null
            // Call reset to set initial game state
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
            // Immediately set vy to -5 for the next tick
            vy = -5;
        }

        public void tick() {
            // Apply physics and update game state in the specified order
            tickGravityMove();
            movePipes();
            checkCollision();
            if (!gameOver) {
                updateScore();
            }
        }

        public int getBirdX() {
            // Return fixed bird X position
            return BIRD_X;
        }

        public int getBirdY() {
            // Return current bird Y position
            return birdY;
        }

        public int getVy() {
            // Return current bird vertical velocity
            return vy;
        }

        public int getScore() {
            // Return current score
            return score;
        }

        public boolean isGameOver() {
            // Return true if a collision has occurred
            return gameOver;
        }

        public void addPipeAt(int x, int gapStart, int gapEnd) {
            // Add a pipe with specified x position and gap range
            Pipe pipe = new Pipe(x, gapStart, gapEnd);
            pipes.add(pipe);
        }

        public int getPipeCount() {
            // Return number of pipes currently in the game
            return pipes.size();
        }

        private void tickGravityMove() {
            // Apply gravity
            vy += GRAVITY;
            // Move bird vertically
            birdY += vy;
        }

        private void movePipes() {
            // Move all pipes to the left
            for (Pipe pipe : pipes) {
                pipe.x -= SPEED;
            }
        }

        private void checkCollision() {
            // Check for collision with pipes
            for (Pipe pipe : pipes) {
                boolean horizontalOverlap = BIRD_X >= pipe.x && BIRD_X <= pipe.x + PIPE_WIDTH;
                boolean verticalOutsideGap = birdY < pipe.gapStart || birdY > pipe.gapEnd;
                if (horizontalOverlap && verticalOutsideGap) {
                    gameOver = true;
                    return;
                }
            }
        }

        private void updateScore() {
            // Update score when pipe's trailing edge crosses birdX
            for (Pipe pipe : pipes) {
                if (!pipe.scored && pipe.x + PIPE_WIDTH < BIRD_X) {
                    score++;
                    pipe.scored = true;
                }
            }
        }

        public static class Pipe {
            public int x;
            public final int gapStart;
            public final int gapEnd;
            public boolean scored = false;

            public Pipe(int x, int gapStart, int gapEnd) {
                this.x = x;
                this.gapStart = gapStart;
                this.gapEnd = gapEnd;
            }
        }
    }
}