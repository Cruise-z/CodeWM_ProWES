import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        // Construct a Game object (ensuring its initial state), then demonstrate its lifecycle through deterministic method calls, followed by destruction.
        Game game = new Game();
        // Example demo ticks
        game.tick();
        game.tick();
        game.tick();
        // Example demo reset
        game.reset();
    }

    public static class Game {
        private int birdX;    // Always fixed at 5
        private int birdY;
        private int vy;
        private int score;
        private boolean gameOver;
        private final List<Pipe> pipes;
        private static final int PIPE_WIDTH = 2;
        private static final int SPEED = 1;

        public Game() {
            this.pipes = new ArrayList<>();
            reset();
        }

        public void reset() {
            this.birdX = 5;
            this.birdY = 50;
            this.vy = 0;
            this.score = 0;
            this.gameOver = false;
            this.pipes.clear();
        }

        public void flap() {
            this.vy = -5;
        }

        public void tick() {
            applyGravity();
            applyMovement();
            movePipes();
            checkCollision();
            updateScore();
        }

        public int getBirdX() {
            return this.birdX;
        }

        public int getBirdY() {
            return this.birdY;
        }

        public int getVy() {
            return this.vy;
        }

        public int getScore() {
            return this.score;
        }

        public boolean isGameOver() {
            return this.gameOver;
        }

        public void addPipeAt(int x, int gapStart, int gapEnd) {
            pipes.add(new Pipe(x, gapStart, gapEnd));
        }

        public int getPipeCount() {
            return pipes.size();
        }

        private void applyGravity() {
            this.vy++;
        }

        private void applyMovement() {
            this.birdY += this.vy;
        }

        private void movePipes() {
            for (Pipe pipe : pipes) {
                pipe.x -= SPEED;
            }
        }

        private void checkCollision() {
            for (Pipe pipe : pipes) {
                // Checking for vertical inclusive boundary
                if (this.birdY >= pipe.gapEnd || this.birdY <= pipe.gapStart) {
                    // Checking for horizontal inclusive boundary
                    if (this.birdX >= pipe.x && this.birdX <= pipe.x + PIPE_WIDTH) {
                        this.gameOver = true;
                        return;
                    }
                }
            }
        }

        private void updateScore() {
            if (!gameOver) {
                for (Pipe pipe : pipes) {
                    if (this.birdX == pipe.x + PIPE_WIDTH && !pipe.scored) {
                        this.score++;
                        pipe.scored = true;
                    }
                }
            }
        }
    }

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