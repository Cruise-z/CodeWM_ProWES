/**
 * Game class orchestrates the Flappy Bird game logic.
 * This class manages the game state and coordinates between different game components.
 */
public class Game {
    
    /** The bird in the game. */
    private Bird bird;
    
    /** The pipe in the game. */
    private Pipe pipe;
    
    /** The collision detector for checking collisions. */
    private CollisionDetector collisionDetector;
    
    /** The scoreboard for managing the game score. */
    private ScoreBoard scoreBoard;
    
    /** The game's running status. */
    private boolean isRunning;
    
    /** The screen height for boundary checks. */
    private static final int SCREEN_HEIGHT = 600;
    
    /** The initial y-position of the bird. */
    private static final double INITIAL_BIRD_Y = 250.0;
    
    /** The initial x-position of the pipe. */
    private static final double INITIAL_PIPE_X = 400.0;
    
    /**
     * Creates a new Game instance and initializes the game components.
     */
    public Game() {
        this.bird = new Bird(INITIAL_BIRD_Y);
        this.pipe = new Pipe(INITIAL_PIPE_X);
        this.collisionDetector = new CollisionDetector(bird, pipe);
        this.scoreBoard = new ScoreBoard();
        this.isRunning = false;
    }
    
    /**
     * Starts the Flappy Bird game loop.
     * This method orchestrates the game flow including bird movement, pipe movement,
     * collision detection, and score updates.
     */
    public void startGame() {
        isRunning = true;
        
        // Game loop
        while (isRunning) {
            // Move the bird
            bird.move();
            
            // Move the pipe
            pipe.move();
            
            // Generate a new pipe when the current one goes off screen
            if (pipe.isOffScreen()) {
                pipe.generate();
            }
            
            // Check for collisions
            if (collisionDetector.detectCollision()) {
                isRunning = false;
                break;
            }
            
            // Check if bird hits the ground or ceiling
            if (bird.getYPosition() >= SCREEN_HEIGHT - bird.getHeight() || 
                bird.getYPosition() <= 0) {
                isRunning = false;
                break;
            }
            
            // Update score when bird passes through pipe
            // Note: This is a simplified scoring mechanism for demonstration
            // In a real implementation, this would need more sophisticated logic
            // to detect when the bird actually passes through the pipe
            if (pipe.getXPosition() + pipe.getPipeWidth() < 50) {
                scoreBoard.updateScore();
            }
        }
    }
}