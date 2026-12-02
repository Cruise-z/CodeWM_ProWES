import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        // Headless operation: no input/output operations
        Game game = new Game();
        game.reset();
        game.tick(); // Example tick to demonstrate operation
        game.addPipeAt(6, 0, 10);
    }

    public static class Game {
        public static final int BIRD_X = 5;
        public static final int DEFAULT_BIRD_Y = 50;
        public static final int DEFAULT_VY = 0;
        public static final int DEFAULT_SCORE = 0;
        public static final int DEFAULT_SPEED = 1;
        public static final int DEFAULT_GRAVITY = 1;
        public static final int PIPE_WIDTH = 2;

        private int birdY;
        private int vy;
        private int score;
        private boolean gameOver;
        private List<Pipe> pipes;

        public Game() {
            this.pipes = new ArrayList<>();
            reset();
        }

        public void reset() {
            this.birdY = DEFAULT_BIRD_Y;
            this.vy = DEFAULT_VY;
            this.score = DEFAULT_SCORE;
            this.gameOver = false;
            this.pipes.clear();
        }

        public void flap() {
            this.vy = -5;
        }

        public void tick() {
            if (!isGameOver()) {
                tickGravityMove();
                tickBirdMovement();
                tickPipeMovement();
                tickCollisionDetection();
                tickScoring();
            }
        }

        private void tickGravityMove() {
            this.vy += DEFAULT_GRAVITY;
        }

        private void tickBirdMovement() {
            this.birdY += this.vy;
        }

        private void tickPipeMovement() {
            for (Pipe pipe : pipes) {
                pipe.move();
            }
        }

        private void tickCollisionDetection() {
            for (Pipe pipe : pipes) {
                if (pipe.collides(this)) {
                    this.gameOver = true;
                    break;
                }
            }
        }

        private void tickScoring() {
            for (Pipe pipe : pipes) {
                if (!pipe.isScored() && pipe.hasPassedBird(BIRD_X)) {
                    this.score++;
                    pipe.setScored(true);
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

        public static class Pipe {
            private int x;
            private int gapStart;
            private int gapEnd;
            private boolean scored;

            public Pipe(int x, int gapStart, int gapEnd) {
                this.x = x;
                this.gapStart = gapStart;
                this.gapEnd = gapEnd;
                this.scored = false;
            }

            public void move() {
                this.x -= DEFAULT_SPEED;
            }

            public boolean collides(Game game) {
                return this.x <= BIRD_X && this.x + PIPE_WIDTH >= BIRD_X &&
                        (game.birdY < gapStart || game.birdY > gapEnd);
            }

            public boolean hasPassedBird(int birdX) {
                return this.x + PIPE_WIDTH == birdX;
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