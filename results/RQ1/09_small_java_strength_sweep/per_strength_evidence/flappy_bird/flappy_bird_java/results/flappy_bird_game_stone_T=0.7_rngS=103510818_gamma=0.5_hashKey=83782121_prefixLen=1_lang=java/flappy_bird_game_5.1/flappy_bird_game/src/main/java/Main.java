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
            Pipe pipe = new Pipe();
            pipe.x = x;
            pipe.gapStart = gapStart;
            pipe.gapEnd = gapEnd;
            pipe.scored = false;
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
            // pipes.removeIf(pipe -> pipe.x < -PIPE_WIDTH);
        }

        private void checkCollision() {
            for (Pipe pipe : pipes) {
                // Horizontal overlap
                if (pipe.x <= birdX && birdX <= pipe.x + PIPE_WIDTH) {
                    // Vertical overlap
                    if (!(gapStart <= birdY && birdY <= pipe.gapEnd)) {
                        gameOver = true;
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

        public static class Pipe {
            public int x;
            public int gapStart;
            public int gapEnd;
            public boolean scored;
        }
    }
}