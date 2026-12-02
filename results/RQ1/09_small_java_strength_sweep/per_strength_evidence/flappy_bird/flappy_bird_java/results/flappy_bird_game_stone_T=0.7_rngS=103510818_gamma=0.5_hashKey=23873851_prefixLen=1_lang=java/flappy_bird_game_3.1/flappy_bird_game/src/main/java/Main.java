import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        // Start and return without reading input or opening a GUI.
    }

    public static class Game {
        private final List<Pipe> pipes;
        private int birdX;
        private int birdY;
        private int vy;
        private int score;
        private boolean gameOver;
        private static final int BIRD_START_Y = 50;
        private static final int GRAVITY = 1;
        private static final int FLAP_STRENGTH = -5;
        private static final int PIPE_WIDTH = 2;
        private static final int SPEED = 1;

        public Game() {
            this.pipes = new ArrayList<>();
            this.reset();
        }

        public void reset() {
            this.birdX = 5;
            this.birdY = BIRD_START_Y;
            this.vy = 0;
            this.score = 0;
            this.gameOver = false;
            this.pipes.clear();
        }

        public void flap() {
            this.vy = FLAP_STRENGTH;
        }

        public void tick() {
            if (this.gameOver) {
                return;
            }
            this.tickGravityMove();
            this.moveBird();
            this.movePipes();
            this.checkCollision();
            if (!this.gameOver) {
                this.updateScore();
            }
        }

        public int getBirdX() {
            return this.birdX;
        }

        public int getBirdY() {
            return this.birdY;
        }

        public int getVy() {
            return this.vy;
        }

        public int getScore() {
            return this.score;
        }

        public boolean isGameOver() {
            return this.gameOver;
        }

        public void addPipeAt(int x, int gapStart, int gapEnd) {
            this.pipes.add(new Pipe(x, gapStart, gapEnd));
        }

        public int getPipeCount() {
            return this.pipes.size();
        }

        private void tickGravityMove() {
            this.vy += GRAVITY;
        }

        private void moveBird() {
            this.birdY += this.vy;
        }

        private void movePipes() {
            for (Pipe pipe : this.pipes) {
                pipe.x -= SPEED;
            }
        }

        private void checkCollision() {
            for (Pipe pipe : this.pipes) {
                if (pipe.x <= this.birdX && this.birdX <= pipe.x + PIPE_WIDTH - 1) {
                    if (this.birdY < pipe.gapStart || this.birdY > pipe.gapEnd) {
                        this.gameOver = true;
                    }
                }
            }
        }

        private void updateScore() {
            for (Pipe pipe : this.pipes) {
                if (!pipe.scored && pipe.x + PIPE_WIDTH - 1 < this.birdX) {
                    this.score++;
                    pipe.scored = true;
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
}