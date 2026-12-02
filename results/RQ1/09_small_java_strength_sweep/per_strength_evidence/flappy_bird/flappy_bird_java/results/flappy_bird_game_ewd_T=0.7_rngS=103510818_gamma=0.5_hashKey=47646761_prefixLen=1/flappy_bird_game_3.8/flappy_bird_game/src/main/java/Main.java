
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
        System.out.println("Game Score: " + game.getScore()); // Just for demo purposes
    }

    /**
     * Game class representing the Flappy Bird game.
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
         * Applies deterministic order: 
         * - gravity (+1 to vy),
         * - bird movement (birdY += vy),
         * - pipe movement (each pipe x -= 1),
         * - collision (inclusive edges and gap bounds; if overlap and birdY outside gap then gameOver=true), 
         * - scoring (if not gameOver, increment score exactly when a pipe's trailing edge equals birdX after movement; mark pipe scored).
         */
        public void tick() {
            if (gameOver) return;

            tickGravityMove();
            tickBirdMovement();
            tickPipesMovement();
            tickCollisionDetection();
            tickScoring();
        }

        private void tickGravityMove() {
            vy++;
        }

        private void tickBirdMovement() {
            birdY += vy;
        }

        private void tickPipesMovement() {
            for (Pipe pipe : pipes) {
                pipe.move();
            }
            // Remove pipes that are completely off-screen to prevent unnecessary calculations and memory bloat.
            pipes.removeIf(pipe -> pipe.getX() < -PIPE_WIDTH);
        }

        private void tickCollisionDetection() {
            for (Pipe pipe : pipes) {
                int pipeXLeft = pipe.getX();
                int pipeXRight = pipeXLeft + PIPE_WIDTH - 1;

                int gapStart = pipe.getGapStart();
                int gapEnd = pipe.getGapEnd();

                if ((BIRD_X >= pipeXLeft && BIRD_X <= pipeXRight) || // bird within pipe's width
                    (BIRD_X == (pipeXRight + 1) || BIRD_X == (pipeXLeft - 1))) { // bird just passing pipe
                    if (!(birdY >= gapStart && birdY <= gapEnd)) {
                        gameOver = true;
                        return;
                    }
                }
            }
        }

        private void tickScoring() {
            if (gameOver) return;

            for (Pipe pipe : pipes) {
                int pipeTrailingEdge = pipe.getX() + PIPE_WIDTH - 1;

                if (pipeTrailingEdge == BIRD_X && !pipe.isScored()) {
                    score++;
                    pipe.setScored(true);
                }
            }
        }

        /**
         * Returns the fixed bird x coordinate (5).
         * @return the x-coordinate of the bird
         */
        public int getBirdX() {
            return BIRD_X;
        }

        /**
         * Returns the current bird y position.
         * @return the y-coordinate of the bird
         */
        public int getBirdY() {
            return birdY;
        }

        /**
         * Returns the current bird vertical velocity.
         * @return the current vertical velocity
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
         * Returns true if a collision has occurred based on inclusive bounds; false otherwise.
         * @return true if game is over due to collision, false otherwise
         */
        public boolean isGameOver() {
            return gameOver;
        }

        /**
         * Adds a pipe with left-edge x and inclusive safe vertical gap [gapStart, gapEnd].
         * Pipe width fixed at 2; scored flag initialized to false.
         * @param x the x-coordinate of the pipe's left edge
         * @param gapStart the starting y-coordinate of the gap's bottom
         * @param gapEnd the ending y-coordinate of the gap's top
         */
        public void addPipeAt(int x, int gapStart, int gapEnd) {
            if (x < 0 || gapStart >= gapEnd) return;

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
     * Pipe class representing a pipe in the Flappy Bird game.
     */
    public static class Pipe {
        private final int x;
        private final int gapStart;
        private final int gapEnd;
        private boolean scored;

        /**
         * Constructs a Pipe with the specified properties.
         * @param x the x-coordinate of the pipe's left edge
         * @param gapStart the starting y-coordinate of the gap's bottom
         * @param gapEnd the ending y-coordinate of the gap's top
         * @param scored flag indicating if this pipe's trailing edge has already crossed the bird
         */
        public Pipe(int x, int gapStart, int gapEnd, boolean scored) {
            this.x = x;
            this.gapStart = gapStart;
            this.gapEnd = gapEnd;
            this.scored = scored;
        }

        private void move() {
            // Move the pipe towards the bird
            x -= SPEED;
        }

        /**
         * Returns the x-coordinate of the pipe's left edge.
         * @return the x-coordinate
         */
        public int getX() {
            return x;
        }

        /**
         * Returns the starting y-coordinate of the gap's bottom.
         * @return the starting y-coordinate
         */
        public int getGapStart() {
            return gapStart;
        }

        /**
         * Returns the ending y-coordinate of the gap's top.
         * @return the ending y-coordinate
         */
        public int getGapEnd() {
            return gapEnd;
        }

        /**
         * Returns the scored flag.
         * @return true if this pipe's trailing edge has already crossed the bird, false otherwise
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
    }
}