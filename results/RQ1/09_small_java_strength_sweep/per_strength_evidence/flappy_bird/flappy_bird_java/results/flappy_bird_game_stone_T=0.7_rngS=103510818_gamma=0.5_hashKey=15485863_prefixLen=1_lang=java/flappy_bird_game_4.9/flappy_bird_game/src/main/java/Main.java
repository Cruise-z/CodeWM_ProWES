import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        // Entry point that does nothing and simply demonstrates constructing a Game
        Game game = new Game();
    }

    public static class Game {
        private final List<Pipe> pipes;
        private int birdX;
        private int birdY;
        private int vy;
        private int score;
        private boolean gameOver;
        private static final int PIPE_WIDTH = 2;
        private static final int SPEED = 1;

        public Game() {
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
            if (!gameOver) {
                tickGravityMove();
                birdY += vy;
                movePipes();
                checkCollision();
                if (!gameOver) {
                    updateScore();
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

        private void tickGravityMove() {
            vy++;
        }

        private void movePipes() {
            for (Pipe pipe : pipes) {
                pipe.move();
            }
        }

        private void checkCollision() {
            for (Pipe pipe : pipes) {
                if (pipe.collidesWith(birdY)) {
                    gameOver = true;
                    break;
                }
            }
        }

        private void updateScore() {
            for (Pipe pipe : pipes) {
                if (!pipe.isScored() && pipe.hasPassed(birdX)) {
                    pipe.setScored(true);
                    score++;
                }
            }
        }

        public static class Pipe {
            private final int width;
            private int x;
            private final int gapStart;
            private final int gapEnd;
            private boolean scored;

            public Pipe(int x, int gapStart, int gapEnd) {
                this.x = x;
                this.width = PIPE_WIDTH;
                this.gapStart = gapStart;
                this.gapEnd = gapEnd;
                this.scored = false;
            }

            public void move() {
                this.x -= SPEED;
            }

            public boolean collidesWith(int birdY) {
                return x <= birdX && x + width >= birdX && !(birdY >= gapStart && birdY <= gapEnd);
            }

            public boolean hasPassed(int birdX) {
                return x + width < birdX;
            }

            public boolean isScored() {
                return scored;
            }

            public void setScored(boolean scored) {
                this.scored = scored;
            }
        }
    }
}