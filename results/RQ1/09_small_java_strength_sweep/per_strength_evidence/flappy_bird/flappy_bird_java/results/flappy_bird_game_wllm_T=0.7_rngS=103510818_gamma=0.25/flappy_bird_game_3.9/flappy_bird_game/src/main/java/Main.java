
import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        // Construct a Game object and immediately return
        new Game();
    }

    public static class Game {
        // Fields for bird state
        private static final int BIRD_X = 5;
        private static final int INITIAL_BIRD_Y = 50;
        private static final int INITIAL_VY = 0;
        // Fields for game dynamics
        private static final int GRAVITY = 1;
        private static final int SPEED = 1;
        // Fields for pipe dimensions
        private static final int PIPE_WIDTH = 2;

        // Current game state
        private int birdY;
        private int vy;
        private int score;
        private boolean gameOver;
        // List of pipes
        private final List<Pipe> pipes;

        // Constructor initializes and resets game state
        public Game() {
            pipes = new ArrayList<>();
            reset();
        }

        // Resets game to its initial state
        public void reset() {
            birdY = INITIAL_BIRD_Y;
            vy = INITIAL_VY;
            score = 0;
            gameOver = false;
            pipes.clear();
        }

        // Applies an immediate upward flap impulse
        public void flap() {
            vy = -5;
        }

        // Advances the game physics and logic by a tick
        public void tick() {
            tickGravityMove();
            movePipes();
            checkCollision();
            if (!gameOver) {
                updateScore();
            }
        }

        // Applies gravity to vertical bird velocity
        private void tickGravityMove() {
            vy += GRAVITY;
            birdY += vy;
        }

        // Moves all active pipes to the left
        private void movePipes() {
            for (Pipe pipe : pipes) {
                pipe.x -= SPEED;
            }
        }

        // Checks for bird and any pipe collisions inclusive
        private void checkCollision() {
            for (Pipe pipe : pipes) {
                // Check horizontal inclusion between bird and pipe
                if (pipe.x <= BIRD_X && pipe.x + PIPE_WIDTH >= BIRD_X) {
                    // Check vertical inclusion between bird and gap of the pipe
                    if (!(birdY >= pipe.gapStart && birdY <= pipe.gapEnd)) {
                        gameOver = true;
                    }
                }
            }
        }

        // Increments the player score when appropriate
        private void updateScore() {
            for (Pipe pipe : pipes) {
                // Check if pipe trailing edge has just passed bird and isn't already scored
                if (!pipe.scored && pipe.x + PIPE_WIDTH < BIRD_X) {
                    pipe.scored = true;
                    score++;
                }
            }
        }

        // Returns the x-coordinate of the bird, which is constant
        public int getBirdX() {
            return BIRD_X;
        }

        // Returns the y-coordinate of the bird
        public int getBirdY() {
            return birdY;
        }

        // Returns the bird's current y-axis velocity
        public int getVy() {
            return vy;
        }

        // Returns the player's current score
        public int getScore() {
            return score;
        }

        // Checks whether a collision event ended the game session
        public boolean isGameOver() {
            return gameOver;
        }

        // Adds a pipe with specified horizontal position, starting vertical edge, and ending vertical edge
        public void addPipeAt(int x, int gapStart, int gapEnd) {
            pipes.add(new Pipe(x, gapStart, gapEnd));
        }

        // Returns the number of pipes active in this game session
        public int getPipeCount() {
            return pipes.size();
        }

        // Represents a pipe entity within the game, including its current position, open gap, and scoring eligibility
        public static class Pipe {
            public int x;
            public int gapStart;
            public int gapEnd;
            public boolean scored;

            // Initializes pipe with given starting coordinates of its leading edge and inclusive open gap on Y-axis
            public Pipe(int x, int gapStart, int gapEnd) {
                this.x = x;
                this.gapStart = gapStart;
                this.gapEnd = gapEnd;
                this.scored = false;
            }
        }
    }
}