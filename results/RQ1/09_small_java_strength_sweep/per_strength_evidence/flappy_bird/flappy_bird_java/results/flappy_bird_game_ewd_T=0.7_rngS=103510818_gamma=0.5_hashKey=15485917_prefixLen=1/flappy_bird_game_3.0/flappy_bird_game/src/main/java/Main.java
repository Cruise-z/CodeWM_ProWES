import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        // Start the game and immediately return without further actions
        Game game = new Game();
    }

    public static class Game {
        public static final int BIRD_X = 5;
        public static final int PIPE_WIDTH = 2;
        public static final int SPEED = 1;
        public static final int GRAVITY = 1;

        private int birdY = 50;
        private int vy = 0;
        private int score = 0;
        private boolean gameOver = false;
        private final List<Pipe> pipes = new ArrayList<>();

        public Game() {
            // Initialize with empty pipes list, then reset to initial fixture
            pipes.clear();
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
            // Immediately sets vy=-5 for the next tick processing
            vy = -5;
        }

        public void tick() {
            if (!gameOver) {
                tickGravityMove();
                movePipes();
                checkCollision();
                updateScore();
            }
        }

        public int getBirdX() {
            // Fixed bird x coordinate
            return BIRD_X;
        }

        public int getBirdY() {
            // Current bird y position
            return birdY;
        }

        public int getVy() {
            // Current bird vertical velocity
            return vy;
        }

        public int getScore() {
            // Current score
            return score;
        }

        public boolean isGameOver() {
            // True if a collision has occurred
            return gameOver;
        }

        public void addPipeAt(int x, int gapStart, int gapEnd) {
            // Adds a pipe with left-edge x and inclusive safe vertical gap [gapStart, gapEnd]
            pipes.add(new Pipe(x, gapStart, gapEnd));
        }

        public int getPipeCount() {
            // Number of pipes in the collection
            return pipes.size();
        }

        private void tickGravityMove() {
            // Apply gravity
            vy += GRAVITY;
            // Move bird according to gravity
            birdY += vy;
        }

        private void movePipes() {
            // Move pipes to the left
            for (Pipe pipe : pipes) {
                pipe.x -= SPEED;
            }
        }

        private void checkCollision() {
            // Check if bird collides with pipes
            for (Pipe pipe : pipes) {
                int birdX = BIRD_X;
                int birdWidth = 1;
                int birdHeight = 1;
                int pipeLeft = pipe.x;
                int pipeRight = pipe.x + PIPE_WIDTH - 1;
                int gapStart = pipe.gapStart;
                int gapEnd = pipe.gapEnd;

                boolean horizontalOverlap = (birdX >= pipeLeft && birdX <= pipeRight) || (birdX + birdWidth - 1 >= pipeLeft && birdX + birdWidth - 1 <= pipeRight);
                boolean verticalOutsideGap = birdY < gapStart || birdY > gapEnd;

                if (horizontalOverlap && verticalOutsideGap) {
                    gameOver = true;
                }
            }
        }

        private void updateScore() {
            // Increment score if a pipe's trailing edge crosses the bird's x coordinate
            for (Pipe pipe : pipes) {
                int trailingEdge = pipe.x + PIPE_WIDTH - 1;
                int birdX = BIRD_X;

                if (!pipe.scored && trailingEdge == birdX) {
                    score++;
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