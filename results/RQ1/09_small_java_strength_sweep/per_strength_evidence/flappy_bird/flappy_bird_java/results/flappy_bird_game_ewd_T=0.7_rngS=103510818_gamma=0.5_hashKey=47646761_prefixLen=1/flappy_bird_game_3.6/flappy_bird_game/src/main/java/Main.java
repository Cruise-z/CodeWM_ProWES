
import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        // Entry point of the program, starts and returns without reading input or opening a GUI.
        Game game = new Game();
        // Small headless demo: reset the game, flap, tick, and print some state.
        game.reset();
        game.flap();
        game.tick();
        System.out.println("BirdY: " + game.getBirdY());
        System.out.println("Vy: " + game.getVy());
    }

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
            // Constructs a Game with the documented initial fixture.
            reset();
        }

        public void reset() {
            // Resets to initial fixture.
            birdY = 50;
            vy = 0;
            score = 0;
            gameOver = false;
            pipes.clear();
        }

        public void flap() {
            // Immediately sets vy to -5 for the next tick processing.
            vy = -5;
        }

        public void tick() {
            // Applies deterministic order: gravity, bird movement, pipe movement, collision, scoring.
            tickGravityMove();
            moveBird();
            movePipes();
            checkCollision();
            if (!gameOver) {
                updateScore();
            }
        }

        private void tickGravityMove() {
            // Apply gravity.
            vy++;
        }

        private void moveBird() {
            // Move the bird according to vy.
            birdY += vy;
        }

        private void movePipes() {
            // Move all pipes to the left.
            for (Pipe pipe : pipes) {
                pipe.setX(pipe.getX() - SPEED);
            }
        }

        private void checkCollision() {
            // Check for collision with any pipe.
            for (Pipe pipe : pipes) {
                int pipeXLeft = pipe.getX();
                int pipeXRight = pipeXLeft + PIPE_WIDTH - 1;

                if (BIRD_X >= pipeXLeft && BIRD_X <= pipeXRight) {
                    int gapStart = pipe.getGapStart();
                    int gapEnd = pipe.getGapEnd();

                    if (!(birdY >= gapStart && birdY <= gapEnd)) {
                        gameOver = true;
                        return;
                    }
                }
            }
        }

        private void updateScore() {
            // Increment score when the bird passes through the trailing edge of a pipe.
            for (Pipe pipe : pipes) {
                int pipeXLeft = pipe.getX();
                int pipeXRight = pipeXLeft + PIPE_WIDTH - 1;

                if (BIRD_X == pipeXRight && !pipe.isScored()) {
                    score++;
                    pipe.setScored(true);
                }
            }
        }

        public int getBirdX() {
            // Returns the fixed bird X coordinate.
            return BIRD_X;
        }

        public int getBirdY() {
            // Returns the current bird Y position.
            return birdY;
        }

        public int getVy() {
            // Returns the current vertical velocity.
            return vy;
        }

        public int getScore() {
            // Returns the current score.
            return score;
        }

        public boolean isGameOver() {
            // Returns true if a collision has occurred.
            return gameOver;
        }

        public void addPipeAt(int x, int gapStart, int gapEnd) {
            // Adds a pipe with the specified parameters.
            pipes.add(new Pipe(x, gapStart, gapEnd));
        }

        public int getPipeCount() {
            // Returns the current number of pipes.
            return pipes.size();
        }
    }

    public static class Pipe {
        private int x;
        private final int gapStart;
        private final int gapEnd;
        private boolean scored;

        public Pipe(int x, int gapStart, int gapEnd) {
            // Constructs a Pipe with the specified parameters.
            this.x = x;
            this.gapStart = gapStart;
            this.gapEnd = gapEnd;
            this.scored = false;
        }

        public int getX() {
            // Returns the current X coordinate.
            return x;
        }

        public void setX(int x) {
            // Sets a new X coordinate.
            this.x = x;
        }

        public int getGapStart() {
            // Returns the gap start Y coordinate.
            return gapStart;
        }

        public int getGapEnd() {
            // Returns the gap end Y coordinate.
            return gapEnd;
        }

        public boolean isScored() {
            // Returns true if this pipe has already been scored.
            return scored;
        }

        public void setScored(boolean scored) {
            // Marks this pipe as scored.
            this.scored = scored;
        }
    }
}