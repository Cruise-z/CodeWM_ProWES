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
    
    /** Flag indicating if the game is running */
    private boolean isRunning;
    
    /** Default width of the screen */
    private static final int SCREEN_WIDTH = 400;
    
    /** Default height of the screen */
    private static final int SCREEN_HEIGHT = 400;
    
    /** Default gap between top and bottom pipes */
    private static final int PIPE_GAP = 150;
    
    /** Default speed at which pipes move horizontally */
    private static final int PIPE_SPEED = 3;
    
    /** Default x position where pipes start */
    private static final int PIPE_START_X = 400;
    
    /** Default height of the top pipe */
    private static final int TOP_PIPE_HEIGHT = 200;
    
    /** Default height of the bottom pipe */
    private static final int BOTTOM_PIPE_HEIGHT = 200;
    
    /** Default jump force applied when the bird flaps */
    private static final int JUMP_FORCE = -10;
    
    /** Default gravity affecting the bird */
    private static final int GRAVITY = 1;
    
    /** Default x position of the bird */
    private static final int BIRD_X_POSITION = 100;
    
    /** Default y position of the bird */
    private static final int BIRD_Y_POSITION = 250;
    
    /** Default velocity of the bird */
    private static final int BIRD_DEFAULT_VELOCITY = 0;
    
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
        
        // Initialize pipe position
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
            }
            
            // Check collision
            if (this.collisionDetector.detectCollision(this.bird, this.pipe)) {
                // Game over logic would go here
                this.isRunning = false;
                break;
            }
            
            // Update score if bird passes pipe
            if (!this.pipe.isPassed() && this.bird.getXPosition() > this.pipe.getXPosition() + this.pipe.getWidth()) {
                this.pipe.setPassed();
                this.scoreBoard.updateScore();
            }
            
            // Add a small delay to control game speed (for demonstration purposes)
            try {
                Thread.sleep(50);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
}