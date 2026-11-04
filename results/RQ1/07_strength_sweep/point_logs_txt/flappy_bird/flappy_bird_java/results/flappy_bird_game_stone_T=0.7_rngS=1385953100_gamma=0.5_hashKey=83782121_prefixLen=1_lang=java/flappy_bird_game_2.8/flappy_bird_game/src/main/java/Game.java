/**
 * Game orchestrates the main game loop and manages all game components.
 * This class handles the coordination between bird, pipes, collision detection, and scoring.
 */
public class Game {
    /** The bird entity in the game. */
    private Bird bird;
    
    /** The list of pipes currently in the game. */
    private java.util.List<Pipe> pipes;
    
    /** The collision detector for checking game collisions. */
    private CollisionDetector collisionDetector;
    
    /** The scoreboard for tracking the player's score. */
    private ScoreBoard scoreBoard;
    
    /** The interval at which new pipes are generated. */
    private static final int PIPE_GENERATION_INTERVAL = 150;
    
    /** The current frame count for pipe generation timing. */
    private int frameCount;
    
    /** Indicates whether the game is over. */
    private boolean gameOver;

    /**
     * Creates a new Game instance and initializes all game components.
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
     * Starts the main game loop.
     * This method controls the game flow and updates all game elements.
     */
    public void startGame() {
        // Initialize with a few pipes
        pipes.add(Pipe.generate());
        pipes.add(Pipe.generate());
        
        // Main game loop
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
                pipes.add(Pipe.generate());
            }
            
            // Remove pipes that are off-screen
            pipes.removeIf(Pipe::isOffScreen);
            
            // Check for collisions
            if (collisionDetector.detectCollision(bird, pipes)) {
                gameOver = true;
            }
            
            // Update the score
            scoreBoard.updateScore(pipes, 100); // Bird x-position is fixed at 100
            
            // For demonstration purposes, we'll print the score every 100 frames
            if (frameCount % 100 == 0) {
                System.out.println("Current Score: " + scoreBoard.getScore());
            }
            
            // Small delay to control game speed
            try {
                Thread.sleep(50);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
        
        System.out.println("Game Over! Final Score: " + scoreBoard.getScore());
    }
}