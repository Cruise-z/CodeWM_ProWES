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

        // Method reset
        public void reset() {
            this.birdY = INITIAL_BIRD_Y;
            this.vy = INITIAL_VY;
            this.score = INITIAL_SCORE;
            this.gameOver = false;
            this.pipes.clear();
        }

        // Method flap
        public void flap() {
            this.vy = -5;
        }

        // Method tick
        public void tick() {
            if (!gameOver) {
                tickGravityMove();
                movePipes();
                checkCollision();
                updateScore();
            }
        }

        // Method getBirdX
        public int getBirdX() {
            return BIRD_X;
        }

        // Method getBirdY
        public int getBirdY() {
            return birdY;
        }

        // Method getVy
        public int getVy() {
            return vy;
        }

        // Method getScore
        public int getScore() {
            return score;
        }

        // Method isGameOver
        public boolean isGameOver() {
            return gameOver;
        }

        // Method addPipeAt
        public void addPipeAt(int x, int gapStart, int gapEnd) {
            pipes.add(new Pipe(x, gapStart, gapEnd));
        }

        // Method getPipeCount
        public int getPipeCount() {
            return pipes.size();
        }

        // Private method tickGravityMove
        private void tickGravityMove() {
            vy += GRAVITY;
            birdY += vy;
        }

        // Private method movePipes
        private void movePipes() {
            for (Pipe pipe : pipes) {
                pipe.x -= SPEED;
            }
        }

        // Private method checkCollision
        private void checkCollision() {
            for (Pipe pipe : pipes) {
                // Check horizontal overlap
                if (pipe.x <= BIRD_X && BIRD_X <= pipe.x + PIPE_WIDTH - 1) {
                    // Check vertical within gap
                    if (!(birdY >= pipe.gapStart && birdY <= pipe.gapEnd)) {
                        gameOver = true;
                    }
                }
            }
        }

        // Private method updateScore
        private void updateScore() {
            for (Pipe pipe : pipes) {
                if (pipe.x + PIPE_WIDTH < BIRD_X && !pipe.scored) {
                    score++;
                    pipe.scored = true;
                }
            }
        }

        // Nested class Pipe
        public static class Pipe {
            public int x;
            public int gapStart;
            public int gapEnd;
            public boolean scored;

            // Constructor Pipe
            public Pipe(int x, int gapStart, int gapEnd) {
                this.x = x;
                this.gapStart = gapStart;
                this.gapEnd = gapEnd;
                this.scored = false;
            }
        }
    }
}