import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        // Entry point of the program, starts and returns without reading input or opening a GUI.
        Game game = new Game();
        // Small self-contained demonstration (no IO)
        game.flap();
        game.tick();
        game.addPipeAt(6, 0, 10);
        game.tick();
        System.out.println(game.isGameOver()); // Expected: true
    }

    public static class Game {
        private final List<Pipe> pipes = new ArrayList<>();
        private int birdX;
        private int birdY;
        private int vy;
        private int score;
        private boolean gameOver;
        private static final int PIPE_WIDTH = 2;
        private static final int SPEED = 1;

        public Game() {
            // Constructs a Game with a non-null, empty pipe collection and the documented initial fixture.
            reset();
        }

        public void reset() {
            // Resets to initial fixture: birdX=5, birdY=50, vy=0, score=0, gameOver=false; clears the pipes list.
            birdX = 5;
            birdY = 50;
            vy = 0;
            score = 0;
            gameOver = false;
            pipes.clear();
        }

        public void flap() {
            // Immediately sets vy=-5 for the next tick processing.
            vy = -5;
        }

        public void tick() {
            // Applies deterministic order: gravity, bird movement, pipe movement, collision, then scoring.
            tickGravityMove();
            movePipes();
            checkCollision();
            if (!gameOver) {
                updateScore();
            }
        }

        private void tickGravityMove() {
            // Apply gravity
            vy += 1;
            // Move the bird
            birdY += vy;
        }

        private void movePipes() {
            // Move each pipe
            for (Pipe pipe : pipes) {
                pipe.x -= SPEED;
            }
        }

        private void checkCollision() {
            // Check collision with pipes
            for (Pipe pipe : pipes) {
                if (pipe.x <= birdX && birdX <= pipe.x + PIPE_WIDTH) {
                    // Bird is within the pipe's x range
                    if (birdY < pipe.gapStart || birdY > pipe.gapEnd) {
                        // Bird is outside the pipe's gap
                        gameOver = true;
                    }
                }
            }
        }

        private void updateScore() {
            // Update score based on pipes passing the bird
            for (Pipe pipe : pipes) {
                if (pipe.x + PIPE_WIDTH == birdX && !pipe.scored) {
                    score++;
                    pipe.scored = true;
                }
            }
        }

        public int getBirdX() {
            // Returns the fixed bird x coordinate (5).
            return birdX;
        }

        public int getBirdY() {
            // Returns the current bird y position.
            return birdY;
        }

        public int getVy() {
            // Returns the current bird vertical velocity.
            return vy;
        }

        public int getScore() {
            // Returns the current score.
            return score;
        }

        public boolean isGameOver() {
            // Returns true if a collision has occurred based on inclusive bounds; false otherwise.
            return gameOver;
        }

        public void addPipeAt(int x, int gapStart, int gapEnd) {
            // Adds a pipe with left-edge x and inclusive safe vertical gap [gapStart, gapEnd].
            pipes.add(new Pipe(x, gapStart, gapEnd));
        }

        public int getPipeCount() {
            // Returns the current number of pipes in the collection.
            return pipes.size();
        }
    }

    public static class Pipe {
        public int x;
        public int gapStart;
        public int gapEnd;
        public boolean scored;

        public Pipe(int x, int gapStart, int gapEnd) {
            // Initializes a pipe with the specified parameters.
            this.x = x;
            this.gapStart = gapStart;
            this.gapEnd = gapEnd;
            this.scored = false;
        }
    }
}