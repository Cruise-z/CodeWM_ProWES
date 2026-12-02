import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        // No input reading or GUI opening
    }

    public static class Game {
        public Game() {
            // Initialize pipes list to ensure it's non-null before any method call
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
            vy++;
            birdY += vy;
        }

        private void movePipes() {
            for (Pipe pipe : pipes) {
                pipe.x -= SPEED;
            }
        }

        private void checkCollision() {
            for (Pipe pipe : pipes) {
                if (isColliding(pipe)) {
                    gameOver = true;
                    break;
                }
            }
        }

        private boolean isColliding(Pipe pipe) {
            // Horizontal overlap: birdX is between pipe's left and right edges
            boolean horizontalOverlap = pipe.x <= birdX && birdX <= pipe.x + PIPE_WIDTH;
            // Vertical overlap: birdY is outside the pipe's gap
            boolean verticalOutsideGap = birdY < pipe.gapStart || birdY > pipe.gapEnd;
            return horizontalOverlap && verticalOutsideGap;
        }

        private void updateScore() {
            for (Pipe pipe : pipes) {
                if (!pipe.scored && pipe.x + PIPE_WIDTH < birdX) {
                    score++;
                    pipe.scored = true;
                }
            }
        }

        private final List<Pipe> pipes;
        private int birdX;
        private int birdY;
        private int vy;
        private int score;
        private boolean gameOver;
        private static final int PIPE_WIDTH = 2;
        private static final int SPEED = 1;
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