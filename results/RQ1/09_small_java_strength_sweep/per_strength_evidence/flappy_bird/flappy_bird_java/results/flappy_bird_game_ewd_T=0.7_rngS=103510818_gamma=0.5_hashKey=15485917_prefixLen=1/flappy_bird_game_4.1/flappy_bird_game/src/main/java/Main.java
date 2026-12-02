import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        // Start the game and immediately return without further actions or I/O
        Game game = new Game();
    }

    public static class Game {
        private int birdX = 5;
        private int birdY = 50;
        private int vy = 0;
        private int score = 0;
        private boolean gameOver = false;
        private final List<Pipe> pipes = new ArrayList<>();
        private static final int PIPE_WIDTH = 2;
        private static final int SPEED = 1;

        public Game() {
            // Initialize with empty pipes list, and reset initial states
            reset();
        }

        public void reset() {
            birdX = 5;
            birdY = 50;
            vy = 0;
            score = 0;
            gameOver = false;
            pipes.clear();
        }

        public void flap() {
            // Immediately sets vy to -5 for the next tick
            vy = -5;
        }

        public void tick() {
            if (!gameOver) {
                tickGravityMove();
                moveBird();
                movePipes();
                checkCollision();
                updateScore();
            }
        }

        private void tickGravityMove() {
            // Apply gravity
            vy++;
        }

        private void moveBird() {
            // Move the bird according to vertical velocity
            birdY += vy;
        }

        private void movePipes() {
            // Move pipes to the left
            for (Pipe pipe : pipes) {
                pipe.x -= SPEED;
            }
        }

        private void checkCollision() {
            // Check for collision with pipes
            for (Pipe pipe : pipes) {
                int leftBoundPipe = pipe.x;
                int rightBoundPipe = pipe.x + PIPE_WIDTH;

                boolean horizontalOverlap = (birdX >= leftBoundPipe && birdX <= rightBoundPipe);
                boolean verticalOutsideSafeGap = (birdY < pipe.gapStart || birdY > pipe.gapEnd);

                if (horizontalOverlap && verticalOutsideSafeGap) {
                    gameOver = true;
                    return;
                }
            }
        }

        private void updateScore() {
            // Check if a pipe's trailing edge has passed the bird and has not been scored yet
            for (Pipe pipe : pipes) {
                int trailingEdgePipe = pipe.x + PIPE_WIDTH;

                if (!pipe.scored && trailingEdgePipe <= birdX) {
                    score++;
                    pipe.scored = true;
                }
            }
        }

        public int getBirdX() {
            // Return fixed bird X coordinate
            return birdX;
        }

        public int getBirdY() {
            // Return bird's Y coordinate
            return birdY;
        }

        public int getVy() {
            // Return bird's vertical velocity
            return vy;
        }

        public int getScore() {
            // Return current score
            return score;
        }

        public boolean isGameOver() {
            // Return true if a collision occurred
            return gameOver;
        }

        public void addPipeAt(int x, int gapStart, int gapEnd) {
            // Adds a pipe at a specified x position with a defined safe gap range
            Pipe newPipe = new Pipe(x, gapStart, gapEnd, false);
            pipes.add(newPipe);
        }

        public int getPipeCount() {
            // Return number of pipes currently in the game
            return pipes.size();
        }

        public static class Pipe {
            public int x;
            public int gapStart;
            public int gapEnd;
            public boolean scored;

            Pipe(int x, int gapStart, int gapEnd, boolean scored) {
                this.x = x;
                this.gapStart = gapStart;
                this.gapEnd = gapEnd;
                this.scored = scored;
            }
        }
    }
}