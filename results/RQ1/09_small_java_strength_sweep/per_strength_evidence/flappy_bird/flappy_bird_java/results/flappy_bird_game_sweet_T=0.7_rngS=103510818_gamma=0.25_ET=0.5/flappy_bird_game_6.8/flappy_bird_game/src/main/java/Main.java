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
            applyMovement();
            movePipes();
            checkCollisions();
            updateScore();
        }

        // Increase vertical velocity by 1 to simulate gravity pulling the bird down
        private void applyGravity() {
            vy++;
        }

        // Update the bird's y position based on its current y and vy velocities
        private void applyMovement() {
            birdY += vy;
        }

        // Decrement the x of the pipe position, simulate horizontal movement
        private void movePipes() {
            for (Pipe pipe : pipes) {
                pipe.x -= SPEED;
            }
        }

        // Check collisions of the bird and any pipe within the pipe collection
        private void checkCollisions() {
            for (Pipe pipe : pipes) {
                // Check collision horizontally (inclusive)
                if (pipe.x <= BIRD_X && BIRD_X <= pipe.x + PIPE_WIDTH - 1) {
                    // Check collision vertically (inclusive)
                    if (birdY < pipe.gapStart || birdY > pipe.gapEnd) {
                        gameOver = true;
                    }
                }
            }
        }

        // Checks whether a pipe can be added a point since a pipe just moved past a bird and wasn't flagged earlier
        private void updateScore() {
            for (Pipe pipe : pipes) {
                // Check the pipe trailing edge has exactly moved past a bird and isn't flagged earlier, add points and marked as flagged/scored
                if (!pipe.scored && pipe.x + PIPE_WIDTH < BIRD_X) {
                    score++;
                    pipe.scored = true;
                }
            }
        }

        // Method adding Pipe on screen, simulate incoming new pipes into play, parameters include gap of pipes
        public void addPipeAt(int x, int gapStart, int gapEnd) {
            pipes.add(new Pipe(x, gapStart, gapEnd));
        }

        // Method returning a bird horizontal coordinate
        public int getBirdX() {
            return BIRD_X;
        }

        // Method returning a bird vertical coordinate
        public int getBirdY() {
            return birdY;
        }

        // Method returning a bird y velocity (vertical momentum)
        public int getVy() {
            return vy;
        }

        // Method returning a bird y highscore during the round play, number increase based on successful passing between pipes
        public int getScore() {
            return score;
        }

        // Method returning a true if game has crashed/over or false otherwise
        public boolean isGameOver() {
            return gameOver;
        }

        // Method returning a pipe size on screen, number increase based on incoming new pipes into play, number size decrease as the pipe move past a bird and disappear out off screen.
        public int getPipeCount() {
            return pipes.size();
        }


        // A class for holding a pipe state (x location on screen, vertical gap size to safely cross, whether a bird crossed it or not to earn the point)
        public static class Pipe {
            public int x;
            public int gapStart;
            public int gapEnd;
            public boolean scored;

            // Method initializing new state pipe with location on screen, vertical gap size to safely cross, whether a bird crossed it or not to earn the point set default value to false for scored.
            public Pipe(int x, int gapStart, int gapEnd) {
                this.x = x;
                this.gapStart = gapStart;
                this.gapEnd = gapEnd;
                this.scored = false;
            }
        }
    }
}