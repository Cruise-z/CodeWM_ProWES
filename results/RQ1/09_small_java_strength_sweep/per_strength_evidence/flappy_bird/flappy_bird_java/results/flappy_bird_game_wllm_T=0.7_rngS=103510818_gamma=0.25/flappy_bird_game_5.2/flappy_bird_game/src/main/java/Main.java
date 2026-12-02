
import java.util.ArrayList;
import java.util.List;

class Main {
    public static void main(String[] args) {
        // No IO or external service usage
    }

    public static class Game {
        private static final int BIRD_X = 5;
        private static final int INITIAL_BIRD_Y = 50;
        private static final int INITIAL_VY = 0;
        private static final int INITIAL_SCORE = 0;
        private static final int GRAVITY = 1;
        private static final int SPEED = 1;
        private static final int PIPE_WIDTH = 2;

        private int birdY;
        private int vy;
        private int score;
        private boolean gameOver;
        private final List<Pipe> pipes;

        public Game() {
            this.pipes = new ArrayList<>();
            reset();
        }

        public void reset() {
            this.birdY = INITIAL_BIRD_Y;
            this.vy = INITIAL_VY;
            this.score = INITIAL_SCORE;
            this.gameOver = false;
            this.pipes.clear();
        }

        public void flap() {
            this.vy = -5;
        }

        public void tick() {
            if (isGameOver()) {
                return;
            }

            tickGravityAndMovement();
            movePipes();
            checkCollision();
            updateScore();
        }

        private void tickGravityAndMovement() {
            this.vy += GRAVITY;
            this.birdY += vy;
        }

        private void movePipes() {
            for (Pipe pipe : pipes) {
                pipe.x -= SPEED;
            }
        }

        private void checkCollision() {
            for (Pipe pipe : pipes) {
                // Check vertical inclusive range and horizontal inclusive range overlap
                if (((pipe.x <= BIRD_X) && ((BIRD_X) < pipe.x + PIPE_WIDTH)) &&
                    ((BIRD_Y < pipe.gapStart) || (BIRD_Y > pipe.gapEnd))) {
                    this.gameOver = true;
                    break;
                }
            }
        }

        private void updateScore() {
            for (Pipe pipe : pipes) {
                // Check pipe trailing edge has passed bird and wasn't scored yet
                if (((pipe.x + PIPE_WIDTH < BIRD_X)) && !pipe.scored) {
                    pipe.scored = true;
                    this.score++;
                    break;
                }
            }
        }

        public int getBirdX() {
            return BIRD_X;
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
            this.pipes.add(new Pipe(x, gapStart, gapEnd, false));
        }

        public int getPipeCount() {
            return this.pipes.size();
        }
    }

    public static class Pipe {
        public int x;
        public int gapStart;
        public int gapEnd;
        public boolean scored;

        public Pipe(int x, int gapStart, int gapEnd, boolean scored) {
            this.x = x;
            this.gapStart = gapStart;
            this.gapEnd = gapEnd;
            this.scored = scored;
        }
    }
}