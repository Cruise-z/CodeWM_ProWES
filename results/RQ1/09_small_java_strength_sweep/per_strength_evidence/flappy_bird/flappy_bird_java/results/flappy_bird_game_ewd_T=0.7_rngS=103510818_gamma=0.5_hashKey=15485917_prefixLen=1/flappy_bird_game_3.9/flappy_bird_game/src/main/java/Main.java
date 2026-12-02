import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        // Start the game and immediately return without further actions or I/O
        Game game = new Game();
        // Example self-contained demonstration
        game.flap();
        game.tick();
    }

    public static class Game {
        private int birdX = 5;
        private int birdY = 50;
        private int vy = 0;
        private int score = 0;
        private boolean gameOver = false;
        private List<Pipe> pipes = new ArrayList<>();
        private static final int PIPE_WIDTH = 2;
        private static final int SPEED = 1;

        public Game() {
            // Initialize with default values
        }

        public void reset() {
            birdX = 5;
            birdY = 50;
            vy = 0;
            score = 0;
            gameOver = false;
            pipes.clear();
        }

        public void flap() {
            // Immediately sets vy to -5 for the next tick
            vy = -5;
        }

        public void tick() {
            if (!gameOver) {
                tickGravityMove();
                moveBird();
                movePipes();
                checkCollision();
                updateScore();
            }
        }

        public int getBirdX() {
            // Fixed bird X position is always 5
            return 5;
        }

        public int getBirdY() {
            // Current bird Y position
            return birdY;
        }

        public int getVy() {
            // Current vertical velocity of the bird
            return vy;
        }

        public int getScore() {
            // Current score
            return score;
        }

        public boolean isGameOver() {
            // Whether the game is over or not
            return gameOver;
        }

        public void addPipeAt(int x, int gapStart, int gapEnd) {
            // Adds a pipe at a specific x position with a safe vertical gap range
            Pipe pipe = new Pipe();
            pipe.x = x;
            pipe.gapStart = gapStart;
            pipe.gapEnd = gapEnd;
            pipe.scored = false;
            pipes.add(pipe);
        }

        public int getPipeCount() {
            // Number of pipes currently active
            return pipes.size();
        }

        private void tickGravityMove() {
            // Apply gravity by increasing vertical velocity by 1
            vy++;
        }

        private void moveBird() {
            // Move the bird according to the current velocity
            birdY += vy;
        }

        private void movePipes() {
            // Move pipes to the left according to the defined speed
            for (Pipe pipe : pipes) {
                pipe.x -= SPEED;
            }
        }

        private void checkCollision() {
            // Check for collision with pipes
            for (Pipe pipe : pipes) {
                if (pipe.x <= getBirdX() && getBirdX() <= pipe.x + PIPE_WIDTH) {
                    if (!(pipe.gapStart <= getBirdY() && getBirdY() <= pipe.gapEnd)) {
                        gameOver = true;
                        break;
                    }
                }
            }
        }

        private void updateScore() {
            // Update score if a pipe's trailing edge crosses the bird's leading edge
            if (!gameOver) {
                for (Pipe pipe : pipes) {
                    if (!pipe.scored && pipe.x + PIPE_WIDTH == getBirdX()) {
                        score++;
                        pipe.scored = true;
                    }
                }
            }
        }

        public static class Pipe {
            // Properties of a pipe
            public int x;
            public int gapStart;
            public int gapEnd;
            public boolean scored;
        }
    }
}