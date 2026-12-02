
import java.util.ArrayList;
import java.util.List;

public class Main {

    /**
     * Starts and returns without reading input or opening a GUI.
     */
    public static void main(String[] args) {
        Game game = new Game();
        game.reset();
        game.flap();
        game.tick();
        game.addPipeAt(6, 0, 10);
        game.tick();
        System.out.println(game.isGameOver()); // For demonstration purposes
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
            this.birdY = 50;
            this.vy = 0;
            this.score = 0;
            this.gameOver = false;
            this.pipes.clear();
        }

        /**
         * Immediately sets vy=-5 for the next tick processing.
         */
        public void flap() {
            this.vy = -5;
        }

        /**
         * Applies deterministic order: gravity, bird movement, pipe movement, collision, then scoring.
         */
        public void tick() {
            if (isGameOver()) {
                return;
            }
            tickGravityMove();
            moveBird();
            movePipes();
            checkCollision();
            if (!isGameOver()) {
                updateScore();
            }
        }

        private void tickGravityMove() {
            vy++;
        }

        private void moveBird() {
            birdY += vy;
        }

        private void movePipes() {
            for (Pipe pipe : pipes) {
                pipe.move();
            }
            // Remove pipes out of the screen (optional optimization)
            // pipes.removeIf(pipe -> pipe.getX() < -PIPE_WIDTH);
        }

        private void checkCollision() {
            for (Pipe pipe : pipes) {
                int pipeXRight = pipe.getX() + PIPE_WIDTH - 1;
                int gapStart = pipe.getGapStart();
                int gapEnd = pipe.getGapEnd();
                
                if ((BIRD_X == pipeXRight || BIRD_X == (pipegetX() + 1)) && (birdY < gapStart || birdY > gapEnd)) {
                    gameOver = true;
                }
            }
        }

        private void updateScore() {
            for (Pipe pipe : pipes) {
                int pipeXRight = pipe.getX() + PIPE_WIDTH - 1;
                int gapStart = pipe.getGapStart();
                int gapEnd = pipe.getGapEnd();

                if (BIRD_X == (pipe.getX() + 1) && birdY >= gapStart && birdY <= gapEnd) {
                    score++;
                    pipe.setScored(true);
                }
            }
        }

        /**
         * Returns the fixed bird x coordinate (5).
         * 
         * @return the bird X coordinate
         */
        public int getBirdX() {
            return BIRD_X;
        }

        /**
         * Returns the current bird y position.
         * 
         * @return the bird Y coordinate
         */
        public int getBirdY() {
            return birdY;
        }

        /**
         * Returns the current bird vertical velocity.
         * 
         * @return the bird vertical velocity
         */
        public int getVy() {
            return vy;
        }

        /**
         * Returns the current score.
         * 
         * @return the current score
         */
        public int getScore() {
            return score;
        }

        /**
         * Returns true if a collision has occurred, false otherwise.
         * 
         * @return true if game is over, false otherwise
         */
        public boolean isGameOver() {
            return gameOver;
        }

        /**
         * Adds a pipe with left-edge x and inclusive safe vertical gap [gapStart, gapEnd].
         * 
         * @param x the x-coordinate of the pipe
         * @param gapStart the start of the gap on the y-axis
         * @param gapEnd the end of the gap on the y-axis
         */
        public void addPipeAt(int x, int gapStart, int gapEnd) {
            Pipes.add(new Pipe(x, gapStart, gapEnd));
        }

        /**
         * Returns the current number of pipes in the collection.
         * 
         * @return the number of pipes
         */
        public int getPipeCount() {
            return pipes.size();
        }
    }

    /**
     * Pipe represents a single pipe object in the Flappy Bird game.
     */
    public static class Pipe {
        private final int x;
        private final int gapStart;
        private final int gapEnd;
        private boolean scored;

        /**
         * Constructs a Pipe with specified position, inclusive safe vertical gap [gapStart, gapEnd].
         * 
         * @param x the x-coordinate of the pipe
         * @param gapStart the start of the gap on the y-axis
         * @param gapEnd the end of the gap on the y-axis
         */
        public Pipe(int x, int gapStart, int gapEnd) {
            this.x = x;
            this.gapStart = gapStart;
            this.gapEnd = gapEnd;
            this.scored = false;
        }

        /**
         * Moves the pipe horizontally.
         * 
         * @deprecated Not recommended for external use; use {@code Game#tick} internal logic
         * @hidden For internal game mechanics, not meant for public use.
         */
        void move() {
            if (!isScored()) {
                this.x = x - Game.SPEED;
            }
        }

        /**
         * Returns the x-coordinate of the pipe.
         * 
         * @return the x-coordinate
         */
        public int getX() {
            return x;
        }

        /**
         * Returns the start of the gap on the y-axis.
         * 
         * @return the gap start coordinate
         */
        public int getGapStart() {
            return gapStart;
        }

        /**
         * Returns the end of the gap on the y-axis.
         * 
         * @return the gap end coordinate
         */
        public int getGapEnd() {
            return gapEnd;
        }

        /**
         * Returns the scored flag of the pipe.
         * 
         * @return true if the pipe has been scored, false otherwise
         */
        public boolean isScored() {
            return scored;
        }

        /**
         * Marks the pipe as scored.
         * 
         * @hidden For internal game mechanics, not meant for public use.
         * @deprecated Not recommended for external use; use {@code Game#tick} internal logic
         * 
         * @param scored true to mark as scored, false to unmark
         */
        void setScored(boolean scored) {
            this.scored = scored;
        }
    }
}