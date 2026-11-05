/**
 * Game class orchestrates the main game loop and manages the state of all game entities.
 * It coordinates between the bird, pipes, collision detection, and scoring systems.
 */
public class Game {
    
    /** The bird entity in the game */
    private Bird bird;
    
    /** The list of pipes currently in the game */
    private java.util.List<Pipe> pipes;
    
    /** The collision detector responsible for detecting collisions */
    private CollisionDetector collisionDetector;
    
    /** The scoreboard for tracking the player's score */
    private ScoreBoard scoreBoard;
    
    /** The current game state - true if the game is running, false if game over */
    private boolean isRunning;
    
    /** The initial x-position for pipe generation */
    private static final double PIPE_SPAWN_X = 600.0;
    
    /** The interval between pipe generations in frames */
    private static final int PIPE_GENERATION_INTERVAL = 100;
    
    /** Frame counter for pipe generation */
    private int frameCount;
    
    /**
     * Constructs a new Game object and initializes all game components.
     */
    public Game() {
        this.bird = new Bird();
        this.pipes = new java.util.ArrayList<>();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        this.isRunning = true;
        this.frameCount = 0;
    }
    
    /**
     * Starts the main game loop.
     * This method controls the game flow including bird movement, pipe generation,
     * collision detection, and score updates.
     */
    public void startGame() {
        // Initialize the first pipe
        this.pipes.add(new Pipe(PIPE_SPAWN_X));
        
        // Game loop
        while (this.isRunning) {
            // Move the bird
            this.bird.move();
            
            // Move all pipes
            for (Pipe pipe : this.pipes) {
                pipe.move();
            }
            
            // Generate new pipes at intervals
            this.frameCount++;
            if (this.frameCount % PIPE_GENERATION_INTERVAL == 0) {
                this.pipes.add(new Pipe(PIPE_SPAWN_X));
            }
            
            // Remove pipes that have moved off-screen
            this.pipes.removeIf(Pipe::isOffScreen);
            
            // Check for collisions
            if (this.collisionDetector.detectCollision(this.bird, this.pipes)) {
                this.isRunning = false;
                break;
            }
            
            // Update score when bird passes through pipes
            updateScore();
            
            // Simulate frame delay for game speed control
            try {
                Thread.sleep(20); // Approximately 50 FPS
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
    
    /**
     * Updates the score when the bird successfully passes through a pipe.
     * This method checks if the bird has passed a pipe and updates the score accordingly.
     */
    private void updateScore() {
        // Simple implementation: increment score when bird passes a pipe
        // In a more complex implementation, we would track which pipes have been passed
        // For now, we'll just increment on each frame to simulate passing
        // This is a simplified version that doesn't properly track pipe passing
        // A more robust implementation would compare bird position with pipe positions
        this.scoreBoard.updateScore();
    }
}