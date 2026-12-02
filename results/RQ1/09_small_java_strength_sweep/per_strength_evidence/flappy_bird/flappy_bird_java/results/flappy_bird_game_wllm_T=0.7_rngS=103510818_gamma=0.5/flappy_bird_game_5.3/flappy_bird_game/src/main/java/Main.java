import java.util.ArrayList;
import java.util.List;

class Main {
    public static class Pipe {
        private int x;
        private int gapStart;
        private int gapEnd;
        private boolean scored;

        Pipe(int x, int gapStart, int gapEnd) {
            this.x = x;
            this.gapStart = gapStart;
            this.gapEnd = gapEnd;
            this.scored = false;
        }
    }

    public static class Game {
        private final int birdX;
        private int birdY;
        private int vy;
        private int score;
        private boolean gameOver;
        private final List<Pipe> pipes;

        private static final int INITIAL_Y = 50;
        private static final int INITIAL_VY = 0;
        private static final int INITIAL_SCORE = 0;
        private static final int INITIAL_GAMEOVER = Boolean.FALSE;

        private static final int GRAVITY = 1;
        private static final int SPEED = 1;
        private static final int PIPE_WIDTH = 2;

        Game() {
            pipes = new ArrayList<>();
            reset();
        }

        public void reset() {
            birdX = 5;
            birdY = INITIAL_Y;
            vy = INITIAL_VY;
            score = INITIAL_SCORE;
            gameOver = INITIAL_GAMEOVER;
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
                if (!gameOver) {
                    updateScore();
                }
            }
        }

        private void tickGravityMove() {
            vy += GRAVITY;
            birdY += vy;
        }

        private void movePipes() {
            for (Pipe pipe : pipes) {
                pipe.x -= SPEED;
            }
        }

        private void checkCollision() {
            for (Pipe pipe : pipes) {
                if (pipe.x <= birdX && pipe.x + PIPE_WIDTH > birdX) {
                    if (!(birdY >= pipe.gapStart && birdY <= pipe.gapEnd)) {
                        gameOver = true;
                    }
                }
            }
        }

        private void updateScore() {
            for (Pipe pipe : pipes) {
                if (pipe.x + PIPE_WIDTH < birdX) {
                    if (!pipe.scored) {
                        pipe.scored = true;
                        score += 1;
                    }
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

        public int getPipeCount() {
            return pipes.size();
        }

        public void addPipeAt(int x, int gapStart, int gapEnd) {
            if (x < birdX) {
                throw new IllegalArgumentException("Pipe's x-coordinate must be to the right of the bird");
            }
            pipes.add(new Pipe(x, gapStart, gapEnd));
        }
    }

    public static void main(String[] args) {
        // Entry point does nothing
    }
}