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
            tickGravityMove(); // Update velocity due to gravity
            birdY += vy;     // Move the bird vertically based on velocity
            movePipes();     // Move the pipes horizontally
            checkCollision(); // Check for any collisions between the bird and pipes
            if (!gameOver) {
                updateScore(); // Update the score if appropriate
            }
        }

        private void tickGravityMove() {
            vy += 1; // Gravity increases vertical speed downwards
        }

        private void movePipes() {
            for (Pipe pipe : pipes) {
                pipe.x -= SPEED; // Move each pipe to the left by SPEED units
            }
        }

        private void checkCollision() {
            for (Pipe pipe : pipes) {
                // Calculate pipe's right edge
                int pipeRightEdge = pipe.x + PIPE_WIDTH - 1;
                
                // Horizontal check: the bird must overlap with the pipe
                if (birdX >= pipe.x && birdX <= pipeRightEdge || birdX <= pipeRightEdge && birdX >= pipe.x) {
                    // Vertical check: the bird must be outside the gap
                    if (birdY < pipe.gapStart || birdY > pipe.gapEnd) {
                        gameOver = true; // A collision occurred, end the game
                    }
                }
            }
        }

        private void updateScore() {
            for (Pipe pipe : pipes) {
                // Score a point if a pipe's trailing edge has just passed the bird
                if (pipe.x == birdX - 1 && !pipe.scored) {
                    pipe.scored = true; // Mark the pipe scored to prevent double scoring
                    score++; // Increment the score by 1
                }
            }
        }

        public int getBirdX() {
            return birdX; // Fixed bird horizontal position is always 5
        }

        public int getBirdY() {
            return birdY;
        }

        public int getVy() {
            return vy;
        }

        public int getScore() {
            return score;
        }

        public boolean isGameOver() {
            return gameOver;
        }

        public void addPipeAt(int x, int gapStart, int gapEnd) {
            pipes.add(new Pipe(x, gapStart, gapEnd)); // Create new pipe
        }

        public int getPipeCount() {
            return pipes.size(); // Current count of pipes in the game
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
                this.scored = false; // Initialize the pipe's scoring status
            }
        }
    }
}