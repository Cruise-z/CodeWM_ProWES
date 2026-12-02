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
            this.reset();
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
            this.tickGravityMove();
            this.movePipes();
            this.checkCollision();
            if (!this.gameOver) {
                this.updateScore();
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
            Pipe pipe = new Pipe(x, gapStart, gapEnd);
            this.pipes.add(pipe);
        }

        public int getPipeCount() {
            return pipes.size();
        }

        private void tickGravityMove() {
            this.vy += 1;
            this.birdY += this.vy;
        }

        private void movePipes() {
            for (Pipe pipe : this.pipes) {
                pipe.x -= SPEED;
            }
        }

        private void checkCollision() {
            int birdX = this.getBirdX();
            int birdY = this.getBirdY();

            for (Pipe pipe : this.pipes) {
                int pipeLeft = pipe.x;
                int pipeRight = pipe.x + PIPE_WIDTH - 1;
                int pipeGapStart = pipe.gapStart;
                int pipeGapEnd = pipe.gapEnd;

                if (birdX >= pipeLeft && birdX <= pipeRight &&
                    (birdY < pipeGapStart || birdY > pipeGapEnd)) {
                    this.gameOver = true;
                    break;
                }
            }
        }

        private void updateScore() {
            int birdX = this.getBirdX();

            for (Pipe pipe : this.pipes) {
                int pipeRight = pipe.x + PIPE_WIDTH - 1;
                if (birdX == pipeRight && !pipe.scored) {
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