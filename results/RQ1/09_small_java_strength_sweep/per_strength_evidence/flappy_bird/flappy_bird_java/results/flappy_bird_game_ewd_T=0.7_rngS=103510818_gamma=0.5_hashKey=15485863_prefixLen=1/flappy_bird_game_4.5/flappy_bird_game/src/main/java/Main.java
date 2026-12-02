import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        // Entry point for the application, starts and immediately returns
        Game game = new Game();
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
            reset(); // Initialize the game to the default state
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
            vy = -5; // Instantly set the vertical velocity to -5
        }

        public void tick() {
            tickGravityMove(); // Apply gravity
            moveBird(); // Move the bird according to the vertical velocity
            movePipes(); // Move the pipes horizontally
            checkCollision(); // Check for any collisions between the bird and pipes
            if (!gameOver) {
                updateScore(); // Update the score if appropriate
            }
        }

        private void tickGravityMove() {
            vy += 1; // Gravity increases vertical velocity by 1
        }

        private void moveBird() {
            birdY += vy; // Move the bird's y position based on the vertical velocity
        }

        private void movePipes() {
            for (Pipe pipe : pipes) {
                pipe.x -= SPEED; // Move each pipe to the left by the defined speed
            }
        }

        private void checkCollision() {
            for (Pipe pipe : pipes) {
                // Check horizontal overlap with the pipe
                if (birdX >= pipe.x && birdX <= pipe.x + PIPE_WIDTH - 1) {
                    // Check vertical inclusion in the gap or collision otherwise
                    if (!(birdY >= pipe.gapStart && birdY <= pipe.gapEnd)) {
                        gameOver = true; // Bird collides with the pipe
                    }
                }
            }
        }

        private void updateScore() {
            for (Pipe pipe : pipes) {
                // Score a point if the trailing edge of the pipe crosses birdX and it's never scored before
                if (pipe.x == birdX - 1 && !pipe.scored) {
                    pipe.scored = true; // Mark the pipe scored to prevent multiple scores
                    score++; // Increment the score by 1
                }
            }
        }

        public int getBirdX() {
            return birdX; // Fixed bird's x-coordinate
        }

        public int getBirdY() {
            return birdY; // Current bird's y-coordinate
        }

        public int getVy() {
            return vy; // Current vertical velocity of the bird
        }

        public int getScore() {
            return score; // Current game score
        }

        public boolean isGameOver() {
            return gameOver; // True if a collision occurred, false otherwise
        }

        public void addPipeAt(int x, int gapStart, int gapEnd) {
            pipes.add(new Pipe(x, gapStart, gapEnd)); // Create and add a new pipe to the list
        }

        public int getPipeCount() {
            return pipes.size(); // Current count of pipes in the list
        }

        public static class Pipe {
            int x; // Leftmost position of the pipe
            int gapStart; // Top of the open gap in the pipe
            int gapEnd; // Bottom of the open gap in the pipe
            boolean scored = false; // Whether the score has already been incremented for this pipe

            public Pipe(int x, int gapStart, int gapEnd) {
                this.x = x;
                this.gapStart = gapStart;
                this.gapEnd = gapEnd;
            }
        }
    }
}