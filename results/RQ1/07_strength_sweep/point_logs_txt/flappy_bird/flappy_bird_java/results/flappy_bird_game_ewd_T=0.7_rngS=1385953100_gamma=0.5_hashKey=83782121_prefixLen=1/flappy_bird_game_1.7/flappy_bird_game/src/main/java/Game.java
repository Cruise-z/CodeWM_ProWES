/**
 * Game orchestrates the core game logic for Flappy Bird.
 * It manages the bird, pipes, collision detection, and scoring.
 */
public class Game {
    /** The bird entity in the game */
    private Bird bird;
    
    /** The list of pipes in the game */
    private java.util.List<Pipe> pipes;
    
    /** The collision detector for checking game collisions */
    private CollisionDetector collisionDetector;
    
    /** The scoreboard for tracking the player's score */
    private ScoreBoard scoreBoard;
    
    /** The ground Y coordinate for collision detection */
    private static final double GROUND_Y = 400.0;
    
    /** The initial X position for pipes */
    private static final double INITIAL_PIPE_X = 400.0;
    
    /** The gap between pipes */
    private static final int PIPE_GAP = 150;
    
    /** The pipe generation interval */
    private static final int PIPE_GENERATION_INTERVAL = 150;

    /**
     * Creates a new game instance with initialized components.
     */
    public Game() {
        this.bird = new Bird();
        this.pipes = new java.util.ArrayList<>();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
    }

    /**
     * Starts the game loop and manages game state.
     * This method handles the main game orchestration including:
     * - Bird movement
     * - Pipe generation and movement
     * - Collision detection
     * - Score updates
     */
    public void startGame() {
        // Initialize the first pipe
        pipes.add(new Pipe(INITIAL_PIPE_X));
        
        // Game loop simulation
        for (int i = 0; i < 1000; i++) { // Simulate 1000 game steps for demonstration
            // Move the bird
            bird.move();
            
            // Move all pipes
            for (Pipe pipe : pipes) {
                pipe.move();
            }
            
            // Generate new pipes periodically
            if (i % PIPE_GENERATION_INTERVAL == 0) {
                pipes.add(new Pipe(INITIAL_PIPE_X));
            }
            
            // Remove pipes that are off screen
            pipes.removeIf(Pipe::isOffScreen);
            
            // Check for collisions
            if (collisionDetector.detectCollision(bird, pipes.get(0), GROUND_Y)) {
                System.out.println("Game Over! Final Score: " + scoreBoard.getScore());
                break;
            }
            
            // Update score when passing pipes
            // For simplicity, we're assuming the first pipe is the one being passed
            if (pipes.size() > 0 && pipes.get(0).getX() + pipes.get(0).getWidth() < 0) {
                scoreBoard.updateScore();
            }
        }
    }
}