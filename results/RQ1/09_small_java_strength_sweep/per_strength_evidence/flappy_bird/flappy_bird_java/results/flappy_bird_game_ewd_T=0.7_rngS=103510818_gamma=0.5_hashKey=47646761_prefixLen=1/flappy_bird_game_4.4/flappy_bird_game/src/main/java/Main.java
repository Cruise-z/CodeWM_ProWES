
import java.util.ArrayList;
import java.util.List;

public class Main {

    /**
     * Starts and returns without reading input or opening a GUI.
     */
    public static void main(String[] args) {
        Game game = new Game();
        // Simple demo: add a pipe and tick
        game.addPipeAt(6, 0, 10);
        game.flap();
        game.tick();
        System.out.println(game.getBirdY());
    }

    /**
     * Game class representing the Flappy Bird game core.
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

        public Game() {
            reset();
        }

        /**
         * Resets to initial fixture:
         * birdX=5, birdY=50, vy=0, score=0, gameOver=false; clears the pipes list.
         */
        public void reset() {
            birdY = 50;
            vy = 0;
            score = 0;
            gameOver = false;
            pipes.clear();
        }

        /**
         * Immediately sets vy=-5 for the next tick processing.
         */
        public void flap() {
            vy = -5;
        }

        /**
         * Applies deterministic order: gravity (+1 to vy), bird movement (birdY += vy),
         * pipe movement (each pipe x -= 1), collision, then scoring if not gameOver.
         */
        public void tick() {
            if (!gameOver) {
                tickGravity();
                updateBirdPosition();
                updatePipePosition();
                checkCollision();
                updateScore();
            }
        }

        private void tickGravity() {
            vy++;
        }

        private void updateBirdPosition() {
            birdY += vy;
        }

        private void updatePipePosition() {
            for (Pipe pipe : pipes) {
                pipe.setX(pipe.getX() - SPEED);
            }
            // Remove pipes that are completely offscreen
            pipes.removeIf(pipe -> pipe.getX() < -PIPE_WIDTH);
        }

        private void checkCollision() {
            for (Pipe pipe : pipes) {
                int pipeXLeft = pipe.getX();
                int pipeXRight = pipeXLeft + PIPE_WIDTH - 1;

                int gapStart = pipe.getGapStart();
                int gapEnd = pipe.getGapEnd();

                int birdYTop = birdY;
                int birdYBottom = birdY + 1; // Assuming bird height is 1

                // Inclusive collision check
                if ((birdYTop < gapStart || birdYBottom > gapEnd) && (BIRD_X <= pipeXRight && BIRD_X >= pipeXLeft)) {
                    gameOver = true;
                }
            }
        }

        private void updateScore() {
            for (Pipe pipe : pipes) {
                int pipeXLeft = pipe.getX();
                int pipeXRight = pipeXLeft + PIPE_WIDTH - 1;

                if (BIRD_X == pipeXRight && !pipe.isScored()) {
                    score++;
                    pipe.setScored(true);
                }
            }
        }

        /**
         * Returns the fixed bird x coordinate (5).
         */
        public int getBirdX() {
            return BIRD_X;
        }

        /**
         * Returns the current bird y position.
         */
        public int getBirdY() {
            return birdY;
        }

        /**
         * Returns the current bird vertical velocity.
         */
        public int getVy() {
            return vy;
        }

        /**
         * Returns the current score.
         */
        public int getScore() {
            return score;
        }

        /**
         * Returns true if a collision has occurred, false otherwise.
         */
        public boolean isGameOver() {
            return gameOver;
        }

        /**
         * Adds a pipe with left-edge x and inclusive safe vertical gap [gapStart, gapEnd].
         * Pipe width fixed at 2 and scored flag initialized to false.
         */
        public void addPipeAt(int x, int gapStart, int gapEnd) {
            pipes.add(new Pipe(x, gapStart, gapEnd));
        }

        /**
         * Returns the current number of pipes in the collection.
         */
        public int getPipeCount() {
            return pipes.size();
        }
    }

    /**
     * Pipe class representing a pipe with left-edge, inclusive safe vertical gap [gapStart, gapEnd].
     */
    public static class Pipe {
        private final int x;
        private final int gapStart;
        private final int gapEnd;
        private boolean scored;

        public Pipe(int x, int gapStart, int gapEnd) {
            this.x = x;
            this.gapStart = gapStart;
            this.gapEnd = gapEnd;
            this.scored = false;
        }

        /**
         * Returns the x-coordinate of the pipe's left edge.
         */
        public int getX() {
            return x;
        }

        /**
         * Returns the gapStart of the pipe.
         */
        public int getGapStart() {
            return gapStart;
        }

        /**
         * Returns the gapEnd of the pipe.
         */
        public int getGapEnd() {
            return gapEnd;
        }

        /**
         * Returns the scored flag of the pipe.
         */
        public boolean isScored() {
            return scored;
        }

        /**
         * Marks the pipe as scored.
         */
        public void setScored(boolean scored) {
            this.scored = scored;
        }
    }
}