/**
 * Game class orchestrates the main game loop and manages the state of all game components.
 * It coordinates between the bird, pipes, collision detection, and scoring systems.
 */
public class Game {
    
    /** The bird entity in the game */
    private Bird bird;
    
    /** The pipe entity in the game */
    private Pipe pipe;
    
    /** Collision detector for handling collision logic */
    private CollisionDetector collisionDetector;
    
    /** Score board for managing the game score */
    private ScoreBoard scoreBoard;
    
    /** Flag indicating if the game is running */
    private boolean isRunning;
    
    /** Default height of the game window */
    private static final int GAME_HEIGHT = 500;
    
    /** Default width of the game window */
    private static final int GAME_WIDTH = 400;
    
    /**
     * Constructor initializes all game components.
     */
    public Game() {
        this.bird = new Bird();
        this.pipe = new Pipe();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        this.isRunning = false;
    }
    
    /**
     * Starts the game loop and initializes the game state.
     */
    public void startGame() {
        this.isRunning = true;
        
        // Generate initial pipe
        this.pipe.generate();
        
        // Game loop
        while (this.isRunning) {
            // Move the bird
            this.bird.move();
            
            // Move the pipe
            this.pipe.move();
            
            // Check if pipe is off screen
            if (this.pipe.isOffScreen()) {
                // Generate new pipe
                this.pipe.generate();
                
                // Update score when pipe is passed
                this.scoreBoard.updateScore();
            }
            
            // Check if pipe has been passed by bird
            if (!this.pipe.isPassed() && this.pipe.getXPosition() + this.pipe.getWidth() < this.bird.getXPosition()) {
                this.pipe.markAsPassed();
                this.scoreBoard.updateScore();
            }
            
            // Check for collisions
            if (this.collisionDetector.detectCollision(this.bird, this.pipe)) {
                // Game over logic could be added here
                this.isRunning = false;
            }
            
            // Check if bird hits the ground or ceiling
            if (this.bird.getYPosition() >= GAME_HEIGHT || this.bird.getYPosition() <= 0) {
                this.isRunning = false;
            }
            
            // In a real implementation, this would include a small delay to control game speed
            try {
                Thread.sleep(50);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
}