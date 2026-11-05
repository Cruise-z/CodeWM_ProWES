/**
 * Game orchestrates the main game loop and manages the game state.
 * This class coordinates between the bird, pipes, collision detection, and scoring.
 */
public class Game {
    
    /** The bird in the game */
    private Bird bird;
    
    /** The list of pipes in the game */
    private java.util.List<Pipe> pipes;
    
    /** The collision detector for checking collisions */
    private CollisionDetector collisionDetector;
    
    /** The scoreboard for tracking the player's score */
    private ScoreBoard scoreBoard;
    
    /** The game window height */
    private static final int GAME_HEIGHT = 400;
    
    /** The game window width */
    private static final int GAME_WIDTH = 400;
    
    /** The interval between pipe generations */
    private static final int PIPE_GENERATION_INTERVAL = 150;
    
    /** The current frame count */
    private int frameCount;
    
    /** Indicates if the game is over */
    private boolean gameOver;
    
    /**
     * Constructs a new Game object and initializes game components.
     */
    public Game() {
        this.bird = new Bird();
        this.pipes = new java.util.ArrayList<>();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        this.frameCount = 0;
        this.gameOver = false;
    }
    
    /**
     * Starts the game loop.
     * This method contains the core game logic and runs until the game is over.
     */
    public void startGame() {
        // Initialize the first pipe
        pipes.add(new Pipe(GAME_WIDTH));
        
        // Game loop
        while (!gameOver) {
            // Move the bird
            bird.move();
            
            // Move all pipes
            for (Pipe pipe : pipes) {
                pipe.move();
            }
            
            // Generate new pipes periodically
            frameCount++;
            if (frameCount % PIPE_GENERATION_INTERVAL == 0) {
                pipes.add(new Pipe(GAME_WIDTH));
            }
            
            // Remove off-screen pipes
            pipes.removeIf(Pipe::isOffScreen);
            
            // Check for collisions
            if (collisionDetector.detectCollision(bird, pipes)) {
                gameOver = true;
                break;
            }
            
            // Update the score
            scoreBoard.updateScore(pipes);
            
            // For demonstration purposes, we'll add a small delay
            try {
                Thread.sleep(50);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
        
        // Print final score
        System.out.println("Game Over! Final Score: " + scoreBoard.getScore());
    }
}