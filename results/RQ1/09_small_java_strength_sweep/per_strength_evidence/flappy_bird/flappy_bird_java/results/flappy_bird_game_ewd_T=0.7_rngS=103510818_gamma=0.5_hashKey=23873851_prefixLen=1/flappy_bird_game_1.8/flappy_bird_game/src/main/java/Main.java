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
        private static final int PIPE_WIDTH = 2;
        private static final int SPEED = 1;

        public Game() {
            this.pipes = new ArrayList<>();
            this.reset();
        }

        public void reset() {
            this.birdX = 5;
            this.birdY = 50;
            this.vy = 0;
            this.score = 0;
            this.gameOver = false;
            this.pipes.clear();
        }

        public void flap() {
            this.vy = -5;
        }

        public void tick() {
            this.tickGravityMove();
            this.moveBird();
            this.movePipes();
            this.checkCollision();
            this.updateScore();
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
            this.vy += 1;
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
            if (this.gameOver) {
                return;
            }

            for (Pipe pipe : this.pipes) {
                int pipeLeft = pipe.x;
                int pipeRight = pipe.x + PIPE_WIDTH;
                int pipeTop = pipe.gapEnd;
                int pipeBottom = pipe.gapStart;

                if (this.birdX >= pipeLeft && this.birdX <= pipeRight) {
                    if (this.birdY < pipeBottom || this.birdY > pipeTop) {
                        this.gameOver = true;
                    }
                }
            }
        }

        private void updateScore() {
            if (this.gameOver) {
                return;
            }

            for (Pipe pipe : this.pipes) {
                int pipeTrailingEdge = pipe.x + PIPE_WIDTH;
                if (pipeTrailingEdge == this.birdX && !pipe.scored) {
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