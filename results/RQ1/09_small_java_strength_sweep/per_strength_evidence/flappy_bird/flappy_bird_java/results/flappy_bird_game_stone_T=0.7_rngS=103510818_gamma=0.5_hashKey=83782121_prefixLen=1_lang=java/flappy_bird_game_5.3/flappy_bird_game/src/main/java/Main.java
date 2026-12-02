import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        // No input handling or GUI, simply return.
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
            // Initialize with empty pipe list.
            reset();
        }

        public void reset() {
            // Reset to initial state.
            birdX = 5;
            birdY = 50;
            vy = 0;
            score = 0;
            gameOver = false;
            pipes.clear();
        }

        public void flap() {
            // Flap sets immediate vertical velocity.
            vy = -5;
        }

        public void tick() {
            if (gameOver) {
                return;
            }
            // Apply gravity.
            vy += 1;
            // Bird's vertical movement.
            birdY += vy;
            // Pipes' horizontal movement.
            for (Pipe pipe : pipes) {
                pipe.x -= SPEED;
            }
            // Detect collision.
            checkCollision();
            // Increment score if applicable.
            updateScore();
        }

        public int getBirdX() {
            // Return the bird's fixed x coordinate.
            return birdX;
        }

        public int getBirdY() {
            // Return the bird's current y position.
            return birdY;
        }

        public int getVy() {
            // Return the bird's current vertical velocity.
            return vy;
        }

        public int getScore() {
            // Return the current game score.
            return score;
        }

        public boolean isGameOver() {
            // Return the game's over status.
            return gameOver;
        }

        public void addPipeAt(int x, int gapStart, int gapEnd) {
            // Add pipe to list with provided attributes.
            pipes.add(new Pipe(x, gapStart, gapEnd));
        }

        public int getPipeCount() {
            // Return the count of pipes.
            return pipes.size();
        }

        private void checkCollision() {
            // Detect collision between bird and pipes.
            for (Pipe pipe : pipes) {
                if (isPipeColliding(pipe)) {
                    gameOver = true;
                }
            }
        }

        private boolean isPipeColliding(Pipe pipe) {
            // Calculate collision with pipe edges and vertical bounds.
            int pipeLeft = pipe.x;
            int pipeRight = pipe.x + PIPE_WIDTH - 1;
            boolean horizontalOverlap = (birdX >= pipeLeft && birdX <= pipeRight);
            boolean withinGap = (birdY >= pipe.gapStart && birdY <= pipe.gapEnd);
            return horizontalOverlap && !withinGap;
        }

        private void updateScore() {
            // Increment the score based on pipe trailing edge crossing.
            for (Pipe pipe : pipes) {
                if (!pipe.scored && pipe.x + PIPE_WIDTH - 1 < birdX) {
                    score += 1;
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

        public Pipe(int x, int gapStart, int gapEnd) {
            // Initialize a pipe's starting attributes.
            this.x = x;
            this.gapStart = gapStart;
            this.gapEnd = gapEnd;
            this.scored = false;
        }
    }
}