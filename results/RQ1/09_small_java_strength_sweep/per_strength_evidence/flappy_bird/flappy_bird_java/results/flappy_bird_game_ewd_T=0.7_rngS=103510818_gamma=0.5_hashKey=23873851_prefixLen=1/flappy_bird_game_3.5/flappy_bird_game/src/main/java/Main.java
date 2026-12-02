import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        // Start and return without reading input or opening a GUI.
    }

    public static class Game {
        private final List<Pipe> pipes;
        private final int BIRD_X;
        private final int PIPE_WIDTH;
        private final int SPEED;
        private int birdY;
        private int vy;
        private int score;
        private boolean gameOver;

        public Game() {
            this.pipes = new ArrayList<>();
            this.BIRD_X = 5;
            this.PIPE_WIDTH = 2;
            this.SPEED = 1;
            reset();
        }

        public void reset() {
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
            tickGravityMove();
            movePipes();
            checkCollision();
            if (!gameOver) {
                updateScore();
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
            this.pipes.add(new Pipe(x, gapStart, gapEnd));
        }

        public int getPipeCount() {
            return pipes.size();
        }

        private void tickGravityMove() {
            this.vy += 1;
            this.birdY += this.vy;
        }

        private void movePipes() {
            for (Pipe pipe : pipes) {
                pipe.x -= SPEED;
            }
        }

        private void checkCollision() {
            for (Pipe pipe : pipes) {
                int pipeLeft = pipe.x;
                int pipeRight = pipe.x + PIPE_WIDTH - 1;
                int pipeTop = pipe.gapEnd;
                int pipeBottom = pipe.gapStart;

                if (BIRD_X == pipeLeft || BIRD_X == pipeRight) {
                    if (birdY > pipeTop || birdY < pipeBottom) {
                        this.gameOver = true;
                    }
                }
            }
        }

        private void updateScore() {
            for (Pipe pipe : pipes) {
                int pipeRightEdge = pipe.x + PIPE_WIDTH - 1;
                if (pipeRightEdge == BIRD_X && !pipe.scored) {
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