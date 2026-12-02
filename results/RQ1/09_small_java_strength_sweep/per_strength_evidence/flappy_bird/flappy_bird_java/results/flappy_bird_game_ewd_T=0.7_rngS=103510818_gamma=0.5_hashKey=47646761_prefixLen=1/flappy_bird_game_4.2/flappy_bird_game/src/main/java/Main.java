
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
        game.tick();
        game.flap();
        game.tick();
        game.tick();
        System.out.println("Game Score: " + game.getScore()); // For demonstration purposes
    }

    /**
     * Game class representing the state and behavior of the Flappy Bird game.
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

        /**
         * Constructs a Game with a non-null, empty pipe collection and the documented initial fixture.
         */
        public Game() {
            reset();
        }

        /**
         * Resets to initial fixture: birdX=5, birdY=50, vy=0, score=0, gameOver=false; clears the pipes list.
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
         * Applies deterministic order: gravity (+1 to vy), bird movement (birdY += vy), pipe movement (each pipe x -= 1),
         * collision, then scoring if not gameOver.
         */
        public void tick() {
            if (gameOver) return;

            // Apply gravity
            vy++;
            // Move the bird
            birdY += vy;
            // Move the pipes
            for (Pipe pipe : pipes) {
                pipe.setX(pipe.getX() - SPEED);
            }
            // Check for collisions
            checkCollision();
            // Update score
            if (!gameOver) updateScore();
        }

        private void checkCollision() {
            for (Pipe pipe : pipes) {
                int pipeX = pipe.getX();
                int gapStart = pipe.getGapStart();
                int gapEnd = pipe.getGapEnd();

                // Check x overlap: pipeX <= BIRD_X <= pipeX + PIPE_WIDTH
                if (pipeX <= BIRD_X && BIRD_X <= pipeX + PIPE_WIDTH - 1) {
                    // Check y overlap: birdY outside [gapStart, gapEnd]
                    if (!(birdY >= gapStart && birdY <= gapEnd)) {
                        gameOver = true;
                        return;
                    }
                }
            }
        }

        private void updateScore() {
            for (Pipe pipe : pipes) {
                int pipeX = pipe.getX();

                // BirdX has just passed the trailing edge of the pipe
                if (pipeX < BIRD_X && !pipe.isScored()) {
                    score++;
                    pipe.setScored(true);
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
         * @return the bird Y position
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
         * Returns true if a collision has occurred, false otherwise.
         * @return true if the game is over, false otherwise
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
            pipes.add(new Pipe(x, gapStart, gapEnd, false));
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
     * Pipe class representing a pipe object in the Flappy Bird game.
     */
    public static class Pipe {
        private int x;
        private final int gapStart;
        private final int gapEnd;
        private boolean scored;

        /**
         * Constructs a Pipe with left-edge x and inclusive safe vertical gap [gapStart, gapEnd].
         * @param x the x-coordinate of the pipe's left edge
         * @param gapStart the start of the gap on the y-axis
         * @param gapEnd the end of the gap on the y-axis
         * @param scored flag indicating if the pipe has been scored
         */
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
         * Sets a new x-coordinate for the pipe.
         * @param x the new x-coordinate
         */
        public void setX(int x) {
            this.x = x;
        }

        /**
         * Returns the start of the gap on the y-axis.
         * @return the gap start
         */
        public int getGapStart() {
            return gapStart;
        }

        /**
         * Returns the end of the gap on the y-axis.
         * @return the gap end
         */
        public int getGapEnd() {
            return gapEnd;
        }

        /**
         * Returns the scored flag.
         * @return true if the pipe has been scored, false otherwise
         */
        public boolean isScored() {
            return scored;
        }

        /**
         * Marks the pipe as scored.
         * @param scored true to mark as scored, false to unmark
         */
        public void setScored(boolean scored) {
            this.scored = scored;
        }
    }
}