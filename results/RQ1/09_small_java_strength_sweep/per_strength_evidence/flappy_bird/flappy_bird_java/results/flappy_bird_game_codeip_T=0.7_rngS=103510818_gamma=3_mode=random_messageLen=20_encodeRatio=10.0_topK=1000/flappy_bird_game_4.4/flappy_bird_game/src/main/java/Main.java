import java.util.ArrayList;
import java.util.List;

## src/main/java/Main.java
public class Main {

    // A01 | Main | public static void main(String[] args) | Starts and returns without reading input or opening a GUI.
    public static void main(String[] args) {
        // Construct a Game and run a tiny demonstration, then return
        Game game = new Game();
        // Example demonstration: flap, then tick
        game.flap();
        game.tick();
        // Return normally; no IO
    }

    // A02 | Main.Game | public Game() | Constructs a Game with a non-null, empty pipe collection and the documented initial fixture.
    // A03 | Main.Game | public void reset() | Resets to initial fixture: birdX=5, birdY=50, vy=0, score=0, gameOver=false; clears the pipes list.
    // A04 | Main.Game | public void flap() | Immediately sets vy=-5 for the next tick processing.
    // A05 | Main.Game | public void tick() | Applies deterministic order: gravity (+1 to vy), bird movement (birdY += vy), pipe movement (each pipe x -= 1), collision (inclusive edges and gap bounds; if overlap and birdY outside gap then gameOver=true), then scoring (if not gameOver, increment score exactly when a pipe’s trailing edge equals birdX after movement; mark pipe scored).
    // A06 | Main.Game | public int getBirdX() | Returns the fixed bird x coordinate (5).
    // A07 | Main.Game | public int getBirdY() | Returns the current bird y position.
    // A08 | Main.Game | public int getVy() | Returns the current bird vertical velocity.
    // A09 | Main.Game | public int getScore() | Returns the current score.
    // A10 | Main.Game | public boolean isGameOver() | Returns true if a collision has occurred based on inclusive bounds; false otherwise.
    // A11 | Main.Game | public void addPipeAt(int x, int gapStart, int gapEnd) | Adds a pipe with left-edge x and inclusive safe vertical gap [gapStart, gapEnd]; pipe width fixed at 2; scored flag initialized to false.
    // A12 | Main.Game | public int getPipeCount() | Returns the current number of pipes in the collection.

    public static class Game {
        // Constants
        private static final int PIPE_WIDTH = 2;
        private static final int SPEED = 1;

        // Bird properties
        private static final int BIRD_X = 5;
        private int birdY;
        private int vy;
        private int score;
        private boolean gameOver;
        // Pipes
        private List<Pipe> pipes;

        // Constructor
        public Game() {
            pipes = new ArrayList<>();
            reset();
        }

        // Methods

        public void reset() {
            birdY = 50;
            vy = 0;
            score = 0;
            gameOver = false;
            pipes.clear();
        }

        public void flap() {
            if (!gameOver) {
                vy = -5;
            }
        }

        public void tick() {
            if (gameOver) {
                return;
            }

            // Apply gravity and vertical acceleration to the bird.
            tickGravityMove();

            // Update the bird's vertical position.
            birdY += vy;

            // Update the position of each pipe and remove them from the list if they go off screen.
            movePipes();

            // Check if the game is over due to collisions
            checkCollision();

            // Update the player’s score if the player successfully crosses through a pipe gap.
            if (!gameOver) {
                updateScore();
            }
        }

        public int getBirdX() {
            return BIRD_X;
        }

        public int getBirdY() {
            return birdY;
        }

        public int getVy() {
            return vy;
        }

        public int getScore() {
            return score;
        }

        public boolean isGameOver() {
            return gameOver;
        }

        public int getPipeCount() {
            return pipes.size();
        }

        public void addPipeAt(int x, int gapStart, int gapEnd) {
            pipes.add(new Pipe(x, gapStart, gapEnd));
        }


        // Helper Methods

        // Aplies deterministic order: gravity (+1 to vy)
        private void tickGravityMove() {
            vy += 1; // Simulate gravity effect
        }


        // Aplies deterministic order: pipe movement (each pipe x -= 1)
        // Remove pipes if they go off screen.
        private void movePipes() {
            for (Pipe pipe : pipes) {
                pipe.x -= SPEED; // Pipes moving to the left
            }
            // Remove pipes off the screen
            pipes.removeIf(pipe -> pipe.x + PIPE_WIDTH < 0);
        }


        // Aplies deterministic order: collision (inclusive edges and gap bounds;
        // if overlap and birdY outside gap => game is Over
        // Check if the game is over due to collisions
        private void checkCollision() {
            for (Pipe pipe : pipes) {
                // Check horizontal overlap
                if (Math.abs(pipe.x + PIPE_WIDTH / 2 - BIRD_X) <= PIPE_WIDTH / 2 + 1) {
                    // Check if the bird is within the gap
                    if (birdY <= pipe.gapStart || birdY >= pipe.gapEnd) {
                        gameOver = true;
                        return; // Game over due to collision with pipe
                    }
                }
            }
        }


        // Aplies deterministic order: scoring (if not gameOver, increment score when a pipe’s trailing edge equals birdX)
        // Update the player’s score if the player successfully crosses through a pipe gap.
        // A pipe can only be counted once toward the player’s score.
        private void updateScore() {
            for (Pipe pipe : pipes) {
                if (!pipe.scored && pipe.x + PIPE_WIDTH < BIRD_X) {
                    score++;
                    pipe.scored = true; // This pipe has already been counted
                }
            }
        }


        // A11 | Main.Game | public void addPipeAt(int x, int gapStart, int gapEnd) | ...
    }

    // A11 | Main.Game | public void addPipeAt(int x, int gapStart, int gapEnd) | ...
    // A public static nested type of Main for representing a pipe
    public static class Pipe {
        public int x;
        public int gapStart;
        public int gapEnd;
        public boolean scored; // A flag marking whether a pipe has been counted toward the player’s score already.

        public Pipe(int x, int gapStart, int gapEnd) {
            if (gapStart > gapEnd) {
                throw new IllegalArgumentException("Invalid gap: Start must be less than or equal to end");
            }
            this.x = x;
            this.gapStart = gapStart;
            this.gapEnd = gapEnd;
            this.scored = false; // Initialize scored state to false
        }
    }
}