/**
 * Game class orchestrates the main game loop and manages the state of the Flappy Bird game.
 * It coordinates between the bird, pipes, collision detection, and scoring systems.
 */
public class Game {
    
    /** The bird entity in the game */
    private Bird bird;
    
    /** The pipe entity in the game */
    private Pipe pipe;
    
    /** Collision detector for detecting collisions between bird and pipes */
    private CollisionDetector collisionDetector;
    
    /** Score board for managing the game score */
    private ScoreBoard scoreBoard;
    
    /** Flag indicating whether the game is running */
    private boolean isRunning;
    
    /** Default width of the screen */
    private static final int SCREEN_WIDTH = 400;
    
    /** Default height of the screen */
    private static final int SCREEN_HEIGHT = 400;
    
    /** Default ground height */
    private static final int GROUND_HEIGHT = 20;
    
    /**
     * Constructor initializes the game components.
     */
    public Game() {
        this.bird = new Bird();
        this.pipe = new Pipe();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        this.isRunning = false;
    }
    
    /**
     * Starts the game loop.
     * Initializes the game state and begins the main game execution.
     */
    public void startGame() {
        this.isRunning = true;
        
        // Initial pipe generation
        this.pipe.generate();
        
        // Game loop
        while (this.isRunning) {
            // Move the bird
            this.bird.move();
            
            // Move the pipe
            this.pipe.move();
            
            // Check if pipe is off screen, generate new pipe
            if (this.pipe.isOffScreen()) {
                this.pipe.generate();
            }
            
            // Check collision between bird and pipe
            if (this.collisionDetector.detectCollision(this.bird, this.pipe)) {
                this.isRunning = false;
                break;
            }
            
            // Check if bird hits the ground or ceiling
            if (this.bird.getYPosition() >= SCREEN_HEIGHT - GROUND_HEIGHT || 
                this.bird.getYPosition() <= 0) {
                this.isRunning = false;
                break;
            }
            
            // Update score when bird passes pipe
            if (!this.pipe.isPassed() && this.bird.getXPosition() > this.pipe.getXPosition() + this.pipe.getWidth()) {
                this.pipe.setPassed();
                this.scoreBoard.updateScore();
            }
            
            // For demonstration purposes, we'll add a small delay
            try {
                Thread.sleep(50);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
        
        // Print final score when game ends
        System.out.println("Game Over! Final Score: " + this.scoreBoard.getScore());
    }
}