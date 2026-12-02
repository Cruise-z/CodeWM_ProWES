import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        // Entry point for the application, starts and returns without reading input or opening a GUI
    }

    public static class Game {
        private int birdX = 5;
        private int birdY = 50;
        private int vy = 0;
        private int score = 0;
        private boolean gameOver = false;
        private final List<Pipe> pipes = new ArrayList<>();
        private final int PIPE_WIDTH = 2;
        private final int SPEED = 1;

        public Game() {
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
            tickGravityMove();
            birdY += vy;
            movePipes();
            checkCollision();
            if (!gameOver) {
                updateScore();
            }
        }

        private void tickGravityMove() {
            vy++;
        }

        private void movePipes() {
            for (Pipe pipe : pipes) {
                pipe.x -= SPEED;
            }
        }

        private void checkCollision() {
            for (Pipe pipe : pipes) {
                if (birdY < pipe.gapStart || birdY > pipe.gapEnd) {
                    if (birdX >= pipe.x && birdX <= pipe.x + PIPE_WIDTH - 1) {
                        gameOver = true;
                        break;
                    }
                }
            }
        }

        private void updateScore() {
            for (Pipe pipe : pipes) {
                if (!pipe.scored && pipe.x + PIPE_WIDTH - 1 < birdX) {
                    score++;
                    pipe.scored = true;
                }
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
            pipes.add(new Pipe(x, gapStart, gapEnd));
        }

        public int getPipeCount() {
            return pipes.size();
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