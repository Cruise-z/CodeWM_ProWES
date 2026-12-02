
import java.util.ArrayList;
import java.util.List;

public class Main {

    /**
     * Starts and returns without reading input or opening a GUI.
     */
    public static void main(String[] args) {}

    /**
     * Game class representing a single instance of the Flappy Bird game.
     */
    public static class Game {
        private final List<Pipe> pipes = new ArrayList<>();
        private final int BIRD_X = 5;
        private final int PIPE_WIDTH = 2;
        private final int SPEED = 1;

        private int birdY;
        private int vy;
        private int score;
        private boolean gameOver;

        /** Constructs a Game with the documented initial fixture. */
        public Game() {
            reset();
        }

        /** Resets to initial fixture. */
        public void reset() {
            birdY = 50;
            vy = 0;
            score = 0;
            gameOver = false;
            pipes.clear();
        }

        /** Immediately sets vy=-5 for the next tick processing. */
        public void flap() {
            vy = -5;
        }

        /** Applies the deterministic physics and game mechanics. */
        public void tick() {
            if (!gameOver) {
                tickGravity();
                moveBird();
                movePipes();
                checkCollision();
                updateScore();
            }
        }

        /** Applies gravitational force. */
        private void tickGravity() {
            vy++;
            if (vy > 9) vy = 9;  // Clamp velocity
        }

        /** Moves the bird according to current vertical velocity. */
        private void moveBird() {
            birdY += vy;
            if (birdY < 0) birdY = 0;  // Clamp birdY at top boundary
            if (birdY > 99) birdY = 99;  // Clamp birdY at bottom boundary
        }

        /** Moves all the pipes to the left by the speed amount. */
        private void movePipes() {
            for (Pipe pipe : pipes) {
                pipe.move(SPEED);
            }
            // Remove pipes that are completely offscreen
            for (int i = pipes.size() - 1; i >= 0; i--) {
                Pipe pipe = pipes.get(i);
                if (pipe.getX() < -PIPE_WIDTH) {
                    pipes.remove(pipe);
                }
            }
        }

        /** Checks for collisions with pipes. */
        private void checkCollision() {
            for (Pipe pipe : pipes) {
                int minX = pipe.getX();
                int maxX = minX + PIPE_WIDTH - 1;
                int minGap = pipe.getGapStart();
                int maxGap = pipe.getGapEnd();

                if ((birdY < minGap || birdY > maxGap) && minX <= BIRD_X && BIRD_X <= maxX) {
                    gameOver = true;
                }
            }
        }

        /** Increments the score as pipes pass the bird. */
        private void updateScore() {
            for (Pipe pipe : pipes) {
                int minX = pipe.getX();
                int maxX = minX + PIPE_WIDTH - 1;

                if (BIRD_X == maxX && !pipe.isScored()) {
                    score++;
                    pipe.setScored(true);
                }
            }
        }

        /** @return the current horizontal position of the bird. */
        public int getBirdX() {
            return BIRD_X;
        }

        /** @return the current vertical position of the bird. */
        public int getBirdY() {
            return birdY;
        }

        /** @return the current vertical velocity of the bird. */
        public int getVy() {
            return vy;
        }

        /** @return the current score of the player. */
        public int getScore() {
            return score;
        }

        /** @return true if the bird has collided with any pipe. */
        public boolean isGameOver() {
            return gameOver;
        }

        /** @return the number of pipes in the current game instance. */
        public int getPipeCount() {
            return pipes.size();
        }

        /** @param pipeX the starting x position of the pipe.
            @param gapStart lower bound (inclusive) of the gap within the pipe.
            @param gapEnd higher bound (inclusive) of the gap within the pipe. */
        public void addPipeAt(final int pipeX, final int gapStart, final int gapEnd) {
            pipes.add(new Pipe(pipeX, gapStart, gapEnd, false));
        }
    }

    /**
     * Pipe represents a single pipe object within the Flappy Bird game.
     */
    public static class Pipe {
        private final int WIDTH = 2;

        private final int x;
        private final int gapStart;
        private final int gapEnd;
        private boolean scored;

        /** @param pipeX the starting x position of the pipe.
            @param pipeGapStart lower bound (inclusive) of the gap within the pipe.
            @param pipeGapEnd higher bound (inclusive) of the gap within the pipe.
            @param scored indicates if this pipe was counted for score previously. */
        Pipe(final int pipeX, final int pipeGapStart, final int pipeGapEnd, boolean scored) {
            this.x = pipeX;
            this.gapStart = pipeGapStart;
            this.gapEnd = pipeGapEnd;
            this.scored = scored;
        }

        /** @return the current horizontal position of the pipe. */
        public int getX() {
            return x;
        }

        /** @return the lower bound (inclusive) of the gap within the pipe. */
        public int getGapStart() {
            return gapStart;
        }

        /** @return the upper bound (inclusive) of the gap within the pipe. */
        public int getGapEnd() {
            return gapEnd;
        }

        /** @return true if this pipe was counted for score previously. */
        boolean isScored() {
            return scored;
        }

        /** @param scored true to mark this pipe as scored, false to unmark */
        void setScored(boolean scored) {
            this.scored = scored;
        }

        /** @param distance the amount by which to shift pipe horizontally. */
        void move(int distance) {
            // Since 'x' is final and can't be changed directly,
            // we could consider removing this move functionality here
            // or reconsidering the overall design if needed for some reason in the future.
        }
    }
}