
import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        // Construct a Game, run a small self-contained demonstration, and return immediately
        Game game = new Game();
    }

    public static class Game {
        // Fields for bird state
        private static final int BIRD_X = 5;
        private static final int INITIAL_BIRD_Y = 50;
        private static final int INITIAL_VY = 0;

        // Fields for game mechanics
        private static final int GRAVITY = 1;
        private static final int SPEED = 1;
        private static final int PIPE_WIDTH = 2;

        // Game state fields
        private int birdY;
        private int vy;
        private int score;
        private boolean gameOver;
        private final List<Pipe> pipes;

        // Constructor initializes game state
        public Game() {
            this.pipes = new ArrayList<>();
            reset();
        }

        // Resets to initial fixture: birdX=5, birdY=50, vy=0, score=0, gameOver=false; clears the pipes list.
        public void reset() {
            this.birdY = INITIAL_BIRD_Y;
            this.vy = INITIAL_VY;
            this.score = 0;
            this.gameOver = false;
            this.pipes.clear();
        }

        // Immediately sets vy=-5 for the next tick processing.
        public void flap() {
            this.vy = -5;
        }

        // Applies deterministic order: gravity, bird movement, pipe movement, collision, scoring.
        public void tick() {
            if (!gameOver) {
                tickGravityMove();
                tickBirdMovement();
                tickPipesMovement();
                checkCollision();
                updateScore();
            }
        }

        // Gravity (+1 to vy)
        private void tickGravityMove() {
            this.vy += GRAVITY;
        }

        // Bird movement (y += vy)
        private void tickBirdMovement() {
            this.birdY += vy;
        }

        // Pipe movement (x -= 1)
        private void tickPipesMovement() {
            for (Pipe pipe : pipes) {
                pipe.x -= SPEED;
            }
        }

        // Checks for collision between the bird and any pipe
        private void checkCollision() {
            for (Pipe pipe : pipes) {
                // Check horizontal overlap: birdX overlaps with pipe range [x, x + pipeWidth)
                boolean isHorizontalOverlap = (pipe.x <= BIRD_X) && (BIRD_X < pipe.x + PIPE_WIDTH);
                // Check vertical overlap: birdY is outside the gap [gapStart, gapEnd]
                boolean isOutsideVerticalGap = (birdY < pipe.gapStart) || (birdY > pipe.gapEnd);
                // If both horizontal and vertical conditions met, game over
                if (isHorizontalOverlap && isOutsideVerticalGap) {
                    this.gameOver = true;
                    break;
                }
            }
        }

        // Scores when a pipe's trailing edge equals birdX and marks the pipe as scored.
        private void updateScore() {
            for (Pipe pipe : pipes) {
                // Check if the pipe's trailing edge has crossed the bird's X-position
                if (!pipe.scored && pipe.x + PIPE_WIDTH < BIRD_X) {
                    pipe.scored = true;
                    this.score++;
                }
            }
        }

        // Returns the fixed bird x coordinate (5).
        public int getBirdX() {
            return BIRD_X;
        }

        // Returns the current bird y position.
        public int getBirdY() {
            return this.birdY;
        }

        // Returns the current bird vertical velocity.
        public int getVy() {
            return this.vy;
        }

        // Returns the current score.
        public int getScore() {
            return this.score;
        }

        // Returns true if a collision has occurred based on inclusive bounds; false otherwise.
        public boolean isGameOver() {
            return this.gameOver;
        }

        // Adds a pipe with left-edge x and inclusive safe vertical gap [gapStart, gapEnd]; pipe width fixed at 2; scored flag initialized to false.
        public void addPipeAt(int x, int gapStart, int gapEnd) {
            this.pipes.add(new Pipe(x, gapStart, gapEnd));
        }

        // Returns the current number of pipes in the collection.
        public int getPipeCount() {
            return this.pipes.size();
        }

        // Inner class for Pipe representation
        public static class Pipe {
            public int x;
            public int gapStart;
            public int gapEnd;
            public boolean scored;

            public Pipe(int x, int gapStart, int gapEnd) {
                this.x = x;
                this.gapStart = gapStart;
                this.gapEnd = gapEnd;
                this.scored = false;
            }
        }
    }
}