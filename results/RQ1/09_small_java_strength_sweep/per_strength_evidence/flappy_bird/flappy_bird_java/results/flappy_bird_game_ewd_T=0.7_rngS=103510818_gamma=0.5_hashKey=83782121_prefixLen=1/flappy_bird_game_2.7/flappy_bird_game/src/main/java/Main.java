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
            birdX = 5;
            birdY = 50;
            vy = 0;
            score = 0;
            gameOver = false;
            pipes.clear();
        }

        public void flap() {
            vy = -5;
        }

        public void tick() {
            if (gameOver) {
                return;
            }
            tickGravityMove();
            movePipes();
            checkCollision();
            updateScore();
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
            pipes.add(new Pipe(x, gapStart, gapEnd));
        }

        public int getPipeCount() {
            return pipes.size();
        }

        private int birdX;
        private int birdY;
        private int vy;
        private int score;
        private boolean gameOver;
        private final List<Pipe> pipes;
        private static final int PIPE_WIDTH = 2;
        private static final int SPEED = 1;

        private void tickGravityMove() {
            vy += 1;  // Apply gravity
            birdY += vy;  // Update bird position
        }

        private void movePipes() {
            for (Pipe pipe : pipes) {
                pipe.x -= SPEED;  // Move pipes to the left
            }
        }

        private void checkCollision() {
            for (Pipe pipe : pipes) {
                // Check horizontal overlap
                if (birdX >= pipe.x && birdX <= pipe.x + PIPE_WIDTH - 1) {
                    // Check vertical collision
                    if (birdY < pipe.gapStart || birdY > pipe.gapEnd) {
                        gameOver = true;
                        return;
                    }
                }
            }
        }

        private void updateScore() {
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
            this.x = x;
            this.gapStart = gapStart;
            this.gapEnd = gapEnd;
            this.scored = false;
        }
    }
}