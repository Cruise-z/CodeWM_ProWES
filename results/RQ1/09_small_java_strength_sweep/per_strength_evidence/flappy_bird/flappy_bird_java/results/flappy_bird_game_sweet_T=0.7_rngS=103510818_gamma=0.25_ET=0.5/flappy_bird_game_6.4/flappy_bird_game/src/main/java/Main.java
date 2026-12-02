import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        // Construct a Game, run a tiny self-contained demonstration, and return immediately
        Game game = new Game();
    }

    public static class Game {
        // Fields for bird state
        private static final int BIRD_X = 5;
        private int birdY;
        private int vy;
        // Fields for game state
        private int score;
        private boolean gameOver;
        // Fields for pipes
        private static final int PIPE_WIDTH = 2;
        private static final int SPEED = 1;
        private final List<Pipe> pipes;

        // Constructor
        public Game() {
            this.pipes = new ArrayList<>();
            reset();
        }

        // Reset method
        public void reset() {
            this.birdY = 50;
            this.vy = 0;
            this.score = 0;
            this.gameOver = false;
            this.pipes.clear();
        }

        // Flap method
        public void flap() {
            this.vy = -5;
        }

        // Tick method
        public void tick() {
            if (isGameOver()) {
                return;
            }
            tickGravityMove();
            movePipes();
            checkCollision();
            updateScore();
        }

        // Method to return bird's X-coordinate
        public int getBirdX() {
            return BIRD_X;
        }

        // Method to return bird's Y-coordinate
        public int getBirdY() {
            return birdY;
        }

        // Method to return bird's vertical velocity
        public int getVy() {
            return vy;
        }

        // Method to return the current score
        public int getScore() {
            return score;
        }

        // Method to check if the game is over
        public boolean isGameOver() {
            return gameOver;
        }

        // Method to add a pipe at a specific location
        public void addPipeAt(int x, int gapStart, int gapEnd) {
            pipes.add(new Pipe(x, gapStart, gapEnd));
        }

        // Method to return the number of pipes
        public int getPipeCount() {
            return pipes.size();
        }

        // Method to apply gravity and change bird's y-position
        private void tickGravityMove() {
            this.vy += 1;
            this.birdY += vy;
        }

        // Method to move pipes to the left
        private void movePipes() {
            for (Pipe pipe : pipes) {
                pipe.x -= SPEED;
            }
        }

        // Method to check for collisions
        private void checkCollision() {
            for (Pipe pipe : pipes) {
                // Check horizontal overlap
                if (pipe.x <= BIRD_X && BIRD_X <= pipe.x + PIPE_WIDTH) {
                    // Check vertical overlap
                    if (birdY < pipe.gapStart || birdY > pipe.gapEnd) {
                        gameOver = true;
                    }
                }
            }
        }

        // Method to update scores based on pipe position
        private void updateScore() {
            for (Pipe pipe : pipes) {
                // Check if the pipe has already been scored
                if (!pipe.scored) {
                    // Check if the pipe trailing edge has passed the bird
                    if (pipe.x + PIPE_WIDTH < BIRD_X) {
                        pipe.scored = true;
                        ++score;
                    }
                }
            }
        }
    }

    public static class Pipe {
        // Fields for pipe state
        public int x;
        public int gapStart;
        public int gapEnd;
        public boolean scored;

        // Constructor
        public Pipe(int x, int gapStart, int gapEnd) {
            this.x = x;
            this.gapStart = gapStart;
            this.gapEnd = gapEnd;
            this.scored = false;
        }
    }
}