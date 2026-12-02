import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        Game game = new Game();
        // Demonstration sequence
        game.addPipeAt(5, 0, 100);
        game.tick(); // First tick
        game.tick(); // Second tick
        // End of demonstration
        // Main does not print or interact with the environment
    }

    public static class Game {
        private final List<Pipe> pipes = new ArrayList<>();
        private int birdX = 5;
        private int birdY = 50;
        private int vy = 0;
        private int score = 0;
        private boolean gameOver = false;
        private static final int PIPE_WIDTH = 2;
        private static final int SPEED = 1;

        public Game() {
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
                tickUpdatePosition();
                tickPipeMovement();
                tickCheckCollision();
                tickUpdateScore();
            }
        }

        private void tickGravityMove() {
            vy += 1;
        }

        private void tickUpdatePosition() {
            birdY += vy;
        }

        private void tickPipeMovement() {
            for (int i = pipes.size() - 1; i >= 0; i--) {
                Pipe pipe = pipes.get(i);
                pipe.move(SPEED);
                if (pipe.trailingEdge() < birdX) {
                    pipes.remove(i);
                }
            }
        }

        private void tickCheckCollision() {
            for (Pipe pipe : pipes) {
                if (pipe.collidesWith(birdY, birdX, birdX, birdX + 1)) {
                    gameOver = true;
                    break;
                }
            }
        }

        private void tickUpdateScore() {
            for (Pipe pipe : pipes) {
                if (pipe.canScoreAtBirdX(birdX, birdX + 1) && !pipe.scored) {
                    pipe.scored = true;
                    score++;
                }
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

    }

    public static class Pipe {
        public int x;
        public final int gapStart;
        public final int gapEnd;
        public boolean scored;

        public Pipe(int x, int gapStart, int gapEnd) {
            this.x = x;
            this.gapStart = gapStart;
            this.gapEnd = gapEnd;
            this.scored = false;
        }

        public void move(int amount) {
            x -= amount;
        }

        public int trailingEdge() {
            return x - 1;
        }

        public boolean collidesWith(int y1, int y2, int birdX1, int birdX2) {
            return y1 > gapEnd || y2 < gapStart || (birdX1 <= this.x + PIPE_WIDTH && birdX1 >= this.x - 1);
        }

        public boolean canScoreAtBirdX(int birdX1, int birdX2) {
            return trailingEdge() == birdX1 - 1 && !scored;
        }
    }
}