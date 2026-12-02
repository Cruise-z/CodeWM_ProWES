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

        // Constructor, must create a Game with documented initial states without any IO or side effect
        public Game() {
            this.pipes = new ArrayList<>();
            reset();
        }

        // Method to reset game states to their initial states
        public void reset() {
            this.birdY = 50;
            this.vy = 0;
            this.score = 0;
            this.gameOver = false;
            this.pipes.clear();
        }

        // Method to handle flapping, which affects velocity immediately
        public void flap() {
            this.vy = -5;
        }

        // Method tick advances to the next game tick according to documented order and logic
        public void tick() {
            applyGravity();
            applyMovement();
            movePipes();
            checkCollision();
            updateScore();
        }

        // Method returning X-coordinate of the bird. This value does not change over game states; always birds at x=5
        public int getBirdX() {
            return BIRD_X;
        }

        // Method returning Y-coordinate of the bird. This value updates on each call to tick() or other bird state modifications
        public int getBirdY() {
            return birdY;
        }

        // Method returning VY: the bird's y-vector velocity. This value updates on each call to tick() or other bird state modifications
        public int getVy() {
            return vy;
        }

        // Method returning total score. This value updates on each call to tick() or other bird state modifications
        public int getScore() {
            return score;
        }

        // Method returning a state whether bird is currently inside a collision scenario with one of pipes
        public boolean isGameOver() {
            return gameOver;
        }

        // Method adding PipeAt with specified arguments in a pipe collection, this pipe starts with specified Y values
        public void addPipeAt(int x, int gapStart, int gapEnd) {
            this.pipes.add(new Pipe(x, gapStart, gapEnd));
        }

        // Method returning a pipe collection count in a pipe collection, this pipe starts with specified Y values
        public int getPipeCount() {
            return this.pipes.size();
        }

        // Internals
        private void applyGravity() {
            this.vy += 1;
        }

        private void applyMovement() {
            this.birdY += this.vy;
        }

        private void movePipes() {
            for (Pipe pipe : this.pipes) {
                pipe.x -= SPEED;
            }
        }

        private void checkCollision() {
            for (Pipe pipe : this.pipes) {
                // Check collision on inclusive boundary
                if (((pipe.x <= BIRD_X) && (BIRD_X <= (pipe.x + PIPE_WIDTH)))
                        && ((BIRD_Y < pipe.gapStart) || (BIRD_Y > pipe.gapEnd))) {
                    this.gameOver = true;
                    return;
                }
            }
        }

        private void updateScore() {
            if (!this.gameOver) {
                for (Pipe pipe : this.pipes) {
                    if (((pipe.x + PIPE_WIDTH) == BIRD_X) && !pipe.scored) {
                        this.score += 1;
                        pipe.scored = true;
                    }
                }
            }
        }


        // inner nested public static class Pipe which represents a pipe entity inside a Game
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