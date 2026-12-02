import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        // Entry point that does nothing and simply returns
        Game game = new Game();
        game.tick(); // Example tick to demonstrate something happens
        game.reset(); // Reset the game to initial state
    }

    public static class Game {
        private final List<Pipe> pipes = new ArrayList<>();
        private int birdY;
        private int vy;
        private int score;
        private boolean gameOver;

        private static final int BIRD_X = 5;
        private static final int GRAVITY = 1;
        private static final int PIPE_WIDTH = 2;
        private static final int SPEED = 1;

        public Game() {
            reset();
        }

        public void reset() {
            birdY = 50;
            vy = 0;
            score = 0;
            gameOver = false;
            pipes.clear();
        }

        public void flap() {
            vy = -5;
        }

        public void tick() {
            tickGravityMove();
            movePipes();
            checkCollision();
            if (!gameOver) {
                updateScore();
            }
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
                if (pipe.x <= BIRD_X && pipe.x + PIPE_WIDTH >= BIRD_X) {
                    if (birdY < pipe.gapStart || birdY > pipe.gapEnd) {
                        gameOver = true;
                        break;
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