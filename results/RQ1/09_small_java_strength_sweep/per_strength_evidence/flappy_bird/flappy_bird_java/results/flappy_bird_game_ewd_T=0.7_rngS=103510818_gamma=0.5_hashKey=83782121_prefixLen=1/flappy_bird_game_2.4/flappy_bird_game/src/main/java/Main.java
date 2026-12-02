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
            reset();
        }

        public void reset() {
            this.birdX = 5;
            this.birdY = 50;
            this.vy = 0;
            this.score = 0;
            this.gameOver = false;
            this.pipes.clear();
        }

        public void flap() {
            // Sets vy=-5 for the next tick processing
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
            if (!gameOver) {
                updateScore();
            }
        }

        public int getBirdX() {
            return birdX;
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
            Pipe pipe = new Pipe(x, gapStart, gapEnd);
            pipes.add(pipe);
        }

        public int getPipeCount() {
            return pipes.size();
        }

        private void tickGravityMove() {
            // Apply gravity to bird's vertical velocity
            vy += 1;
            // Apply bird's velocity to bird's position
            birdY += vy;
        }

        private void movePipes() {
            for (Pipe pipe : pipes) {
                pipe.x -= SPEED;
            }
        }

        private void checkCollision() {
            for (Pipe pipe : pipes) {
                // Check horizontal overlap
                if (birdX >= pipe.x && birdX <= pipe.x + PIPE_WIDTH) {
                    // Check vertical overlap
                    if (birdY < pipe.gapStart || birdY > pipe.gapEnd) {
                        gameOver = true;
                        return;
                    }
                }
            }
        }

        private void updateScore() {
            for (Pipe pipe : pipes) {
                if (!pipe.scored && pipe.x + PIPE_WIDTH < birdX) {
                    score += 1;
                    pipe.scored = true;
                }
            }
        }

        private final List<Pipe> pipes;
        private final int PIPE_WIDTH = 2;
        private final int SPEED = 1;
        private int birdX;
        private int birdY;
        private int vy;
        private int score;
        private boolean gameOver;
    }

    public static class Pipe {
        public Pipe(int x, int gapStart, int gapEnd) {
            this.x = x;
            this.gapStart = gapStart;
            this.gapEnd = gapEnd;
            this.scored = false;
        }

        public int x;
        public int gapStart;
        public int gapEnd;
        public boolean scored;
    }
}