/**
 * Game class orchestrates the main game loop and manages the state of all game components.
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
    
    /** Default screen height for boundary checking */
    private static final int SCREEN_HEIGHT = 500;
    
    /** Default screen width for boundary checking */
    private static final int SCREEN_WIDTH = 400;
    
    /**
     * Constructor initializes all game components
     */
    public Game() {
        this.bird = new Bird();
        this.pipe = new Pipe();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        this.isRunning = false;
    }
    
    /**
     * Starts the game loop
     */
    public void startGame() {
        this.isRunning = true;
        
        // Game loop
        while (this.isRunning) {
            // Move the bird
            this.bird.move();
            
            // Move the pipe
            this.pipe.move();
            
            // Generate new pipe when current one goes off-screen
            if (this.pipe.getXPosition() + this.pipe.getWidth() < 0) {
                this.pipe.generate();
            }
            
            // Check for collisions
            if (this.collisionDetector.detectCollision(this.bird, this.pipe)) {
                this.isRunning = false;
                break;
            }
            
            // Update score when bird passes pipe
            if (!this.pipe.isPassed() && this.bird.getXPosition() > this.pipe.getXPosition() + this.pipe.getWidth()) {
                this.pipe.markAsPassed();
                this.scoreBoard.updateScore();
            }
            
            // Check if bird hits the ground or ceiling
            if (this.bird.getYPosition() >= SCREEN_HEIGHT || this.bird.getYPosition() <= 0) {
                this.isRunning = false;
                break;
            }
            
            // Add a small delay to control game speed (simulating game loop timing)
            try {
                Thread.sleep(20);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
        
        // Print final score when game ends
        System.out.println("Game Over! Final Score: " + this.scoreBoard.getScore());
    }
}