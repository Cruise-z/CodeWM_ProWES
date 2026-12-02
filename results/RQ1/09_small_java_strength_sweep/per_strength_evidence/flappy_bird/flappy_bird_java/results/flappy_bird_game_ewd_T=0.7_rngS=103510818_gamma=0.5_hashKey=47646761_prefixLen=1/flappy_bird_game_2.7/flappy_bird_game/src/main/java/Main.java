
import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        // Start and return without reading input or opening a GUI.
    }

    public static class Game {
        private final List<Pipe> pipes = new ArrayList<>();
        private final int BIRD_X = 5;
        private final int PIPE_WIDTH = 2;
        private final int SPEED = 1;

        private int birdY;
        private int vy;
        private int score;
        private boolean gameOver;

        public Game() {
            reset();
        }

        public void reset() {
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

        private void tickGravityMove() {
            vy++;
            birdY += vy;
        }

        private void movePipes() {
            for (Pipe pipe : pipes) {
                pipe.x -= SPEED;
            }
            // Remove pipes that are completely off-screen to prevent unnecessary checks
            while (!pipes.isEmpty() && pipes.get(0).x + PIPE_WIDTH < BIRD_X) {
                pipes.remove(0);
            }
        }

        private void checkCollision() {
            for (Pipe pipe : pipes) {
                int pipeXStart = pipe.x;
                int pipeXEnd = pipeXStart + PIPE_WIDTH - 1;

                if (BIRD_X >= pipeXStart && BIRD_X <= pipeXEnd) {
                    if (birdY < pipe.gapStart || birdY > pipe.gapEnd) {
                        gameOver = true;
                        return;
                    }
                }
            }
        }

        private void updateScore() {
            for (Pipe pipe : pipes) {
                int pipeTrailingEdge = pipe.x + PIPE_WIDTH - 1;
                if (pipeTrailingEdge == BIRD_X && !pipe.scored) {
                    score++;
                    pipe.scored = true;
                }
            }
        }

        public int getBirdX() {
            return BIRD_X;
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