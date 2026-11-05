/**
 * Game orchestrates the main game loop and manages all game entities.
 * This class handles the game lifecycle, including starting the game,
 * updating game state, and managing interactions between entities.
 */
public class Game {
    /** The bird entity in the game */
    private Bird bird;
    /** The pipe entity in the game */
    private Pipe pipe;
    /** Collision detector for checking collisions */
    private CollisionDetector collisionDetector;
    /** Score board for tracking the player's score */
    private ScoreBoard scoreBoard;
    
    /**
     * Constructs a new Game instance with default entities.
     */
    public Game() {
        this.bird = new Bird();
        this.pipe = new Pipe();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
    }
    
    /**
     * Starts the game loop.
     * This method initializes the game state and begins the main game loop.
     * In a real implementation, this would typically involve a loop that updates
     * the game state and renders the game.
     */
    public void startGame() {
        // Initialize game state
        pipe.generate(550); // Generate initial pipe with ground height of 550
        
        // Main game loop (simplified for this example)
        // In a real implementation, this would be a continuous loop
        // that updates the game state and checks for collisions
        bird.move();
        pipe.move();
        
        // Check for collisions
        boolean collision = collisionDetector.detectCollision(bird, pipe);
        
        // Update score if bird passes the pipe
        if (!collision && bird.getXPosition() > pipe.getXPosition() + pipe.getPipeWidth()) {
            scoreBoard.updateScore();
        }
        
        // Reset game if collision occurs
        if (collision) {
            scoreBoard.resetScore();
            pipe.generate(550);
        }
    }
}