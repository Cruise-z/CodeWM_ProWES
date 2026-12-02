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

        // Method to handle flapping, which affects velocity
        public void flap() {
            vy = -5;
        }

        // Method to handle the passing of ticks
        public void tick() {
            if (!gameOver) {
                tickGravityMove();
                movePipes();
                checkCollision();
                updateScore();
            }
        }

        // Method to return the bird's X-coordinate
        public int getBirdX() {
            return BIRD_X;
        }

        // Method to return the bird's Y-coordinate
        public int getBirdY() {
            return birdY;
        }

        // Method to return the bird's vertical velocity
        public int getVy() {
            return vy;
        }

        // Method to return the player's current score
        public int getScore() {
            return score;
        }

        // Method to check if the game is over
        public boolean isGameOver() {
            return gameOver;
        }

        // Method to add a pipe with specified start coordinates
        public void addPipeAt(int x, int gapStart, int gapEnd) {
            pipes.add(new Pipe(x, gapStart, gapEnd));
        }

        // Method to return the number of pipes
        public int getPipeCount() {
            return pipes.size();
        }

        // Method to handle the bird and game physics during tick
        private void tickGravityMove() {
            vy += 1;
            birdY += vy;
        }

        // Method to handle the pipe motion for every tick
        private void movePipes() {
            for (Pipe pipe : pipes) {
                pipe.x -= SPEED;
            }
        }

        // Method to check for collisions after motion for every tick
        private void checkCollision() {
            for (Pipe pipe : pipes) {
                // Check vertical inclusive boundary
                if (((pipe.x <= BIRD_X) && (BIRD_X <= pipe.x + PIPE_WIDTH))
                        && ((birdY < pipe.gapStart) || (birdY > pipe.gapEnd))) {
                    gameOver = true;
                    return;
                }
            }
        }

        // Method to check for scored conditions when appropriate pipes
        // move past the bird and have not been counted yet
        private void updateScore() {
            for (Pipe pipe : pipes) {
                if (((pipe.x + PIPE_WIDTH < BIRD_X) && !pipe.scored)) {
                    score += 1;
                    pipe.scored = true;
                }
            }
        }
    }

    // Represents pipe objects in the game, including location
    // of the pipe segment and scoring boolean.
    public static class Pipe {
        // Fields for defining a pipe segment and scoring properties
        public int x;
        public int gapStart;
        public int gapEnd;
        public boolean scored;

        // Construct a pipe segment and scoring properties with specified start coordinates
        public Pipe(int x, int gapStart, int gapEnd) {
            this.x = x;
            this.gapStart = gapStart;
            this.gapEnd = gapEnd;
            this.scored = false;
        }
    }
}