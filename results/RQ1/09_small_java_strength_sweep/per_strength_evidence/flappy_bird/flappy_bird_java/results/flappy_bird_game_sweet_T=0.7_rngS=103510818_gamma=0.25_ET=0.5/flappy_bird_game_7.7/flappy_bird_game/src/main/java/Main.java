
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

        // Method to handle the passing of time ticks
        public void tick() {
            applyGravity();
            applyMovement();
            movePipes();
            checkCollision();
            updateScore();
        }

        // Method to return the bird's X-coordinate
        public int getBirdX() {
            return BIRD_X;
        }

        // Method to return the bird's Y-coordinate
        public int getBirdY() {
            return this.birdY;
        }

        // Method to return the bird's vertical velocity
        public int getVy() {
            return this.vy;
        }

        // Method to return the player's score
        public int getScore() {
            return this.score;
        }

        // Method to check if the game is over
        public boolean isGameOver() {
            return this.gameOver;
        }

        // Method to add a pipe with specified start and end gap positions
        public void addPipeAt(int x, int gapStart, int gapEnd) {
           _pipe.Add(new Pipe(x, gapStart, gapEnd));
        }

        // Method to return the number of pipes
        public int getPipeCount() {
            return this.pipes.size();
        }

        // Method to apply gravity affect
        private void applyGravity() {
            this.vy += 1;
        }

        // Method to handle the bird and pipe position movements
        private void applyMovement() {
            this.birdY += this.vy;
        }

        // Method to move pipes to the left of the screen
        private void movePipes() {
            for (Pipe pipe : this.pipes) {
                pipe.x -= SPEED;
            }
        }

        // Method to check for bird and pipe intersection
        private void checkCollision() {
            for (Pipe pipe : this.pipes) {
                // Check vertical pipe intersection
                // Horizontal pipe intersection
                // Vertical space check for bird inside safe gap
                if (((pipe.x <= BIRD_X && BIRD_X <= pipe.x + PIPE_WIDTH) ||
                     (pipe.x <= BIRD_X + BIRD_X && BIRD_X + BIRD_X <= pipe.x + PIPE_WIDTH)) &&
                    (!(this.birdY >= pipe.gapStart && this.birdY <= pipe.gapEnd))) {
                    this.gameOver = true;
                    break;
                }
            }
        }

        // Method to check for scored conditions of the pipe passing 
        private void updateScore() {
            for (Pipe pipe : this.pipes) {
                if (!pipe.scored && pipe.x + PIPE_WIDTH < BIRD_X) {
                    pipe.scored = true;
                    this.score+=1;
                }
            }
        }


        // Method represents a pipe entity within the game, including location information of the pipe within the window, vertical positioning
        public static class Pipe {
            public int x;
            public int gapStart;
            public int gapEnd;
            public boolean scored;

            // constructor of the pipe with specified start point in X-coordinate, vertical positioning
            public Pipe(int x, int gapStart, int gapEnd) {
                this.x = x;
                this.gapStart = gapStart;
                this.gapEnd = gapEnd;
                this.scored = false;
            }
        }
    }
}