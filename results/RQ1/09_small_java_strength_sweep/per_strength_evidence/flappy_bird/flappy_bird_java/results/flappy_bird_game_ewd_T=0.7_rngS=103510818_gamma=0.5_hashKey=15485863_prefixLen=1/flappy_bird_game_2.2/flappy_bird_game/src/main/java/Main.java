import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        // Entry point for the application, starts and returns without reading input or opening a GUI
        Game game = new Game();
        game.tick(); // Example tick to demonstrate the game loop
    }

    public static class Game {
        private int birdX = 5;
        private int birdY = 50;
        private int vy = 0;
        private int score = 0;
        private boolean gameOver = false;
        private final List<Pipe> pipes = new ArrayList<>();
        private static final int PIPE_WIDTH = 2;
        private static final int SPEED = 1;

        public Game() {
            reset(); // Initialize the game with the default settings
        }

        public void reset() {
            birdX = 5;
            birdY = 50;
            vy = 0;
            score = 0;
            gameOver = false;
            pipes.clear();
        }

        public void flap() {
            vy = -5; // Set the vertical velocity to -5 immediately
        }

        public void tick() {
            if (!gameOver) {
                tickGravityMove(); // Apply gravity
                birdY += vy; // Update bird's vertical position
                movePipes(); // Move all pipes to the left
                checkCollision(); // Check for collisions
                if (!gameOver) {
                    updateScore(); // Update the score if no collision occurred
                }
            }
        }

        private void tickGravityMove() {
            vy += 1; // Increase velocity due to gravity
        }

        private void movePipes() {
            for (Pipe pipe : pipes) {
                pipe.x -= SPEED; // Move each pipe to the left by the defined speed
            }
        }

        private void checkCollision() {
            for (Pipe pipe : pipes) {
                // Check horizontal overlap
                if (birdX >= pipe.x && birdX <= pipe.x + PIPE_WIDTH - 1) {
                    // Check vertical overlap outside the gap
                    if (birdY < pipe.gapStart || birdY > pipe.gapEnd) {
                        gameOver = true; // Set game over if collision detected
                    }
                }
            }
        }

        private void updateScore() {
            for (Pipe pipe : pipes) {
                // Check if the pipe's trailing edge has just crossed the bird's x-coordinate
                if (pipe.x == birdX - 1 && !pipe.scored) {
                    score++; // Increment the score
                    pipe.scored = true; // Mark the pipe as scored to prevent multiple scores
                }
            }
        }

        public int getBirdX() {
            return birdX; // Return the fixed bird x-coordinate
        }

        public int getBirdY() {
            return birdY; // Return the current bird y-position
        }

        public int getVy() {
            return vy; // Return the current bird vertical velocity
        }

        public int getScore() {
            return score; // Return the current score
        }

        public boolean isGameOver() {
            return gameOver; // Return the game over status
        }

        public void addPipeAt(int x, int gapStart, int gapEnd) {
            pipes.add(new Pipe(x, gapStart, gapEnd)); // Add a new pipe to the list
        }

        public int getPipeCount() {
            return pipes.size(); // Return the number of pipes currently in the list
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
                this.scored = false; // Initialize the scored flag to false
            }
        }
    }
}