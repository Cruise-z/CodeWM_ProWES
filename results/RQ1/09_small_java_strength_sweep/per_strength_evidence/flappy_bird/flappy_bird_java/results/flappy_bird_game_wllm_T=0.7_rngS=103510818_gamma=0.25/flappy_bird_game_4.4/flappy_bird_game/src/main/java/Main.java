
import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        // Construct a Game object and immediately return; no IO or side effects.
        Game game = new Game();
    }

    public static class Game {
        // Fields for bird and game state
        private static final int BIRD_X = 5;
        private static final int INITIAL_BIRD_Y = 50;
        private static final int INITIAL_VY = 0;
        private static final int INITIAL_SCORE = 0;
        private static final int GRAVITY = 1;
        private static final int PIPE_WIDTH = 2;
        private static final int SPEED = 1;

        // Fields for game objects
        private int birdY;
        private int vy;
        private int score;
        private boolean gameOver;
        private List<Pipe> pipes;

        // Constructor initializes game state
        public Game() {
            pipes = new ArrayList<>();
            reset();
        }

        // Reset game to initial state
        public void reset() {
            birdY = INITIAL_BIRD_Y;
            vy = INITIAL_VY;
            score = INITIAL_SCORE;
            gameOver = false;
            pipes.clear();
        }

        // Method to handle flapping, which affects velocity immediately
        public void flap() {
            vy = -5;
        }

        // Method to advance game state one tick
        public void tick() {
            if (!gameOver) {
                tickGravityMove();
                birdY += vy;
                movePipes();
                checkCollision();
                updateScore();
            }
        }

        // Method to handle gravity movement
        private void tickGravityMove() {
            vy += GRAVITY;
        }

        // Method to handle movement of pipes
        private void movePipes() {
            for (Pipe pipe : pipes) {
                pipe.x -= SPEED;
            }
        }

        // Method to check for collisions with pipes
        private void checkCollision() {
            for (Pipe pipe : pipes) {
                // Check both top and bottom sections of the pipe
                if (((pipe.x <= BIRD_X) && (pipe.x + PIPE_WIDTH >= BIRD_X)) &&
                    ((birdY < pipe.gapStart) || (birdY > pipe.gapEnd))) {
                    gameOver = true;
                    break;
                }
            }
        }

        // Method to update score when appropriate pipes pass by the bird
        private void updateScore() {
            for (Pipe pipe : pipes) {
                // Check the pipe trailing edge against bird's X
                if (((pipe.x + PIPE_WIDTH < BIRD_X) && !pipe.scored) && !gameOver) {
                    pipe.scored = true;
                    score++;
                    break;
                }
            }
        }

        // Method to return the bird's X-coordinate, which is constant
        public int getBirdX() {
            return BIRD_X;
        }

        // Method to return the bird's Y-coordinate, which varies
        public int getBirdY() {
            return birdY;
        }

        // Method to return the bird's current vertical velocity (Vy)
        public int getVy() {
            return vy;
        }

        // Method to return the player's current score
        public int getScore() {
            return score;
        }

        // Method to return the state (whether the game has finished or not)
        public boolean isGameOver() {
            return gameOver;
        }

        // Method to add a pipe with specified horizontal position, lower edge height, upper edge height
        public void addPipeAt(int x, int gapStart, int gapEnd) {
            Pipe pipe = new Pipe(x, gapStart, gapEnd);
            pipes.add(pipe);
        }

        // Method to return the number of pipes present in the scene at a given point in time
        public int getPipeCount() {
            return pipes.size();
        }
    }

    public static class Pipe {
        // Fields for defining each pipe segment and scoring attributes
        public int x;
        public int gapStart;
        public int gapEnd;
        public boolean scored;

        // Constructor initializing individual pipe segment position, lower edge height, upper edge height
        public Pipe(int x, int gapStart, int gapEnd) {
            this.x = x;
            this.gapStart = gapStart;
            this.gapEnd = gapEnd;
            this.scored = false;
        }
    }
}