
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
            // Constructs a Game with a non-null, empty pipe collection and the documented initial fixture.
            reset();
        }

        public void reset() {
            // Resets to initial fixture: birdX=5, birdY=50, vy=0, score=0, gameOver=false; clears the pipes list.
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
            moveBird();
            movePipes();
            checkCollision();
            if (!gameOver) {
                updateScore();
            }
        }

        private void tickGravityMove() {
            // Apply gravity: vy increases by 1.
            vy++;
        }

        private void moveBird() {
            // Move the bird according to its vertical velocity.
            birdY += vy;
        }

        private void movePipes() {
            // Move all pipes to the left by the speed.
            for (Pipe pipe : pipes) {
                pipe.x -= SPEED;
            }
        }

        private void checkCollision() {
            // Check for collisions with pipes.
            for (Pipe pipe : pipes) {
                if (BIRD_X >= pipe.x && BIRD_X <= pipe.x + PIPE_WIDTH - 1) {
                    // Bird is within the x range of the pipe.
                    if (!(birdY >= pipe.gapStart && birdY <= pipe.gapEnd)) {
                        // Bird is not within the gap range.
                        gameOver = true;
                        return;
                    }
                }
            }
        }

        private void updateScore() {
            // Increment score for each pipe's trailing edge that passes the birdX.
            for (Pipe pipe : pipes) {
                if (pipe.x + PIPE_WIDTH - 1 == BIRD_X && !pipe.scored) {
                    score++;
                    pipe.scored = true;
                }
            }
        }

        public int getBirdX() {
            // Returns the fixed bird x coordinate (5).
            return BIRD_X;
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
            // Returns true if a collision has occurred; false otherwise.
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

        public static class Pipe {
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
        }
    }
}