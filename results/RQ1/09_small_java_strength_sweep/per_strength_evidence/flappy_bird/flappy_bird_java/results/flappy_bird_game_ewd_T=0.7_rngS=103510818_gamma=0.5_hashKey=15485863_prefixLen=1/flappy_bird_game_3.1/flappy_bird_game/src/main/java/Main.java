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
            moveBird(); // Update bird's position based on velocity
            movePipes(); // Move the pipes to the left
            checkCollision(); // Check for any collisions
            if (!gameOver) {
                updateScore(); // Update the score if appropriate
            }
        }

        private void tickGravityMove() {
            vy += GRAVITY; // Increase velocity due to gravity
        }

        private void moveBird() {
            birdY += vy; // Update bird's Y position based on velocity
        }

        private void movePipes() {
            for (Pipe pipe : pipes) {
                pipe.move(); // Move each pipe to the left by the speed value
            }
        }

        private void checkCollision() {
            for (Pipe pipe : pipes) {
                if (pipe.collidesWith(birdY)) {
                    gameOver = true; // Set game over to true if collision is detected
                }
            }
        }

        private void updateScore() {
            for (Pipe pipe : pipes) {
                if (pipe.trailingEdgePassed(BIRD_X) && !pipe.scored) {
                    score++; // Increment score if a pipe's trailing edge has passed the bird
                    pipe.scored = true; // Mark the pipe as scored to prevent re-scoring
                }
            }
        }

        public int getBirdX() {
            return BIRD_X; // Fixed bird X coordinate
        }

        public int getBirdY() {
            return birdY; // Current bird Y coordinate
        }

        public int getVy() {
            return vy; // Current vertical velocity of the bird
        }

        public int getScore() {
            return score; // Current score of the game
        }

        public boolean isGameOver() {
            return gameOver; // True if game over condition is met
        }

        public void addPipeAt(int x, int gapStart, int gapEnd) {
            pipes.add(new Pipe(x, gapStart, gapEnd)); // Add a new pipe to the list
        }

        public int getPipeCount() {
            return pipes.size(); // Current count of pipes in the list
        }

        private static class Pipe {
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

            void move() {
                x -= SPEED; // Move the pipe to the left by speed value
            }

            boolean collidesWith(int birdY) {
                return (x <= BIRD_X && x + PIPE_WIDTH >= BIRD_X) && 
                       !(birdY >= gapStart && birdY <= gapEnd); // Check if there's a collision with the bird
            }

            boolean trailingEdgePassed(int birdX) {
                return x + PIPE_WIDTH < birdX; // Check if the trailing edge of the pipe has passed the bird
            }
        }
    }
}