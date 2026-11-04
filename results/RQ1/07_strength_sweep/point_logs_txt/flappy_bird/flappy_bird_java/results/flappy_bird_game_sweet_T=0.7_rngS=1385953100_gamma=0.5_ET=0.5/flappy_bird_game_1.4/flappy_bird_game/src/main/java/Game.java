/**
 * Game orchestrates the main game loop and manages all game entities.
 * This class coordinates the bird, pipes, collision detection, and scoring.
 */
public class Game {
    /** The bird in the game */
    private Bird bird;
    /** The pipe obstacle in the game */
    private Pipe pipe;
    /** Collision detector for detecting collisions */
    private CollisionDetector collisionDetector;
    /** Score board for managing the game score */
    private ScoreBoard scoreBoard;
    
    /**
     * Constructs a new Game instance with default game entities.
     */
    public Game() {
        this.bird = new Bird();
        this.pipe = new Pipe();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
    }
    
    /**
     * Starts the game loop.
     * This method initializes the game state and begins the game cycle.
     */
    public void startGame() {
        // Initialize the game state
        bird = new Bird();
        pipe = new Pipe();
        scoreBoard.resetScore();
        
        // Game loop would typically run here with a timer or scheduler
        // For this implementation, we'll simulate a simple game flow
        
        // Move the bird
        bird.move();
        
        // Move the pipe
        pipe.move();
        
        // Generate a new pipe if needed
        if (pipe.getXPosition() < -pipe.getWidth()) {
            pipe.generate();
        }
        
        // Check for collisions
        boolean collision = collisionDetector.detectCollision(bird, pipe);
        
        // Update score if bird passes the pipe
        if (!pipe.isPassed() && bird.getXPosition() > pipe.getXPosition() + pipe.getWidth()) {
            scoreBoard.updateScore();
            pipe.setPassed();
        }
        
        // In a real game, this would continue until game over condition
        // For now, we'll just demonstrate the basic flow
    }
}