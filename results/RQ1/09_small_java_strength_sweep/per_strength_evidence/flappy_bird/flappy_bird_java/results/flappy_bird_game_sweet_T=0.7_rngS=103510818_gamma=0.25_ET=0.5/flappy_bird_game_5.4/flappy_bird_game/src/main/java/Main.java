import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        // Construct a Game, demonstrating operations, and returning
        Game game = new Game();
        game.tick(); // Example tick operation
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
        private List<Pipe> pipes;

        // Constructor initializing state
        public Game() {
            pipes = new ArrayList<>();
            reset();
        }

        // Resetting game to initial state
        public void reset() {
            birdY = 50;
            vy = 0;
            score = 0;
            gameOver = false;
            pipes.clear();
        }

        // Method simulating the bird flapping
        public void flap() {
            vy = -5;
        }

        // Method simulating one game tick
        public void tick() {
            tickGravityMove();
            movePipes();
            checkCollision();
            if (!gameOver) {
                updateScore();
            }
        }

        // Method moving pipes to the left
        private void movePipes() {
            for (Pipe pipe : pipes) {
                pipe.x -= SPEED;
            }
        }

        // Method updating the bird's y-coordinate with gravity
        private void tickGravityMove() {
            vy += 1;
            birdY += vy;
        }

        // Method checking for collisions with pipes
        private void checkCollision() {
            for (Pipe pipe : pipes) {
                // Check vertical overlap within the pipe range
                if (birdY >= pipe.gapStart && birdY <= pipe.gapEnd) {
                    continue; // Inside the pipe hole
                }
                // Check horizontal overlap within the pipe range
                if (Math.abs(BIRD_X - pipe.x) < PIPE_WIDTH) {
                    gameOver = true;
                    break;
                }
            }
        }

        // Method updating the score when appropriate
        private void updateScore() {
            for (Pipe pipe : pipes) {
                if (pipe.x + PIPE_WIDTH == BIRD_X && !pipe.scored) {
                    score++;
                    pipe.scored = true;
                }
            }
        }

        // Method adding a pipe with specified parameters
        public void addPipeAt(int x, int gapStart, int gapEnd) {
            pipes.add(new Pipe(x, gapStart, gapEnd));
        }

        // Method returning getters for bird state
        public int getBirdX() {
            return BIRD_X;
        }

        public int getBirdY() {
            return birdY;
        }

        public int getVy() {
            return vy;
        }

        // Method returning getters for game state
        public int getScore() {
            return score;
        }

        public boolean isGameOver() {
            return gameOver;
        }

        // Method returning getters for pipes
        public int getPipeCount() {
            return pipes.size();
        }

        // Nested type Pipe definition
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