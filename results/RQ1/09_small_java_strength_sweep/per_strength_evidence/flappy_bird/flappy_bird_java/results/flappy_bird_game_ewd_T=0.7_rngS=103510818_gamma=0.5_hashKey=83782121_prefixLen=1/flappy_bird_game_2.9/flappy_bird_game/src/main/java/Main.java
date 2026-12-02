import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        // No input reading or GUI opening
    }

    public static class Game {
        public Game() {
            // Initialize pipes list to ensure non-null
            this.pipes = new ArrayList<>();
            // Reset to initial state
            reset();
        }

        public void reset() {
            // Reset bird and game state
            this.birdX = 5;
            this.birdY = 50;
            this.vy = 0;
            this.score = 0;
            this.gameOver = false;
            // Clear pipes
            this.pipes.clear();
        }

        public void flap() {
            // Set vertical velocity to -5
            this.vy = -5;
        }

        public void tick() {
            // Apply gravity
            tickGravityMove();
            // Move pipes
            movePipes();
            // Check collision
            checkCollision();
            // Update score
            updateScore();
        }

        public int getBirdX() {
            // Return the bird's fixed x coordinate
            return this.birdX;
        }

        public int getBirdY() {
            // Return the bird's current y position
            return this.birdY;
        }

        public int getVy() {
            // Return the bird's current vertical velocity
            return this.vy;
        }

        public int getScore() {
            // Return the current score
            return this.score;
        }

        public boolean isGameOver() {
            // Return whether the game is over
            return this.gameOver;
        }

        public void addPipeAt(int x, int gapStart, int gapEnd) {
            // Add a pipe with the given parameters
            Pipe pipe = new Pipe();
            pipe.x = x;
            pipe.gapStart = gapStart;
            pipe.gapEnd = gapEnd;
            pipe.scored = false;
            this.pipes.add(pipe);
        }

        public int getPipeCount() {
            // Return the number of pipes
            return this.pipes.size();
        }

        private final List<Pipe> pipes;
        private final int PIPE_WIDTH = 2;
        private final int SPEED = 1;
        private int birdX;
        private int birdY;
        private int vy;
        private int score;
        private boolean gameOver;

        private void tickGravityMove() {
            // Apply gravity to bird
            this.vy += 1;
            // Update bird's vertical position
            this.birdY += this.vy;
        }

        private void movePipes() {
            // Move all pipes to the left by SPEED units
            for (Pipe pipe : pipes) {
                pipe.x -= SPEED;
            }
            // Remove pipes that have moved completely off-screen (to the left)
            pipes.removeIf(pipe -> pipe.x + PIPE_WIDTH <= 0);
        }

        private void checkCollision() {
            // Check collision with all pipes
            for (Pipe pipe : pipes) {
                // Horizontal overlap: birdX is between pipe.x and pipe.x + PIPE_WIDTH
                if (this.birdX >= pipe.x && this.birdX <= pipe.x + PIPE_WIDTH) {
                    // Vertical overlap: birdY is outside the pipe gap
                    if (this.birdY < pipe.gapStart || this.birdY > pipe.gapEnd) {
                        this.gameOver = true;
                    }
                }
            }
        }

        private void updateScore() {
            // Increment score if pipes have passed the bird and haven't been scored yet
            for (Pipe pipe : pipes) {
                // Trailing edge condition: pipe's left edge + PIPE_WIDTH is exactly birdX
                if (pipe.x + PIPE_WIDTH == birdX && !pipe.scored) {
                    this.score += 1;
                    pipe.scored = true;
                }
            }
        }
    }

    public static class Pipe {
        public int x;
        public int gapStart;
        public int gapEnd;
        public boolean scored;
    }
}