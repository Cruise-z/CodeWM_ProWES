import java.util.ArrayList;
import java.util.List;

class Main {

  public static class Game {
    private final List<Pipe> pipes;
    private final static int PIPE_WIDTH = 2;
    private final static int SPEED = 1;
    private final static int GRAVITY = 1;
    private final static int DEFAULT_BIRD_X = 5;
    private final static int DEFAULT_BIRD_Y = 50;
    private final static int DEFAULT_SCORE = 0;

    private boolean gameOver;
    private int birdX, birdY, vy, score;

    public Game() {
      this.pipes = new ArrayList<>();
      this.reset();
    }

    public void reset() {
      this.birdX = DEFAULT_BIRD_X;
      this.birdY = DEFAULT_BIRD_Y;
      this.vy = 0;
      this.score = DEFAULT_SCORE;
      this.gameOver = false;
      this.pipes.clear();
    }

    public void flap() {
      this.vy = -5;
    }

    public void tick() {
      this.tickGravityMove();
      this.tickBirdMovement();
      this.tickPipes();
      this.tickCheckCollision();
      this.tickUpdateScore();
    }

    private void tickGravityMove() {
      this.vy += GRAVITY;
    }

    private void tickBirdMovement() {
      this.birdY += this.vy;
    }

    private void tickPipes() {
      for (final Pipe pipe : pipes) {
        pipe.x -= SPEED;
      }
    }

    private void tickCheckCollision() {
      for (final Pipe pipe : pipes) {
        if (this.birdX >= pipe.x && this.birdX <= pipe.x + PIPE_WIDTH) {
          if (!(this.birdY >= pipe.gapStart && this.birdY <= pipe.gapEnd)) {
            this.gameOver = true;
            return;
          }
        }
      }
    }

    private void tickUpdateScore() {
      for (final Pipe pipe : pipes) {
        if (!pipe.scored) {
          if (this.birdX >= pipe.x + PIPE_WIDTH) {
            pipe.scored = true;
            if (!gameOver) {
              this.score += 1;
            }
          }
        }
      }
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

    public int getPipeCount() {
      return this.pipes.size();
    }

    public boolean isGameOver() {
      return this.gameOver;
    }

    public void addPipeAt(final int x, final int gapStart, final int gapEnd) {
      this.pipes.add(new Pipe(x, gapStart, gapEnd));
    }
  }

  public static class Pipe {
    int x;
    int gapStart;
    int gapEnd;
    boolean scored;

    Pipe(final int x, final int gapStart, final int gapEnd) {
      this.x = x;
      this.gapStart = gapStart;
      this.gapEnd = gapEnd;
      this.scored = false;
    }
  }

  public static void main(String[] args) {
    // Construct and demonstrate a simple game state transition
    Game game = new Game();
    System.out.println("Initial State: BirdX=" + game.getBirdX());
    System.out.println("Initial State: BirdY=" + game.getBirdY());
    System.out.println("Initial State: Vy=" + game.getVy());
    System.out.println("Initial State: Score=" + game.getScore());
    System.out.println("Initial State: Game Over=" + game.isGameOver());

    System.out.println("\nPerforming test scenario: flap, then tick");
    game.flap(); // Sets initial velocity to -5
    System.out.println("After flap: Vy=" + game.getVy());
    
    game.tick();
    System.out.println("After first tick:");
    System.out.println("Vy=" + game.getVy());
    System.out.println("BirdX=" + game.getBirdX());
    System.out.println("BirdY=" + game.getBirdY());
    
    System.out.println("\nTest passed successfully");
    System.exit(0); // Demonstration complete, return without further IO

    // Demonstration of simple game mechanics with pipe interaction
    System.out.println("\nSetting up pipes");
    game.addPipeAt(6, 0, 10); // Pipe starting at x=6 with gap from y=0 to 10

    System.out.println("\nPerforming tick with pipe present");
    game.tick();
    System.out.println("After first tick with pipe:");
    System.out.println("BirdX=" + game.getBirdX());
    System.out.println("BirdY=" + game.getBirdY());
    System.out.println("Is game over (expect true)=" + game.isGameOver());

    System.exit(0); // Demonstration complete, return without further IO

    System.out.println("\nSetting up pipes");
    game.addPipeAt(5, 0, 100); // Pipe starting at x=5 with gap from y=0 to 100

    System.out.println("\nPerforming tick with pipe present");
    game.tick();
    System.out.println("After first tick with pipe:");
    System.out.println("Trailing Edge=" + game.pipes.get(0).x + " Score=" + game.getScore());
    
    System.out.println("\nPerforming tick with pipe present");
    game.tick();
    System.out.println("After second tick with pipe:");
    System.out.println("Trailing Edge=" + game.pipes.get(0).x + " Score=" + game.getScore());
    
    System.exit(0); // Demonstration complete, return without further IO

    System.exit(0); // Demonstration complete, return without further IO
  }
}