import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        // No input reading or GUI, simply return.
    }

    public static class Game {
        public Game() {
            pipes = new ArrayList<>();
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
            if (!gameOver) {
                tickGravityMove();
                movePipes();
                checkCollision();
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
            vy += 1;
            birdY += vy;
        }

        private void movePipes() {
            for (Pipe pipe : pipes) {
                pipe.x -= SPEED;
            }
            // Optionally remove off-screen pipes
            // pipes.removeIf(pipe -> pipe.x + PIPE_WIDTH < birdX);
        }

        private void checkCollision() {
            for (Pipe pipe : pipes) {
                if (birdX >= pipe.x && birdX <= pipe.x + PIPE_WIDTH) {
                    if (birdY < pipe.gapStart || birdY > pipe.gapEnd) {
                        gameOver = true;
                        return;
                    }
                }
            }
        }

        private void updateScore() {
            for (Pipe pipe : pipes) {
                if (pipe.x + PIPE_WIDTH == birdX && !pipe.scored) {
                    score++;
                    pipe.scored = true;
                }
            }
        }

        private final List<Pipe> pipes;
        private final int birdX;  // Fixed x-coordinate for the bird
        private int birdY;  // y-coordinate for the bird
        private int vy;     // Vertical velocity
        private int score;  // Player's score
        private boolean gameOver;
        private static final int PIPE_WIDTH = 2;
        private static final int SPEED = 1;

        public static class Pipe {
            Pipe(int x, int gapStart, int gapEnd) {
                this.x = x;
                this.gapStart = gapStart;
                this.gapEnd = gapEnd;
                this.scored = false;
            }

            final int x;
            final int gapStart;
            final int gapEnd;
            boolean scored;
        }
    }
}