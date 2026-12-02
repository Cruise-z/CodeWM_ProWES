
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
            if (gameOver) {
                return;
            }
            tickGravityMove();
            movePipes();
            checkCollision();
            if (!gameOver) {
                updateScore();
            }
        }

        private void tickGravityMove() {
            vy++;
            birdY += vy;
        }

        private void movePipes() {
            for (Pipe pipe : pipes) {
                pipe.x -= SPEED;
            }
            // Remove pipes that are offscreen
            pipes.removeIf(pipe -> pipe.x < -PIPE_WIDTH);
        }

        private void checkCollision() {
            for (Pipe pipe : pipes) {
                int x = pipe.x;
                int gapStart = pipe.gapStart;
                int gapEnd = pipe.gapEnd;
                int birdYTop = birdY;
                int birdYBottom = birdY + 1; // Assuming bird height is 1

                // Inclusive collision check for both pipe sides
                if ((birdYTop < gapStart || birdYBottom > gapEnd) && (x <= BIRD_X && BIRD_X < x + PIPE_WIDTH)) {
                    gameOver = true;
                }
            }
        }

        private void updateScore() {
            for (Pipe pipe : pipes) {
                int x = pipe.x;
                int gapStart = pipe.gapStart;
                int gapEnd = pipe.gapEnd;

                // BirdX is always 5, so check if the pipe's trailing edge equals birdX
                if (x == BIRD_X && birdY >= gapStart && birdY <= gapEnd) {
                    if (!pipe.scored) {
                        pipe.scored = true;
                        score++;
                    }
                }
            }
        }

        /**
         * Returns the fixed bird x coordinate.
         * @return the bird x coordinate
         */
        public int getBirdX() {
            return BIRD_X;
        }

        /**
         * Returns the current bird y position.
         * @return the bird y position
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
         * Returns true if a collision has occurred; false otherwise.
         * @return true if game over, false otherwise
         */
        public boolean isGameOver() {
            return gameOver;
        }

        /**
         * Adds a pipe with left-edge x and inclusive safe vertical gap [gapStart, gapEnd].
         * @param x the x-coordinate of the pipe's left edge
         * @param gapStart the start of the gap's y-coordinates
         * @param gapEnd the end of the gap's y-coordinates
         */
        public void addPipeAt(int x, int gapStart, int gapEnd) {
            pipes.add(new Pipe(x, gapStart, gapEnd));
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
     * Pipe class representing a pipe obstacle with its position, gap bounds, and scoring state.
     */
    public static class Pipe {
        int x;
        int gapStart;
        int gapEnd;
        boolean scored;

        /**
         * Constructs a Pipe with the specified position, gap bounds, and initializes scored flag to false.
         * @param x the x-coordinate of the pipe's left edge
         * @param gapStart the start of the gap's y-coordinates
         * @param gapEnd the end of the gap's y-coordinates
         */
        public Pipe(int x, int gapStart, int gapEnd) {
            this.x = x;
            this.gapStart = gapStart;
            this.gapEnd = gapEnd;
            this.scored = false;
        }
    }
}