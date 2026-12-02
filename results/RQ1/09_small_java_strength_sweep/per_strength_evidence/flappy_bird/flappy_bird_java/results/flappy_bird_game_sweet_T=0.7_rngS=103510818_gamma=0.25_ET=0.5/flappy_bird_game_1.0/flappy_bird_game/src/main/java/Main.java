import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        // No IO or GUI, simply construct a Game and demonstrate a few ticks
        Game game = new Game();
        game.tick(); // Example tick
        game.flap();
        game.tick(); // Example tick after flap
    }

    public static class Game {
        public static final int BIRD_X = 5;
        public static final int INITIAL_BIRD_Y = 50;
        public static final int INITIAL_VY = 0;
        public static final int GRAVITY = 1;
        public static final int PIPE_WIDTH = 2;
        public static final int SPEED = 1;

        private final List<Pipe> pipes = new ArrayList<>();
        private int birdY;
        private int vy;
        private int score;
        private boolean gameOver;

        public Game() {
            reset();
        }

        public void reset() {
            birdY = INITIAL_BIRD_Y;
            vy = INITIAL_VY;
            score = 0;
            gameOver = false;
            pipes.clear();
        }

        public void flap() {
            vy = -5;
        }

        public void tick() {
            if (gameOver) {
                return;
            }
            tickGravityMove();
            movePipes();
            checkCollision();
            updateScore();
        }

        public int getBirdX() {
            return BIRD_X;
        }

        public int getBirdY() {
            return birdY;
        }

        public int getVy() {
            return vy;
        }

        public int getScore() {
            return score;
        }

        public boolean isGameOver() {
            return gameOver;
        }

        public void addPipeAt(int x, int gapStart, int gapEnd) {
            pipes.add(new Pipe(x, gapStart, gapEnd));
        }

        public int getPipeCount() {
            return pipes.size();
        }

        private void tickGravityMove() {
            vy += GRAVITY;
            birdY += vy;
        }

        private void movePipes() {
            for (Pipe pipe : pipes) {
                pipe.x -= SPEED;
            }
        }

        private void checkCollision() {
            for (Pipe pipe : pipes) {
                int pipeLeft = pipe.x;
                int pipeRight = pipe.x + PIPE_WIDTH - 1;
                if (BIRD_X >= pipeLeft && BIRD_X <= pipeRight) {
                    if (birdY < pipe.gapStart || birdY > pipe.gapEnd) {
                        gameOver = true;
                    }
                }
            }
        }

        private void updateScore() {
            for (Pipe pipe : pipes) {
                if (!pipe.scored && pipe.x + PIPE_WIDTH < BIRD_X) {
                    score++;
                    pipe.scored = true;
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