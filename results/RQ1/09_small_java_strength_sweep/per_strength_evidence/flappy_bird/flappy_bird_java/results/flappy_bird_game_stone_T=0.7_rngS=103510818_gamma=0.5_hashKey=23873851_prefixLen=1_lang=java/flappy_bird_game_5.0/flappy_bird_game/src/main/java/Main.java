import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        // Start and return immediately without reading input or opening a GUI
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
        private static final int BIRD_START_VY = 0;
        private static final int BIRD_DEFAULT_X = 5;
        private static final int PIPE_WIDTH = 2;
        private static final int SPEED = 1;

        public Game() {
            this.pipes = new ArrayList<>();
            this.reset();
        }

        public void reset() {
            this.birdY = BIRD_START_Y;
            this.birdX = BIRD_DEFAULT_X;
            this.vy = BIRD_START_VY;
            this.score = 0;
            this.gameOver = false;
            this.pipes.clear();
        }

        public void flap() {
            this.vy = -5;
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
                int pipeLeft = pipe.x;
                int pipeRight = pipe.x + PIPE_WIDTH - 1;
                if (this.birdX >= pipeLeft && this.birdX <= pipeRight) {
                    if (this.birdY < pipe.gapStart || this.birdY > pipe.gapEnd) {
                        this.gameOver = true;
                    }
                    break;
                }
            }
        }

        private void updateScore() {
            for (Pipe pipe : this.pipes) {
                if (pipe.x == this.birdX - 1 && !pipe.scored) {
                    this.pipe.passScore();
                    this.score++;
                }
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

        private static class Pipe {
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

            public void passScore() {
                this.scored = true;
            }
        }
    }
}