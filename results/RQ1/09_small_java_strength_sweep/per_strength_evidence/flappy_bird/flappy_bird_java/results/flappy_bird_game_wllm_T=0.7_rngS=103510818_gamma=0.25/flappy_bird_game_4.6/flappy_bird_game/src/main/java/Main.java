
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

        // Fields for game state
        private int birdY;
        private int vy;
        private int score;
        private boolean gameOver;
        private List<Pipe> pipes;

        // Constructor and methods
        public Game() {
            this.pipes = new ArrayList<>();
            reset();
        }

        public void reset() {
            this.birdY = INITIAL_BIRD_Y;
            this.vy = INITIAL_VY;
            this.score = 0;
            this.gameOver = false;
            this.pipes.clear();
        }

        public void flap() {
            this.vy = -5;
        }

        public void tick() {
            if (!gameOver) {
                tickGravityMove();
                tickBirdMovement();
                tickPipesMovement();
                tickCheckCollisions();
                tickUpdateScore();
            }
        }

        private void tickGravityMove() {
            this.vy += GRAVITY;
        }

        private void tickBirdMovement() {
            this.birdY += vy;
        }

        private void tickPipesMovement() {
            for (Pipe pipe : this.pipes) {
                pipe.x -= SPEED;
            }
        }

        private void tickCheckCollisions() {
            for (Pipe pipe : this.pipes) {
                // Check horizontal overlap: bird is within the pipe range
                if (pipe.x <= BIRD_X && BIRD_X <= pipe.x + PIPE_WIDTH - 1) {
                    // Check vertical overlap: bird is outside the gap range
                    if (birdY < pipe.gapStart || birdY > pipe.gapEnd) {
                        gameOver = true;
                    }
                }
            }
        }

        private void tickUpdateScore() {
            for (Pipe pipe : this.pipes) {
                // Check if pipe has already scored or is past the bird
                if (!pipe.scored && pipe.x < BIRD_X) {
                    pipe.scored = true;
                    this.score++;
                }
            }
        }

        // Getters
        public int getBirdX() {
            return BIRD_X;
        }

        public int getBirdY() {
            return this.birdY;
        }

        public int getVy() {
            return this.vy;
        }

        public int getScore() {
            return this.score;
        }

        public boolean isGameOver() {
            return this.gameOver;
        }

        // Method to add pipe with specified start and end gap positions
        public void addPipeAt(int x, int gapStart, int gapEnd) {
            pipes.add(new Pipe(x, gapStart, gapEnd));
        }

        // Method to return the number of pipes
        public int getPipeCount() {
            return this.pipes.size();
        }
    }

    public static class Pipe {
        // Fields for pipe state
        public int x;
        public int gapStart;
        public int gapEnd;
        public boolean scored;

        // Constructor and methods
        public Pipe(int x, int gapStart, int gapEnd) {
            this.x = x;
            this.gapStart = gapStart;
            this.gapEnd = gapEnd;
            this.scored = false;
        }
    }
}