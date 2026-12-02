import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        Game game = new Game();
        // Demonstration sequence
        game.addPipeAt(5, 0, 100);
        game.tick(); // First tick
        game.tick(); // Second tick
        // End of demonstration
    }

    public static class Game {
        private final List<Pipe> pipes = new ArrayList<>();
        private int birdY;
        private int vy;
        private int score;
        private boolean gameOver;

        private static final int BIRD_X = 5;
        private static final int GRAVITY = 1;
        private static final int SPEED = 1;
        private static final int PIPE_WIDTH = 2;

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
                tickBirdMovement();
                tickPipeMovement();
                tickCollision();
                tickScore();
            }
        }

        private void tickGravityMove() {
            vy += GRAVITY;
        }

        private void tickBirdMovement() {
            birdY += vy;
        }

        private void tickPipeMovement() {
            for (Pipe pipe : pipes) {
                pipe.move(SPEED);
            }
        }

        private void tickCollision() {
            for (Pipe pipe : pipes) {
                if (pipe.collides(BIRD_X, birdY)) {
                    gameOver = true;
                    break;
                }
            }
        }

        private void tickScore() {
            for (Pipe pipe : pipes) {
                if (!pipe.isScored() && pipe.hasPassed(birdY, birdX())) {
                    pipe.setScored(true);
                    score++;
                }
            }
        }

        public int birdX() {
            return BIRD_X;
        }

        public int birdY() {
            return birdY;
        }

        public int vy() {
            return vy;
        }

        public int score() {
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
            private int x;
            private final int gapStart;
            private final int gapEnd;
            private boolean scored;

            public Pipe(int x, int gapStart, int gapEnd) {
                this.x = x;
                this.gapStart = gapStart;
                this.gapEnd = gapEnd;
                this.scored = false;
            }

            public void move(int units) {
                this.x -= units;
            }

            public boolean collides(int birdX, int birdY) {
                return birdX >= x && birdX < x + PIPE_WIDTH && (birdY < gapStart || birdY > gapEnd);
            }

            public boolean hasPassed(int birdY, int birdX) {
                return x + PIPE_WIDTH <= birdX;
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