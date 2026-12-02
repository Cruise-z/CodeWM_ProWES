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
            reset(); // Initialize the game with the default settings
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
            tickGravityMove(); // Apply gravity
            moveBird(); // Update bird's position
            movePipes(); // Move the pipes to the left
            checkCollision(); // Check for any collisions
            updateScore(); // Update the score if appropriate
        }

        private void tickGravityMove() {
            vy += GRAVITY; // Gravity increases vertical velocity
        }

        private void moveBird() {
            birdY += vy; // Update bird's y position based on velocity
        }

        private void movePipes() {
            for (Pipe pipe : pipes) {
                pipe.move(); // Move each pipe to the left by SPEED
            }
        }

        private void checkCollision() {
            for (Pipe pipe : pipes) {
                if (pipe.collidesWithBird(BIRD_X, birdY)) {
                    gameOver = true; // Set game over if collision is detected
                }
            }
        }

        private void updateScore() {
            for (Pipe pipe : pipes) {
                if (!pipe.isScored() && pipe.hasPassedBird(BIRD_X)) {
                    pipe.setScored(true); // Mark the pipe as scored
                    score++; // Increment the score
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
            return vy; // Current vertical velocity
        }

        public int getScore() {
            return score; // Current score
        }

        public boolean isGameOver() {
            return gameOver; // Whether the game is over due to collision
        }

        public void addPipeAt(int x, int gapStart, int gapEnd) {
            pipes.add(new Pipe(x, gapStart, gapEnd)); // Add a new pipe to the list
        }

        public int getPipeCount() {
            return pipes.size(); // Number of pipes currently in the game
        }

        public static class Pipe {
            private int x;
            private final int gapStart;
            private final int gapEnd;
            private boolean scored;

            public Pipe(int x, int gapStart, int gapEnd) {
                this.x = x;
                this.gapStart = gapStart;
                this.gapEnd = gapEnd;
                this.scored = false;
            }

            public void move() {
                x -= SPEED; // Move the pipe to the left by SPEED
            }

            public boolean collidesWithBird(int birdX, int birdY) {
                // Check horizontal overlap with the bird
                boolean horizontalOverlap = birdX >= x && birdX <= x + PIPE_WIDTH - 1;
                // Check vertical overlap with the bird
                boolean verticalOverlap = birdY < gapStart || birdY > gapEnd;
                return horizontalOverlap && verticalOverlap;
            }

            public boolean hasPassedBird(int birdX) {
                return x + PIPE_WIDTH - 1 < birdX; // Check if the trailing edge has passed the bird
            }

            public boolean isScored() {
                return scored; // Whether the pipe has already been scored
            }

            public void setScored(boolean scored) {
                this.scored = scored; // Mark the pipe as scored
            }
        }
    }
}