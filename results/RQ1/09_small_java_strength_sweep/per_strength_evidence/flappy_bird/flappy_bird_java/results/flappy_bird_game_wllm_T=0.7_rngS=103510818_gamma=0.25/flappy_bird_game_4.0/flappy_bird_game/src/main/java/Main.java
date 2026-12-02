
import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        // Construct a Game object and immediately return; no IO or side effects.
        Game game = new Game();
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
                tickBirdMovement();
                tickPipesMovement();
                checkCollision();
                updateScore();
            }
        }

        // Gravity Move method
        private void tickGravityMove() {
            this.vy += GRAVITY;
        }

        // Bird Movement method
        private void tickBirdMovement() {
            this.birdY += vy;
        }

        // Pipes Movement method
        private void tickPipesMovement() {
            for (Pipe pipe : pipes) {
                pipe.x -= SPEED;
            }
        }

        // Check Collision method
        private void checkCollision() {
            for (Pipe pipe : pipes) {
                if (pipe.x <= birdX() && pipe.x + PIPE_WIDTH >= birdX()) {
                    if (birdY() < pipe.gapStart || birdY() > pipe.gapEnd) {
                        gameOver = true;
                    }
                }
            }
        }

        // Update Score method
        private void updateScore() {
            for (Pipe pipe : pipes) {
                if (pipe.x + PIPE_WIDTH < birdX() && !pipe.scored) {
                    pipe.scored = true;
                    this.score++;
                }
            }
        }

        // Get Bird X
        public int getBirdX() {
            return BIRD_X;
        }

        // Get Bird Y
        public int getBirdY() {
            return this.birdY;
        }

        // Get VY
        public int getVy() {
            return this.vy;
        }

        // Get Score
        public int getScore() {
            return this.score;
        }

        // Is Game Over
        public boolean isGameOver() {
            return this.gameOver;
        }

        // Add Pipe At method
        public void addPipeAt(int x, int gapStart, int gapEnd) {
            this.pipes.add(new Pipe(x, gapStart, gapEnd));
        }

        // Get Pipe Count
        public int getPipeCount() {
            return this.pipes.size();
        }

        // Nested Pipe class
        public static class Pipe {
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
}