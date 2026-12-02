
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

                if (BIRD_X == pipeXLeft || BIRD_X == pipeXRight) { // Inclusive overlap on x-axis
                    if (!(birdY >= gapStart && birdY <= gapEnd)) {   // Outside gap on y-axis
                        gameOver = true;
                        return;
                    }
                }
            }
        }

        private void updateScore() {
            for (Pipe pipe : pipes) {
                int trailX = pipe.getX(); // Left edge since we decrement pipe positions
                if (!pipe.isScored() && trailX < BIRD_X) {
                    score++;
                    pipe.setScored(true);   // Mark the pipe as scored so it won't be counted again
                }
            }
        }

        /**
         * Returns the fixed bird x coordinate.
         * @return the bird X coordinate
         */
        public int getBirdX() {
            return BIRD_X;
        }

        /**
         * Returns the current bird y position.
         * @return the bird Y coordinate
         */
        public int getBirdY() {
            return birdY;
        }

        /**
         * Returns the current bird vertical velocity.
         * @return the bird vertical velocity
         */
        public int getVy() {
            return vy;
        }

        /**
         * Returns the current score.
         * @return the current score
         */
        public int getScore() {
            return score;
        }

        /**
         * Returns true if a collision has occurred.
         * @return true if game is over, false otherwise
         */
        public boolean isGameOver() {
            return gameOver;
        }

        /**
         * Adds a pipe with left-edge x and inclusive safe vertical gap [gapStart, gapEnd].
         * @param x the x-coordinate of the pipe's left edge
         * @param gapStart the start of the gap on the y-axis
         * @param gapEnd the end of the gap on the y-axis
         */
        public void addPipeAt(int x, int gapStart, int gapEnd) {
            Pipes.add(new Pipe(x, gapStart, gapEnd, false));
        }

        /**
         * Returns the current number of pipes in the collection.
         * @return the number of pipes
         */
        public int getPipeCount() {
            return pipes.size();
        }
    }

    /**
     * Pipe represents a pipe structure in the Flappy Bird game.
     */
    public static class Pipe {
        private int x;
        private final int gapStart;
        private final int gapEnd;
        private boolean scored;

        public Pipe(int x, int gapStart, int gapEnd, boolean scored) {
            this.x = x;
            this.gapStart = gapStart;
            this.gapEnd = gapEnd;
            this.scored = scored;
        }

        /**
         * Returns the x-coordinate of the pipe's left edge.
         * @return the x-coordinate
         */
        public int getX() {
            return x;
        }

        /**
         * Returns the start of the gap on the y-axis.
         * @return the start of the gap
         */
        public int getGapStart() {
            return gapStart;
        }

        /**
         * Returns the end of the gap on the y-axis.
         * @return the end of the gap
         */
        public int getGapEnd() {
            return gapEnd;
        }

        /**
         * Returns true if this pipe has already contributed to the score.
         * @return true if scored, false otherwise
         */
        public boolean isScored() {
            return scored;
        }

        /**
         * Marks this pipe as scored.
         * @param scored true to mark as scored, false to unmark
         */
        public void setScored(boolean scored) {
            this.scored = scored;
        }

        /**
         * Sets the x-coordinate of the pipe's left edge.
         * @param x the new x-coordinate
         */
        public void setX(int x) {
            this.x = x;
        }
    }
}