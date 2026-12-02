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
            vy = -5; // Set the vertical velocity to -5 for flapping
        }

        public void tick() {
            tickGravityMove(); // Apply gravity
            movePipes(); // Move the pipes
            checkCollision(); // Check for collisions
            updateScore(); // Update the score if appropriate
        }

        private void tickGravityMove() {
            vy += 1; // Apply gravity
            birdY += vy; // Move the bird
        }

        private void movePipes() {
            for (Pipe pipe : pipes) {
                pipe.x -= SPEED; // Move each pipe to the left
            }
        }

        private void checkCollision() {
            for (Pipe pipe : pipes) {
                if (birdX >= pipe.x && birdX <= pipe.x + PIPE_WIDTH - 1 &&
                        (birdY < pipe.gapStart || birdY > pipe.gapEnd)) {
                    gameOver = true; // Bird is within the pipe's x-range but outside the gap
                }
            }
        }

        private void updateScore() {
            for (Pipe pipe : pipes) {
                if (!pipe.scored && pipe.x + PIPE_WIDTH - 1 < birdX) {
                    score++; // Increment score if the pipe's trailing edge has passed the bird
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
            return gameOver; // Return true if a collision has occurred, false otherwise
        }

        public void addPipeAt(int x, int gapStart, int gapEnd) {
            pipes.add(new Pipe(x, gapStart, gapEnd)); // Add a new pipe with the specified parameters
        }

        public int getPipeCount() {
            return pipes.size(); // Return the current number of pipes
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