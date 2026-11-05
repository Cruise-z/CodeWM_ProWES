/**
 * Game orchestrates the main game loop and manages all game entities.
 * This class handles the game lifecycle, including bird movement, pipe management,
 * collision detection, and score updates.
 */
public class Game {
    /** The bird in the game */
    private Bird bird;
    
    /** The pipes in the game */
    private java.util.List<Pipe> pipes;
    
    /** Collision detector for checking collisions */
    private CollisionDetector collisionDetector;
    
    /** Score board for tracking the player's score */
    private ScoreBoard scoreBoard;
    
    /** Flag indicating if the game is running */
    private boolean isRunning;
    
    /** Default width of the game window */
    private static final int WINDOW_WIDTH = 800;
    
    /** Default height of the game window */
    private static final int WINDOW_HEIGHT = 600;
    
    /** Default interval for generating new pipes */
    private static final int PIPE_GENERATION_INTERVAL = 150;
    
    /** Counter for pipe generation */
    private int pipeGenerationCounter;
    
    /**
     * Constructor initializes the game components.
     */
    public Game() {
        this.bird = new Bird();
        this.pipes = new java.util.ArrayList<>();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        this.isRunning = false;
        this.pipeGenerationCounter = 0;
    }
    
    /**
     * Starts the game loop.
     * Initializes the game state and begins the game execution.
     */
    public void startGame() {
        isRunning = true;
        
        // Initialize the first pipe
        pipes.add(Pipe.generate(WINDOW_WIDTH));
        
        // Main game loop
        while (isRunning) {
            // Move the bird
            bird.move();
            
            // Move all pipes
            for (Pipe pipe : pipes) {
                pipe.move();
            }
            
            // Generate new pipes at intervals
            pipeGenerationCounter++;
            if (pipeGenerationCounter >= PIPE_GENERATION_INTERVAL) {
                pipes.add(Pipe.generate(WINDOW_WIDTH));
                pipeGenerationCounter = 0;
            }
            
            // Remove pipes that are off screen
            pipes.removeIf(Pipe::isOffScreen);
            
            // Check for collisions
            for (Pipe pipe : pipes) {
                if (collisionDetector.detectCollision(bird, pipe)) {
                    isRunning = false;
                    break;
                }
                
                // Update score when bird passes a pipe
                if (pipe.isPassedBird(bird.getXPosition())) {
                    scoreBoard.updateScore();
                }
            }
            
            // Check if bird hits the ground or ceiling
            if (bird.getYPosition() >= WINDOW_HEIGHT - Bird.class.getDeclaredFields().length * 10 || 
                bird.getYPosition() <= 0) {
                isRunning = false;
            }
            
            // Simulate game tick delay (for demonstration purposes)
            try {
                Thread.sleep(16); // ~60 FPS
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
        
        System.out.println("Game Over! Final Score: " + scoreBoard.getScore());
    }
}