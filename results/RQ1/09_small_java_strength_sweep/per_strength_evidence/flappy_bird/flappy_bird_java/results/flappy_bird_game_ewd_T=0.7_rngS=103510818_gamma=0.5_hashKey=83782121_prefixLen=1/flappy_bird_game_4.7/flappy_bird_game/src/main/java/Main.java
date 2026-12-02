import java.util.ArrayList;
import java.util.List;

class Main {

  public static class Game {
    private final List<Pipe> pipes;
    private final int PIPE_WIDTH;
    private final int SPEED;
    private final int birdX;  // Fixed x coordinate for the bird
    private int birdY;  // y-coordinate of the bird
    private int vy;     // vertical velocity of the bird
    private int score;  // current game score
    private boolean gameOver;  // flag for if the game is over

    public Game() {
      this.PIPE_WIDTH = 2;
      this.SPEED = 1;
      this.birdX = 5;  // fixed x coordinate for the bird
      this.pipes = new ArrayList<>();
      reset();
    }

    public void reset() {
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
      tickGravityMove();
      birdY += vy;
      movePipes();
      checkCollision();
      updateScore();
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

    public void addPipeAt(final int x, final int gapStart, final int gapEnd) {
      pipes.add(new Pipe(x, gapStart, gapEnd));
    }

    public int getPipeCount() {
      return pipes.size();
    }

    private void tickGravityMove() {
      vy += 1;  // apply gravity
    }

    private void movePipes() {
      for (final Pipe pipe : pipes) {
        pipe.x -= SPEED;
      }
    }

    private void checkCollision() {
      for (final Pipe pipe : pipes) {
        if (birdY < pipe.gapStart || birdY > pipe.gapEnd && birdX >= pipe.x && birdX <= pipe.x + PIPE_WIDTH) {
          gameOver = true;
          return;  // if a collision is detected, set the gameOver flag and exit
        }
      }
    }

    private void updateScore() {
      for (final Pipe pipe : pipes) {
        if (pipe.x <= birdX && birdX <= pipe.x + PIPE_WIDTH) {
          if (!pipe.scored) {
            score += 1;  // increase score only once for the pipe's passage
            pipe.setScored(true);
          }
          break;  // once we find the pipe that affects score, there is no need to check others
        }
      }
    }
  }

  public static class Pipe {
    int x;          // horizontal position (left edge)
    int gapStart;   // vertical start of gap
    int gapEnd;     // vertical end of gap
    boolean scored;

    Pipe(final int x, final int gapStart, final int gapEnd) {
      this.x = x;
      this.gapStart = gapStart;
      this.gapEnd = gapEnd;
      this.scored = false;
    }

    public void setScored(final boolean scored) {
      this.scored = scored;
    }
  }

  public static void main(final String[] args) {
    // Construct and demonstrate a Game instance without any user input
    final Game game = new Game();
    // Example demonstration, not part of tests
    game.addPipeAt(12, 12, 14);
    for (int i = 0; i < 12; ++i) {
      game.tick();
    }
    System.out.println(game.getScore());
  }
}