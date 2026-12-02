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

        // Constructor, resetting to initial states
        public Game() {
            this.pipes = new ArrayList<>();
            reset();
        }

        // Reset all game states to their initial states
        public void reset() {
            birdY = 50;
            vy = 0;
            score = 0;
            gameOver = false;
            pipes.clear();
        }

        // Physics method, simulate flapping, which increases upward velocity
        public void flap() {
            vy = -5;
        }

        // Method simulating the passing of ticks
        public void tick() {
            applyGravity();
            moveBird();
            movePipes();
            checkCollision();
            if (!gameOver) {
                updateScore();
            }
        }

        // Method adding a pipe with specified details
        public void addPipeAt(int x, int gapStart, int gapEnd) {
            pipes.add(new Pipe(x, gapStart, gapEnd));
        }

        // Method returning various game states or counts
        public int getBirdX() {
            return BIRD_X;
        }

        public int getBirdY() {
            return birdY;
        }

        public int getVy() {
            return vy;
        }

        public int getScore() {
            return score;
        }

        public boolean isGameOver() {
            return gameOver;
        }

        public int getPipeCount() {
            return pipes.size();
        }

        // Internals handling physics and game mechanics (private)
        private void applyGravity() {
            vy++;
        }

        private void moveBird() {
            birdY += vy;
        }

        private void movePipes() {
            for (Pipe pipe : pipes) {
                pipe.x -= SPEED;
            }
        }

        private void checkCollision() {
            for (Pipe pipe : pipes) {
                // Check vertical inclusive range overlap for bird and any pipe segment
                if (((pipe.x <= BIRD_X) && (BIRD_X <= (pipe.x + PIPE_WIDTH)))
                        && ((birdY < pipe.gapStart) || (birdY > pipe.gapEnd))) {
                    gameOver = true;
                    break;
                }
            }
        }

        private void updateScore() {
            for (Pipe pipe : pipes) {
                // Check that the bird is past the pipe trailing edge but the pipe isn't scored yet
                if (((pipe.x + PIPE_WIDTH) < BIRD_X) && !pipe.scored) {
                    score++;
                    pipe.scored = true;
                }
            }
        }

        // Nested type describing a pipe entity within the game space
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