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
        private int birdX = 5;
        private int birdY = 50;
        private int vy = 0;
        private int score = 0;
        private boolean gameOver = false;
        private final List<Pipe> pipes = new ArrayList<>();
        private static final int PIPE_WIDTH = 2;
        private static final int SPEED = 1;

        public Game() {
            reset(); // Initialize the game with the default state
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
            vy = -5; // Set the velocity for the next tick
        }

        public void tick() {
            if (!gameOver) {
                tickGravityMove(); // Apply gravity
                tickBirdMovement(); // Move the bird
                tickPipeMovement(); // Move the pipes
                tickCollisionDetection(); // Check for collisions
                tickScoring(); // Update score if appropriate
            }
        }

        private void tickGravityMove() {
            vy++; // Gravity affects velocity
        }

        private void tickBirdMovement() {
            birdY += vy; // Update bird's Y position based on velocity
        }

        private void tickPipeMovement() {
            for (Pipe pipe : pipes) {
                pipe.move(SPEED); // Move each pipe to the left
            }
        }

        private void tickCollisionDetection() {
            for (Pipe pipe : pipes) {
                if (pipe.collidesWith(birdX, birdY)) {
                    gameOver = true; // End the game if a collision is detected
                }
            }
        }

        private void tickScoring() {
            for (Pipe pipe : pipes) {
                if (pipe.trailingEdge() == birdX && !pipe.scored()) {
                    pipe.setScored(true);
                    score++; // Increment score if a pipe's trailing edge reaches the bird's x-coordinate
                }
            }
        }

        public int getBirdX() {
            return birdX; // Return the fixed bird x-coordinate
        }

        public int getBirdY() {
            return birdY; // Return the current bird y-position
        }

        public int getVy() {
            return vy; // Return the current bird vertical velocity
        }

        public int getScore() {
            return score; // Return the current score
        }

        public boolean isGameOver() {
            return gameOver; // Return true if a collision has occurred
        }

        public void addPipeAt(int x, int gapStart, int gapEnd) {
            pipes.add(new Pipe(x, gapStart, gapEnd)); // Add a new pipe to the game
        }

        public int getPipeCount() {
            return pipes.size(); // Return the number of pipes currently in the game
        }

        private static class Pipe {
            int x;
            int gapStart;
            int gapEnd;
            boolean scored;

            public Pipe(int x, int gapStart, int gapEnd) {
                this.x = x;
                this.gapStart = gapStart;
                this.gapEnd = gapEnd;
                this.scored = false;
            }

            void move(int speed) {
                this.x -= speed; // Move the pipe to the left by a specified amount
            }

            boolean collidesWith(int birdX, int birdY) {
                return (birdX >= x && birdX <= x + PIPE_WIDTH)
                        && !(birdY >= gapStart && birdY <= gapEnd); // Check for collision with the bird
            }

            int trailingEdge() {
                return x + PIPE_WIDTH; // Calculate the trailing edge of the pipe
            }

            boolean scored() {
                return scored; // Indicate whether the pipe has already been scored
            }

            void setScored(boolean scored) {
                this.scored = scored; // Set the score status of the pipe
            }
        }
    }
}