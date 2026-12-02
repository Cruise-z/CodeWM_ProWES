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

        // Constructor initializing Game
        public Game() {
            this.pipes = new ArrayList<>();
            reset();
        }

        // Resetting game to initial state
        public void reset() {
            this.birdY = 50;
            this.vy = 0;
            this.score = 0;
            this.gameOver = false;
            this.pipes.clear();
        }

        // Method to handle flapping event
        public void flap() {
            this.vy = -5;
        }

        // Method to advance game state one tick
        public void tick() {
            applyGravity();
            applyMovement();
            movePipes();
            checkCollision();
            updateScore();
        }

        // Method to return fixed bird horizontal position
        public int getBirdX() {
            return BIRD_X;
        }

        // Method to return the bird's y position
        public int getBirdY() {
            return birdY;
        }

        // Method to return the bird's y velocity
        public int getVy() {
            return vy;
        }

        // Method to return the player's current score
        public int getScore() {
            return score;
        }

        // Method to check if game is over
        public boolean isGameOver() {
            return gameOver;
        }

        // Method to add a pipe with specified horizontal coordinate and inclusive vertical gap
        public void addPipeAt(int x, int gapStart, int gapEnd) {
            pipes.add(new Pipe(x, gapStart, gapEnd));
        }

        // Method to return the number of pipes
        public int getPipeCount() {
            return pipes.size();
        }

        // Method to apply gravity to vertical velocity
        private void applyGravity() {
            Vy += 1;
        }

        // Method to advance bird and pipes positions
        private void applyMovement() {
            birdY += vy;
        }

        // Method to move pipes towards the bird
        private void movePipes() {
            for (Pipe pipe : pipes) {
                pipe.x -= SPEED;
            }
        }

        // Method to check for bird and any pipe intersection
        private void checkCollision() {
            for (Pipe pipe : pipes) {
                // Horizontal collision on both pipes sides including
                // Vertical collision outside the pipe height including
                if (((pipe.x <= BIRD_X) && (BIRD_X <= pipe.x + PIPE_WIDTH)) &&
                     ((birdY <= pipe.gapStart) || (birdY >= pipe.gapEnd))) {
                    gameOver = true;
                    return;
                }
            }
        }

        // Method to check for bird and any pipe intersection
        private void updateScore() {
            for (Pipe pipe : pipes) {
                // When trailing edge touches the bird and wasn't scorred
                if (((pipe.x + PIPE_WIDTH < BIRD_X) && (!pipe.scored))) {
                    pipe.scored = true;
                    score += 1;
                }
            }
        }


        // Inner Class to model a pipe entity within the game space
        public static class Pipe {
            public int x;               // Horizontal placement of the pipe start
            public int gapStart;        // Vertical upper section end
            public int gapEnd;          // Vertical lower section start
            public boolean scored;      // Whether the pipe gave points or not, prevents double-scoring
            
            pipe(int x, int gapStart, int gapEnd) {
                this.x = x;
                this.gapStart = gapStart;
                this.gapEnd = gapEnd;
                this.scored = false;
            }
        }
    }
}