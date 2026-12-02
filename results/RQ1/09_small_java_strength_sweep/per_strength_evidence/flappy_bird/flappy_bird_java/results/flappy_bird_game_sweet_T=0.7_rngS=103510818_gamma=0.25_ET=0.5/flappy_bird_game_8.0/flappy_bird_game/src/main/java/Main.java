
import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        // Construct a Game, simulate a small self-contained demonstration, and return immediately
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

        // Calculate bird and any pipe position according to their speed or force
        private void applyMovement() {
            birdY += vy;
        }

        // Decrement the x-value (simulate the pipe moving to the left)
        private void movePipes() {
            for (Pipe pipe : pipes) {
                pipe.x -= SPEED;
            }
        }

        // Check collisions of the bird and any pipe present within the scene
        private void checkCollisions() {
            for (Pipe pipe : pipes) {
                // Check inclusive boundary
                if (((pipe.x <= BIRD_X) && (BIRD_X <= pip exWidth + pipe.x)) &&
                    ((BIRD_Y < pipe.gapStart) || (BIRD_Y > pipe.gapEnd))) {
                    gameOver = true;
                    break;
                }
            }
        }

        // Check the bird crosses the pipe trailing edge in order to assign score if applicable
        private void updateScore() {
            for (Pipe pipe : pipes) {
                if (((pipe.x + PIPE_WIDTH < BIRD_X) && !pipe.scored) && !gameOver) {
                    score++;
                    pipe.scored = true;
                }
            }
        }

        // Method returning X-coordinate of the bird. This value stays the same since horizontal movements
        // of the bird is omitted
        public int getBirdX() {
            return BIRD_X;
        }

        // Method returning Y-coordinate of the bird. This value might increase as the bird falls due to
        // gravity unless a flap command was invoked
        public int getBirdY() {
            return birdY;
        }

        // Method returning a bird`s instantaneous vertical movement vector in a frame of the world (ticks),
        // this might increase as the bird falls due to gravity unless a flap command was invoked
        public int getVy() {
            return vy;
        }

        // Method returning total game score. This value might increase as the bird crosses the pipe trailing edges
        public int getScore() {
            return score;
        }

        // Method returning a state whether a bird is collided (false) against any pipe or fallen to ground level.
        // This value might become true if any above conditions met, otherwise should remain false during the bird`s movement.
        public boolean isGameOver() {
            return gameOver;
        }

        // Method adding Pipe on to array list, this pipe can be assigned X-coordinate, starting vertical edge,
        // end vertical edge values.
        public void addPipeAt(int x, int gapStart, int gapEnd) {
            pipe.add(new Pipe(x, gapStart, gapEnd));
        }

        // Method returning total game pipes present within the scene.
        public int getPipeCount() {
            return pipes.size();
        }


        // Represents pipe within the scene.
        public static class Pipe {
            public int x;
            public int gapStart;
            public int gapEnd;
            public boolean scored;

            pipe(int x, int gapStart, int gapEnd) {
                this.x = x;
                this.gapStart = gapStart;
                this.gapEnd = gapEnd;
                this.scored = false;
            }
        }
    }
}