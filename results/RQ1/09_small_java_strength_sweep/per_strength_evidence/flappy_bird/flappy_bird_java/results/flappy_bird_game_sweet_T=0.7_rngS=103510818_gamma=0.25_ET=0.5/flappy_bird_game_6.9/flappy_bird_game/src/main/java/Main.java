import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        // Construct a Game, demonstrating operations in a controlled way with no IO or side effects.
        Game game = new Game();
        game.tick(); // Example method calls, demonstrating game mechanics.
        game.isGameOver(); // Example method calls, demonstrating game mechanics.
        game.getScore(); // Example method calls, demonstrating game mechanics.
    }

    public static class Game {
        // Fields for bird state (x, y), velocity (vy), score, game over state, and pipes
        private static final int BIRD_X = 5;
        private static final int INITIAL_BIRD_Y = 50;
        private static final int INITIAL_VY = 0;
        private static final int INITIAL_SCORE = 0;
        private static final int GRAVITY = 1;
        private static final int PIPE_WIDTH = 2;
        private static final int SPEED = 1;

        private int birdY;
        private int vy;
        private int score;
        private boolean gameOver;
        private List<Pipe> pipes;

        // Constructor initializing an empty pipe list and resetting to initial states using reset() method.
        public Game() {
            this.pipes = new ArrayList<>();
            reset();
        }

        // Method to reset game states to their initial states without affecting existing Game objects
        public void reset() {
            birdY = INITIAL_BIRD_Y;
            vy = INITIAL_VY;
            score = INITIAL_SCORE;
            gameOver = false;
            pipes.clear();
        }

        // Method simulating the bird flapping, which affects its initial downward velocity.
        public void flap() {
            vy = -5;
        }

        // Method simulating the passing of the game tick: applying gravity, updating the bird and pipes positions, handling collisions, and scoring as per protocol rules.
        public void tick() {
            applyGravity();
            updateBirdPosition();
            movePipes();
            checkCollision();
            updateScore();
        }

        // Method returning a bird's X-coordinate, which is constant
        public int getBirdX() {
            return BIRD_X;
        }

        // Method returning a bird's Y-coordinate, which is currently calculated
        public int getBirdY() {
            return birdY;
        }

        // Method returning a bird's y-velocity value (vertical direction velocity)
        public int getVy() {
            return vy;
        }

        // Method returning a bird's currently achieved score within the ongoing game session
        public int getScore() {
            return score;
        }

        // Method returning a true if game has already ended; false otherwise
        public boolean isGameOver() {
            return gameOver;
        }

        // Method adding a pipe with given X-coordinate, starting and ending height boundaries to form exclusive safe area within the pipe vertically
        public void addPipeAt(int x, int gapStart, int gapEnd) {
            pipes.add(new Pipe(x, gapStart, gapEnd));
        }

        // Method returning a pipe collection count currently active throughout the ongoing game session
        public int getPipeCount() {
            return pipes.size();
        }

        // Method simulating gravity pull on each call, which increases the bird's y-velocity value by a predetermined rate
        private void applyGravity() {
            vy += GRAVITY;
        }

        // Method updating the bird's y-location in space, factoring in its current y-velocity value to reflect real movement physics in-game
        private void updateBirdPosition() {
            birdY += vy;
        }

        // Method moving every existing pipe towards game bird over one unit in space on each call, replicating actual scrolling game mechanics seen
        private void movePipes() {
            for (Pipe pipe : pipes) {
                pipe.x -= SPEED;
            }
        }

        // Method evaluating a collision between the bird and any pipe present within the scene during the ongoing game session on each call, updating the state appropriately
        private void checkCollision() {
            for (Pipe pipe : pipes) {
                // Check vertical pipe boundary
                // Horizontal check for bird and pipe intersection
                // Vertical inclusive boundary calculation checking the bird is outside the pipe exclusion zone or safe area vertically
                if (((pipe.x <= BIRD_X) && (BIRD_X < pipe.x + PIPE_WIDTH)) &&
                     ((birdY < pipe.gapStart) || (birdY > pipe.gapEnd))) {
                    gameOver = true;
                    return;
                }
            }
        }

        // Method updating the player's cumulative score within the ongoing game session if appropriate criteria involving pipe passing have been fulfilled according to Flappy Bird game mechanics.
        private void updateScore() {
            for (Pipe pipe : pipes) {
                // Check bird crosses the pipe trailing edge exactly once
                if (((pipe.x + PIPE_WIDTH < BIRD_X) && !pipe.scored) && // trailing edge has entered bird territory previously
                    (!gameOver)) {                                    // still alive at the point in question, otherwise skip it (no point in scoring)

                    pipe.scored = true;
                    score += 1;
                }
            }
        }


        // Simple POJO for defining a pipe within the scene including location information (x) along with exclusion zone or safe area boundaries along y-plane for bird navigation.
        public static class Pipe {
            int x;
            int gapStart;
            int gapEnd;
            boolean scored;

            public Pipe(int x, int gapStart, int gapEnd) {
                this.x = x;
                this.gapStart = gapStart;
                this.gapEnd = gapEnd;
                this.scored = false;
            }
        }
    }
}