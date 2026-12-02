import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        // Entry point that does nothing and simply returns
        Game game = new Game();
        game.tick(); // Example tick to demonstrate the game mechanics
        game.reset(); // Reset the game to its initial state
    }

    public static class Game {
        public static final int BIRD_X = 5;
        public static final int PIPE_WIDTH = 2;
        public static final int SPEED = 1;

        private int birdY;
        private int vy;
        private int score;
        private boolean gameOver;
        private final List<Pipe> pipes;

        public Game() {
            pipes = new ArrayList<>();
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
            if (!gameOver) {
                tickGravityMove();
                birdY += vy;
                movePipes();
                checkCollision();
                if (!gameOver) {
                    updateScore();
                }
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
            vy += 1;
        }

        private void movePipes() {
            for (Pipe pipe : pipes) {
                pipe.x -= SPEED;
            }
        }

        private void checkCollision() {
            for (Pipe pipe : pipes) {
                if (BIRD_X >= pipe.x && BIRD_X <= pipe.x + PIPE_WIDTH - 1) {
                    if (birdY < pipe.gapStart || birdY > pipe.gapEnd) {
                        gameOver = true;
                        return;
                    }
                }
            }
        }

        private void updateScore() {
            for (Pipe pipe : pipes) {
                if (pipe.x + PIPE_WIDTH - 1 == BIRD_X && !pipe.scored) {
                    score++;
                    pipe.scored = true;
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
}