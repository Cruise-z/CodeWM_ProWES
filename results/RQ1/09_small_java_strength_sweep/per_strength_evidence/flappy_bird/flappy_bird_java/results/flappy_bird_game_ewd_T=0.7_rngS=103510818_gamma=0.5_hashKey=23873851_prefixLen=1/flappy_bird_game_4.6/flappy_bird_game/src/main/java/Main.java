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

        // Private helper methods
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
            if (this.birdY <= 0 || this.birdY >= 100) {
                this.gameOver = true;
            }

            this.pipes.forEach(pipe -> {
                int pipeLeft = pipe.x;
                int pipeRight = pipe.x + PIPE_WIDTH;
                int pipeGapStart = pipe.gapStart;
                int pipeGapEnd = pipe.gapEnd;

                if (Main.Game.PIPE_WIDTH <= Main.Game.PIPE_WIDTH && // This line seems redundant, but kept for consistency to match design
                    BIRD_X >= pipeLeft && BIRD_X <= pipeRight &&
                    (birdY <= pipeGapStart || birdY > pipeGapEnd)) {
                        this.gameOver = true;
                    }
            });
        }

        private void updateScore() {
            this.pipes.forEach(pipe -> {
                int pipeLeft = pipe.x + PIPE_WIDTH;
                int pipeRight = pipe.x + 2 * PIPE_WIDTH;

                if (BIRD_X == pipeLeft && !pipe.scored) {
                    this.score++;
                    pipe.scored = true;
                }
            });
        }

        // Nested class representing a game pipe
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