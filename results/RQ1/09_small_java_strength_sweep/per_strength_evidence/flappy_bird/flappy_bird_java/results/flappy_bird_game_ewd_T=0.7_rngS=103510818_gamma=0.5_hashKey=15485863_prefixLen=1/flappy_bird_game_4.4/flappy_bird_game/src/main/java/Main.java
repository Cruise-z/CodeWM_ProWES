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
                if (birdX >= pipe.x - PIPE_WIDTH && birdX <= pipe.x) {
                    // Check vertical overlap with the pipe gap
                    if (birdY < pipe.gapStart || birdY > pipe.gapEnd) {
                        gameOver = true; // Collision detected, game over
                    }
                }
            }
        }

        private void updateScore() {
            for (Pipe pipe : pipes) {
                // Score a point if a pipe's trailing edge has just passed the bird
                if (pipe.x == birdX - 1 && !pipe.scored) {
                    score++; // Increment the score by 1
                    pipe.scored = true; // Mark the pipe as scored to prevent multiple scores
                }
            }
        }

        public int getBirdX() {
            return birdX; // Get the static bird's x-coordinate
        }

        public int getBirdY() {
            return birdY; // Get the current bird's y-position
        }

        public int getVy() {
            return vy; // Get the current bird's vertical velocity
        }

        public int getScore() {
            return score; // Get the current score of the game
        }

        public boolean isGameOver() {
            return gameOver; // Get the game over status
        }

        public void addPipeAt(int x, int gapStart, int gapEnd) {
            pipes.add(new Pipe(x, gapStart, gapEnd)); // Add a new pipe to the list at the specified location and gap
        }

        public int getPipeCount() {
            return pipes.size(); // Get the number of pipes currently in the list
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