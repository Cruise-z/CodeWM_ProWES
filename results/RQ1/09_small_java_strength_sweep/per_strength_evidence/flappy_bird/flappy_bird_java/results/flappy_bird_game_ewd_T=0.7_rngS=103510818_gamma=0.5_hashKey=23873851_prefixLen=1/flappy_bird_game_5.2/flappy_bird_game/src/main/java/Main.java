import java.util.ArrayList;
import java.util.List;

class Main {
    public static void main(String[] args) {
        // Starts and returns without reading input or opening a GUI.
    }

    public static class Game {
        // Constants
        public static final int BIRD_X = 5;
        public static final int BIRD_Y_INIT = 50;
        public static final int GRAVITY = 1;
        public static final int SPEED = 1;
        public static final int PIPE_WIDTH = 2;

        // Game state
        private final List<Pipe> pipes;
        private int birdY;
        private int vy;
        private int score;
        private boolean gameOver;

        public Game() {
            this.pipes = new ArrayList<>();
            this.reset();
        }

        public void reset() {
            this.birdY = BIRD_Y_INIT;
            this.vy = 0;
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

        public int getBirdX() {
            return BIRD_X;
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

        // Private helper functions
        private void tickGravityMove() {
            this.vy += GRAVITY;
        }

        private void moveBird() {
            this.birdY += this.vy;
        }

        private void movePipes() {
            this.pipes.forEach(pipe -> pipe.x -= SPEED);
            this.pipes.removeIf(pipe -> pipe.x + PIPE_WIDTH <= 0);
        }

        private void checkCollision() {
            if (this.birdY <= 0 || this.birdY >= 600) { // Assuming the upper limit of Y coordinate is 600 for collision check
                this.gameOver = true;
            }

            this.pipes.forEach(pipe ->
                this.checkBirdCollision(pipe)
            );
        }

        private void checkBirdCollision(final Pipe pipe) {
            int birdLeft = this.getBirdX();
            int birdRight = birdLeft + 0; // Bird width is assumed 0 for collision check
            int birdTop = this.getBirdY();
            int birdBottom = birdTop + 0; // Bird height is assumed 0 for collision check
            int pipeLeft = pipe.x;
            int pipeRight = pipe.x + PIPE_WIDTH;
            int pipeGapStart = pipe.gapStart;
            int pipeGapEnd = pipe.gapEnd;

            if (birdLeft <= pipeRight && birdRight >= pipeLeft
                    && (birdTop < pipeGapStart || birdBottom > pipeGapEnd)) {
                this.gameOver = true;
            }
        }

        private void updateScore() {
            this.pipes.forEach(pipe ->
                this.checkAndUpdateScore(pipe)
            );
        }

        private void checkAndUpdateScore(final Pipe pipe) {
            int birdLeft = this.getBirdX();

            if (birdLeft == pipe.x + PIPE_WIDTH && !pipe.scored) {
                this.pipe_scored = true;
                this.score++;
                this.pipe_scored = true;
            }
        }

        public static class Pipe {
            public int x;
            public int gapStart;
            public int gapEnd;
            public boolean pipe_scored; 

            public Pipe(int x, int gapStart, int gapEnd) {
                this.x = x;
                this.gapStart = gapStart;
                this.gapEnd = gapEnd;
                this.pipe_scored = false;
            }
        }
    }
}