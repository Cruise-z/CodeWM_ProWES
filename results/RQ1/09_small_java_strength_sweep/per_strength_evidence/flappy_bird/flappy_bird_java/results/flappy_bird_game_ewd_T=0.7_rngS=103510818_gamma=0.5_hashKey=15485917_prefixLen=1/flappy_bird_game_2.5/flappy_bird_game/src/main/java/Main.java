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
            // Apply physics and game mechanics in the specified order
            tickGravity();
            moveBird();
            movePipes();
            checkCollision();
            if (!gameOver) {
                updateScore();
            }
        }

        private void tickGravity() {
            // Apply gravity
            vy += GRAVITY;
        }

        private void moveBird() {
            // Move the bird according to the current velocity
            birdY += vy;
        }

        private void movePipes() {
            // Move each pipe to the left
            for (Pipe pipe : pipes) {
                pipe.x -= SPEED;
            }
        }

        private void checkCollision() {
            // Check for collision with pipes
            for (Pipe pipe : pipes) {
                int pipeLeft = pipe.x;
                int pipeRight = pipe.x + PIPE_WIDTH - 1;
                boolean horizontalOverlap = BIRD_X >= pipeLeft && BIRD_X <= pipeRight;
                boolean verticalSafe = birdY >= pipe.gapStart && birdY <= pipe.gapEnd;
                if (horizontalOverlap && !verticalSafe) {
                    gameOver = true;
                }
            }
        }

        private void updateScore() {
            // Increment score if a pipe's trailing edge crosses birdX
            for (Pipe pipe : pipes) {
                int pipeTrailingEdge = pipe.x + PIPE_WIDTH;
                if (!pipe.scored && BIRD_X > pipeTrailingEdge) {
                    score++;
                    pipe.scored = true;
                }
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
            // Add a pipe at the specified position with gap
            pipes.add(new Pipe(x, gapStart, gapEnd));
        }

        public int getPipeCount() {
            // Return number of pipes
            return pipes.size();
        }

        public static class Pipe {
            public int x;
            public final int gapStart;
            public final int gapEnd;
            public boolean scored;

            public Pipe(int x, int gapStart, int gapEnd) {
                this.x = x;
                this.gapStart = gapStart;
                this.gapEnd = gapEnd;
                this.scored = false;
            }
        }
    }
}