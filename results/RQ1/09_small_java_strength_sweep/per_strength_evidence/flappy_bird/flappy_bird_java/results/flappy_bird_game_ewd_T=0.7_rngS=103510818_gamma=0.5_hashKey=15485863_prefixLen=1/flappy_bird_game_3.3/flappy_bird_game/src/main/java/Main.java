import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        // Entry point for the application, starts and returns without reading input or opening a GUI
        Game game = new Game();
        game.tick(); // Example tick to demonstrate the game loop
        game.reset(); // Reset the game to initial state
        game.addPipeAt(5, 0, 100); // Add a pipe for demonstration purposes
        game.tick(); // Another tick to demonstrate scoring
        game.tick(); // Another tick to demonstrate scoring
        game.flap(); // Demonstrate a flap
        game.tick(); // Demonstrate effect of flap
    }

    public static class Game {
        private int birdX = 5; // Fixed bird x-coordinate
        private int birdY = 50; // Initial bird y-coordinate
        private int vy = 0; // Initial vertical velocity of the bird
        private int score = 0; // Initial score
        private boolean gameOver = false; // Initial game over state
        private final List<Pipe> pipes = new ArrayList<>(); // Collection of pipes

        private static final int PIPE_WIDTH = 2; // Fixed width of each pipe
        private static final int SPEED = 1; // Speed at which pipes move

        /**
         * Constructs a Game with a non-null, empty pipe collection and the documented initial fixture.
         */
        public Game() {
            reset(); // Initialize the game to the starting state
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
            vy = -5; // Set vertical velocity to -5 for a flap
        }

        /**
         * Applies deterministic order: gravity (+1 to vy), bird movement (birdY += vy),
         * pipe movement (each pipe x -= 1), collision (inclusive edges and gap bounds),
         * then scoring (if not gameOver, increment score exactly when a pipe’s trailing edge
         * equals birdX after movement; mark pipe scored).
         */
        public void tick() {
            tickGravityMove(); // Apply gravity
            movePipes(); // Move pipes to the left
            checkCollision(); // Check for collisions
            if (!gameOver) {
                updateScore(); // Update score if appropriate
            }
        }

        /**
         * Gravity effect: increases vertical velocity vy by 1.
         */
        private void tickGravityMove() {
            vy++;
            birdY += vy; // Update bird's y-coordinate based on velocity
        }

        /**
         * Moves all pipes to the left by SPEED units.
         */
        private void movePipes() {
            for (Pipe pipe : pipes) {
                pipe.x -= SPEED; // Decrease the x-coordinate of each pipe
            }
        }

        /**
         * Checks for collision between the bird and pipes, updating the gameOver state accordingly.
         */
        private void checkCollision() {
            for (Pipe pipe : pipes) {
                if (birdX >= pipe.x && birdX <= pipe.x + PIPE_WIDTH - 1) {
                    // Horizontal overlap with the pipe
                    if (birdY < pipe.gapStart || birdY > pipe.gapEnd) {
                        // Vertical position outside the safe gap
                        gameOver = true; // Bird collides with the pipe
                        break;
                    }
                }
            }
        }

        /**
         * Updates the score if a pipe's trailing edge has passed the bird's x-coordinate.
         */
        private void updateScore() {
            for (Pipe pipe : pipes) {
                if (pipe.x == birdX - 1 && !pipe.scored) {
                    // Pipe's trailing edge has just passed the bird
                    pipe.scored = true; // Mark the pipe as scored to prevent multiple scores
                    score++; // Increment the score
                }
            }
        }

        /**
         * Returns the fixed bird x-coordinate.
         */
        public int getBirdX() {
            return birdX;
        }

        /**
         * Returns the current bird y-coordinate.
         */
        public int getBirdY() {
            return birdY;
        }

        /**
         * Returns the current bird's vertical velocity.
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
         * Returns true if a collision has occurred, otherwise false.
         */
        public boolean isGameOver() {
            return gameOver;
        }

        /**
         * Adds a pipe with a specified left-edge x-coordinate and inclusive safe vertical gap [gapStart, gapEnd].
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

        /**
         * Nested class representing a pipe in the game.
         */
        public static class Pipe {
            int x; // Left edge x-coordinate of the pipe
            int gapStart; // Top of the safe gap in the pipe
            int gapEnd; // Bottom of the safe gap in the pipe
            boolean scored; // Flag indicating if this pipe has been scored

            /**
             * Constructs a Pipe with the specified parameters.
             */
            public Pipe(int x, int gapStart, int gapEnd) {
                this.x = x;
                this.gapStart = gapStart;
                this.gapEnd = gapEnd;
                this.scored = false; // Initialize the scored flag to false
            }
        }
    }
}