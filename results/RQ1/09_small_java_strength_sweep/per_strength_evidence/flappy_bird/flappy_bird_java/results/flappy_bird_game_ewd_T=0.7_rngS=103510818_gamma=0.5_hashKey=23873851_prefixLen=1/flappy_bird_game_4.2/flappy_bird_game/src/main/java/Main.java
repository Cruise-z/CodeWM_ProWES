import java.util.ArrayList;
import java.util.List;

class Main {
    public static void main(String[] args) {
        // Starts and returns without reading input or opening a GUI.
    }

    public static class Game {
        // Constants
        private static final int BIRD_X = 5;
        private static final int INITIAL_BIRD_Y = 50;
        private static final int INITIAL_VY = 0;
        private static final int GRAVITY = 1;
        private static final int PIPE_WIDTH = 2;
        private static final int SPEED = 1;

        // State variables
        private int birdY;
        private int vy;
        private int score;
        private boolean gameOver;
        private final List<Pipe> pipes;

        public Game() {
            this.pipes = new ArrayList<>();
            reset();
        }

        public void reset() {
            this.birdY = INITIAL_BIRD_Y;
            this.vy = INITIAL_VY;
            this.score = 0;
            this.gameOver = false;
            this.pipes.clear();
        }

        public void flap() {
            this.vy = -5;
        }

        public void tick() {
            if (gameOver) {
                return;
            }

            tickGravityMove();
            moveBird();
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

        // Private helper methods
        private void tickGravityMove() {
            this.vy += GRAVITY;
        }

        private void moveBird() {
            this.birdY += this.vy;
        }

        private void movePipes() {
            this.pipes.forEach(pipe -> pipe.x -= SPEED);
            this.pipes.removeIf(pipe -> pipe.x < -PIPE_WIDTH); // Remove pipes off-screen
        }

        private void checkCollision() {
            if (gameOver) {
                return;
            }

            int birdLeft = getBirdX();
            int birdRight = birdLeft + 0; // Bird width is assumed to be 0 for simplicity in this model
            int birdTop = getBirdY();
            int birdBottom = birdTop + 0; // Bird height is assumed to be 0 for simplicity in this model

            for (Pipe pipe : pipes) {
                int pipeLeft = pipe.x;
                int pipeRight = pipe.x + PIPE_WIDTH;
                int pipeGapStart = pipe.gapStart;
                int pipeGapEnd = pipe.gapEnd;

                if (birdLeft <= pipeRight && birdRight >= pipeLeft) { // Check horizontal collision
                    if (birdTop <= pipeGapStart || birdBottom >= pipeGapEnd) { // Check vertical collision outside the gap
                        this.gameOver = true;
                    }
                }
            }
        }

        private void updateScore() {
            int birdLeft = getBirdX();

            for (Pipe pipe : pipes) {
                int pipeRight = pipe.x + PIPE_WIDTH;

                if (birdLeft == pipeRight && !pipe.scored) {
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