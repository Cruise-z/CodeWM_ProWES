import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        // Construct a Game, run a tiny self-contained demonstration, and return immediately
        Game game = new Game();
        // Example demo ticks
        game.tick();
        game.tick();
    }

    public static class Game {
        // Constants
        private static final int BIRD_X = 5;
        private static final int INITIAL_BIRD_Y = 50;
        private static final int INITIAL_VY = 0;
        private static final int INITIAL_SCORE = 0;
        private static final int GRAVITY = 1;
        private static final int PIPE_WIDTH = 2;
        private static final int SPEED = 1;

        // Fields
        private int birdY;
        private int vy;
        private int score;
        private boolean gameOver;
        private List<Pipe> pipes;

        // Constructor
        public Game() {
            this.pipes = new ArrayList<>();
            reset();
        }

        // Reset method
        public void reset() {
            this.birdY = INITIAL_BIRD_Y;
            this.vy = INITIAL_VY;
            this.score = INITIAL_SCORE;
            this.gameOver = false;
            this.pipes.clear();
        }

        // Flap method
        public void flap() {
            this.vy = -5;
        }

        // Tick method
        public void tick() {
            if (!gameOver) {
                tickGravityMove();
                movePipes();
                checkCollision();
                updateScore();
            }
        }

        // Method to handle gravity and bird movement
        private void tickGravityMove() {
            this.vy += GRAVITY;
            this.birdY += vy;
        }

        // Method to move pipes
        private void movePipes() {
            for (Pipe pipe : pipes) {
                pipe.x -= SPEED;
            }
            // Remove off-screen pipes
            pipes.removeIf(pipe -> pipe.x + PIPE_WIDTH < BIRD_X);
        }

        // Method to check for collisions
        private void checkCollision() {
            for (Pipe pipe : pipes) {
                // Check horizontal overlap
                if (pipe.x <= BIRD_X && BIRD_X < pipe.x + PIPE_WIDTH) {
                    // Check vertical gap
                    if (birdY < pipe.gapStart || birdY > pipe.gapEnd) {
                        gameOver = true;
                    }
                }
            }
        }

        // Method to update score
        private void updateScore() {
            for (Pipe pipe : pipes) {
                if (!pipe.scored && pipe.x + PIPE_WIDTH == BIRD_X) {
                    score++;
                    pipe.scored = true;
                }
            }
        }

        // Method to add a pipe
        public void addPipeAt(int x, int gapStart, int gapEnd) {
            pipes.add(new Pipe(x, gapStart, gapEnd));
        }

        // Method to get bird X
        public int getBirdX() {
            return BIRD_X;
        }

        // Method to get bird Y
        public int getBirdY() {
            return birdY;
        }

        // Method to get Vy
        public int getVy() {
            return vy;
        }

        // Method to get score
        public int getScore() {
            return score;
        }

        // Method to check if game is over
        public boolean isGameOver() {
            return gameOver;
        }

        // Method to get pipe count
        public int getPipeCount() {
            return pipes.size();
        }

        // Nested Pipe class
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