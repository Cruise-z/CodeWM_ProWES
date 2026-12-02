import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        // Entry point that does nothing and simply returns
        Game game = new Game();
        game.tick(); // Example tick to demonstrate something happens
        game.reset();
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
            vy = -5; // Set bird's upward velocity
        }

        public void tick() {
            if (!gameOver) {
                tickGravityMove(); // Apply gravity and update bird's position
                movePipes(); // Move the pipes horizontally
                checkCollision(); // Check for any collisions
                if (!gameOver) {
                    updateScore(); // Update score if appropriate
                }
            }
        }

        public int getBirdX() {
            return birdX; // Fixed bird's x-coordinate
        }

        public int getBirdY() {
            return birdY; // Current bird's y-position
        }

        public int getVy() {
            return vy; // Current bird's vertical velocity
        }

        public int getScore() {
            return score; // Current game score
        }

        public boolean isGameOver() {
            return gameOver; // Indicates if game is over
        }

        public void addPipeAt(int x, int gapStart, int gapEnd) {
            pipes.add(new Pipe(x, gapStart, gapEnd)); // Add a new pipe
        }

        public int getPipeCount() {
            return pipes.size(); // Current count of pipes
        }

        private void tickGravityMove() {
            vy += 1; // Gravity effect on velocity
            birdY += vy; // Update bird's y-position based on velocity
        }

        private void movePipes() {
            for (Pipe pipe : pipes) {
                pipe.move(SPEED); // Move each pipe left by SPEED units
            }
        }

        private void checkCollision() {
            for (Pipe pipe : pipes) {
                if (pipe.collides(birdY, birdX, PIPE_WIDTH)) {
                    gameOver = true; // Set game over if collision is detected
                }
            }
        }

        private void updateScore() {
            for (Pipe pipe : pipes) {
                if (pipe.trailingEdgePassed(birdX) && !pipe.scored) {
                    pipe.scored = true; // Mark the pipe scored
                    score++; // Increment score
                }
            }
        }

        public static class Pipe {
            private int x;
            private int gapStart;
            private int gapEnd;
            private boolean scored;

            public Pipe(int x, int gapStart, int gapEnd) {
                this.x = x;
                this.gapStart = gapStart;
                this.gapEnd = gapEnd;
                this.scored = false;
            }

            public void move(int dx) {
                this.x -= dx; // Move the pipe left by dx units
            }

            public boolean collides(int birdY, int birdX, int birdWidth) {
                // Inclusive check for pipe's x-range overlap with bird
                boolean xOverlap = birdX >= x && birdX < x + PIPE_WIDTH;
                // Inclusive check for pipe's gap y-range overlap with bird
                boolean yOverlap = !(birdY >= gapStart && birdY <= gapEnd);
                return xOverlap && yOverlap;
            }

            public boolean trailingEdgePassed(int birdX) {
                return x + PIPE_WIDTH == birdX; // Check if pipe's trailing edge has passed the bird
            }
        }
    }
}