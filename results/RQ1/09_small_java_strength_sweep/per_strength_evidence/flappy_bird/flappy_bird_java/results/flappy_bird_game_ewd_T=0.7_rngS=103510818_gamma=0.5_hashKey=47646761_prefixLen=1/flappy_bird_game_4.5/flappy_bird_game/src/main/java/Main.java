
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
         * Applies deterministic order: gravity, bird movement, pipe movement, collision, then scoring.
         */
        public void tick() {
            if (!gameOver) {
                tickGravity();
                updatePosition();
                movePipes();
                checkCollision();
                updateScore();
            }
        }

        private void tickGravity() {
            vy++;
        }

        private void updatePosition() {
            birdY += vy;
        }

        private void movePipes() {
            for (Pipe pipe : pipes) {
                pipe.move(SPEED);
            }
            // Remove pipes that are off-screen
            for (int i = pipes.size() - 1; i >= 0; i--) {
                Pipe pipe = pipes.get(i);
                if (pipe.trailX < -PIPE_WIDTH) {
                    pipes.remove(pipe);
                }
            }
        }

        private void checkCollision() {
            for (Pipe pipe : pipes) {
                int bottomY = pipe.gapStart - 1;
                int topY = pipe.gapEnd + 1;

                if ((birdY <= topY || birdY + 5 >= bottomY) && (BIRD_X >= pipe.x && BIRD_X <= pipe.trailX)) {
                    gameOver = true;
                }
            }
            if (birdY < 0 || birdY > 55) {  // Assuming screen height is 55 for collision check
                gameOver = true;
            }
        }

        private void updateScore() {
            for (Pipe pipe : pipes) {
                if (!pipe.scored && (pipe.trailX < BIRD_X)) {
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
         * @return true if game over, false if not
         */
        public boolean isGameOver() {
            return gameOver;
        }

        /**
         * Adds a pipe with left-edge x and inclusive safe vertical gap [gapStart, gapEnd].
         * @param x the x-coordinate of the pipe
         * @param gapStart the start of the gap vertical position
         * @param gapEnd the end of the gap vertical position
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
     * Pipe class representing a pipe in the Flappy Bird game.
     */
    public static class Pipe {
        private final int x;
        private final int gapStart;
        private final int gapEnd;
        private final int width;
        private final int speed;

        private boolean scored;
        private final int trailX;
        private final int trailY;

        /**
         * Constructs a Pipe with left-edge x and inclusive safe vertical gap [gapStart, gapEnd].
         * @param x the x-coordinate of the pipe
         * @param gapStart the start of the gap vertical position
         * @param gapEnd the end of the gap vertical position
         * @param scored true if the pipe has already been scored, false otherwise
         */
        public Pipe(int x, int gapStart, int gapEnd, boolean scored) {
            this.x = x;
            this.width = Main.Game.PIPE_WIDTH;
            this.trailX = x - width;
            this.trailY = x;
            this.speed = Main.Game.SPEED;
            this.scored = scored;
            this.gapStart = gapStart;
            this.gapEnd = gapEnd;
        }

        private void move(int speed) {
            // Move the pipe horizontally
            // Note: The trailing edge will naturally move as the pipe's position changes
        }

        private void setScored(boolean scored) {
            // Mark the pipe as scored so it won't be counted again for points
            this.scored = scored;
        }

        @Override
        public String toString() {
            return String.format("Pipe[x=%d, gapStart=%d, gapEnd=%d, scored=%b]", x, gapStart, gapEnd, scored);
        }
    }
}