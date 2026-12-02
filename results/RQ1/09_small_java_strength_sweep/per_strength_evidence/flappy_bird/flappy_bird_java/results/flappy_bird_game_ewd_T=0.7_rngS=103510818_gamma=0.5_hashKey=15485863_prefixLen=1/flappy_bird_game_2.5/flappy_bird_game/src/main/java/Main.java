import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        // Entry point for the application, starts and returns without reading input or opening a GUI
        Game game = new Game();
        game.tick(); // Example tick to demonstrate the game loop
        game.reset(); // Reset the game to initial state
    }

    public static class Game {
        private final List<Pipe> pipes = new ArrayList<>();
        private int birdY;
        private int vy;
        private int score;
        private boolean gameOver;

        private static final int BIRD_X = 5;
        private static final int GRAVITY = 1;
        private static final int SPEED = 1;
        private static final int PIPE_WIDTH = 2;

        public Game() {
            reset(); // Initialize the game with the default state
        }

        public void reset() {
            birdY = 50;
            vy = 0;
            score = 0;
            gameOver = false;
            pipes.clear();
        }

        public void flap() {
            vy = -5; // Set vertical velocity to -5 immediately for the next tick
        }

        public void tick() {
            if (!gameOver) {
                tickGravityMove(); // Apply gravity
                tickBirdMovement(); // Update bird's position
                movePipes(); // Move pipes to the left
                checkCollision(); // Check for collisions
                if (!gameOver) {
                    updateScore(); // Update score if appropriate
                }
            }
        }

        private void tickGravityMove() {
            vy += GRAVITY; // Gravity increases vertical velocity by 1
        }

        private void tickBirdMovement() {
            birdY += vy; // Update bird's y position based on velocity
        }

        private void movePipes() {
            for (Pipe pipe : pipes) {
                pipe.x -= SPEED; // Move each pipe to the left by SPEED units
            }
        }

        private void checkCollision() {
            for (Pipe pipe : pipes) {
                if (pipe.x <= BIRD_X && pipe.x + PIPE_WIDTH >= BIRD_X) {
                    if (birdY < pipe.gapStart || birdY > pipe.gapEnd) {
                        gameOver = true; // Bird is within pipe's x-range but outside vertical gap
                    }
                }
            }
        }

        private void updateScore() {
            for (Pipe pipe : pipes) {
                if (pipe.x == BIRD_X - 1 && !pipe.scored) {
                    score++; // Increment score if pipe's trailing edge reaches bird's x position
                    pipe.scored = true; // Mark pipe as scored to prevent multiple scores
                }
            }
        }

        public int getBirdX() {
            return BIRD_X; // Fixed bird x-coordinate
        }

        public int getBirdY() {
            return birdY; // Current bird y-position
        }

        public int getVy() {
            return vy; // Current vertical velocity of the bird
        }

        public int getScore() {
            return score; // Current score
        }

        public boolean isGameOver() {
            return gameOver; // True if game over, false otherwise
        }

        public void addPipeAt(int x, int gapStart, int gapEnd) {
            pipes.add(new Pipe(x, gapStart, gapEnd)); // Add a new pipe to the list
        }

        public int getPipeCount() {
            return pipes.size(); // Current number of pipes in the list
        }

        public static class Pipe {
            int x;
            int gapStart;
            int gapEnd;
            boolean scored;

            public Pipe(int x, int gapStart, int gapEnd) {
                this.x = x;
                this.gapStart = gapStart;
                this.gapEnd = gapEnd;
                this.scored = false;
            }
        }
    }
}