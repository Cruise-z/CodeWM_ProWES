import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        // Construct a Game object and run a tiny self-contained demonstration
        Game game = new Game();
        game.tick(); // Example tick to ensure everything runs smoothly
    }

    public static class Game {
        private int birdX;
        private int birdY;
        private int vy;
        private int score;
        private boolean gameOver;
        private List<Pipe> pipes;
        private static final int PIPE_WIDTH = 2;
        private static final int SPEED = 1;

        public Game() {
            pipes = new ArrayList<>();
            reset();
        }

        public void reset() {
            birdX = 5;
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
                movePipes();
                checkCollision();
                updateScore();
            }
        }

        public int getBirdX() {
            return birdX;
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
            vy++;
            birdY += vy;
        }

        private void movePipes() {
            for (Pipe pipe : pipes) {
                pipe.x -= SPEED;
            }
        }

        private void checkCollision() {
            for (Pipe pipe : pipes) {
                // Checking for horizontal overlap
                if (birdX >= pipe.x && birdX <= pipe.x + PIPE_WIDTH - 1) {
                    // Checking for vertical overlap outside the gap
                    if (birdY < pipe.gapStart || birdY > pipe.gapEnd) {
                        gameOver = true;
                    }
                }
            }
        }

        private void updateScore() {
            for (Pipe pipe : pipes) {
                // Checking if the pipe has passed the bird and hasn't been scored yet
                if (pipe.x + PIPE_WIDTH - 1 == birdX && !pipe.scored) {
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