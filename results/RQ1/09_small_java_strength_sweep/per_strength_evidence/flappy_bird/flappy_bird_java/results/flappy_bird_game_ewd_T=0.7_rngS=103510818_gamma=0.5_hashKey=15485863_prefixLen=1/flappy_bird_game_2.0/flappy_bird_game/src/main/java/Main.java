import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        // Entry point for the application, starts and returns without reading input or opening a GUI
        Game game = new Game();
        // Small demonstration of the game mechanics
        game.reset();
        game.flap();
        game.tick();
        game.addPipeAt(6, 0, 10);
        game.tick();
    }

    public static class Game {
        private final List<Pipe> pipes = new ArrayList<>();
        private int birdX = 5;
        private int birdY = 50;
        private int vy = 0;
        private int score = 0;
        private boolean gameOver = false;
        private static final int PIPE_WIDTH = 2;
        private static final int SPEED = 1;

        public Game() {
            reset(); // Initialize the game with the default state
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
            vy = -5; // Set vertical velocity to -5 immediately
        }

        public void tick() {
            tickGravityMove(); // Apply gravity
            moveBird(); // Update bird's position
            movePipes(); // Move all pipes
            checkCollision(); // Check for collisions
            updateScore(); // Update score if appropriate
        }

        private void tickGravityMove() {
            vy += 1; // Increase velocity due to gravity
        }

        private void moveBird() {
            birdY += vy; // Update bird's vertical position
        }

        private void movePipes() {
            for (Pipe pipe : pipes) {
                pipe.x -= SPEED; // Move each pipe to the left
            }
        }

        private void checkCollision() {
            for (Pipe pipe : pipes) {
                if (birdX >= pipe.x && birdX <= pipe.x + PIPE_WIDTH - 1) {
                    if (birdY < pipe.gapStart || birdY > pipe.gapEnd) {
                        gameOver = true; // Bird collides with pipe
                    }
                }
            }
        }

        private void updateScore() {
            for (Pipe pipe : pipes) {
                if (!pipe.scored && pipe.x + PIPE_WIDTH - 1 < birdX) {
                    score++; // Increment score if pipe's trailing edge has passed the bird
                    pipe.scored = true; // Mark the pipe as scored
                }
            }
        }

        public int getBirdX() {
            return birdX; // Fixed bird x coordinate
        }

        public int getBirdY() {
            return birdY; // Current bird y position
        }

        public int getVy() {
            return vy; // Current bird vertical velocity
        }

        public int getScore() {
            return score; // Current score
        }

        public boolean isGameOver() {
            return gameOver; // True if a collision has occurred
        }

        public void addPipeAt(int x, int gapStart, int gapEnd) {
            pipes.add(new Pipe(x, gapStart, gapEnd)); // Add a new pipe with specified parameters
        }

        public int getPipeCount() {
            return pipes.size(); // Current number of pipes in the collection
        }

        public static class Pipe {
            public int x;
            public int gapStart;
            public int gapEnd;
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