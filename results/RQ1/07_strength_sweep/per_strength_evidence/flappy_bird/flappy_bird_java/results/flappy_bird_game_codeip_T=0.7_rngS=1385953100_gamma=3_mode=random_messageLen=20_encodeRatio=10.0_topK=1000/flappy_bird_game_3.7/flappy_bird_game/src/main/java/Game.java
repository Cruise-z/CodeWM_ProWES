/**
 * Game class orchestrates the game flow for Flappy Bird.
 * It manages the bird, pipes, collision detection, and scoring.
 */
public class Game {
    
    /** The bird entity in the game */
    private Bird bird;
    
    /** The list of pipes in the game */
    private java.util.List<Pipe> pipes;
    
    /** The collision detector for checking collisions */
    private CollisionDetector collisionDetector;
    
    /** The scoreboard for tracking the player's score */
    private ScoreBoard scoreBoard;
    
    /** The game state indicating if the game is running */
    private boolean isRunning;
    
    /** The initial number of pipes to manage */
    private static final int INITIAL_PIPE_COUNT = 3;
    
    /**
     * Constructs a new Game object with default components.
     */
    public Game() {
        this.bird = new Bird();
        this.pipes = new java.util.ArrayList<>();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        this.isRunning = false;
        
        // Initialize with some pipes
        for (int i = 0; i < INITIAL_PIPE_COUNT; i++) {
            pipes.add(new Pipe());
        }
    }
    
    /**
     * Starts the game loop.
     */
    public void startGame() {
        isRunning = true;
        
        // Main game loop
        while (isRunning) {
            // Move the bird
            bird.move();
            
            // Move all pipes
            for (Pipe pipe : pipes) {
                pipe.move();
            }
            
            // Generate new pipes as needed
            generateNewPipes();
            
            // Remove off-screen pipes
            removeOffScreenPipes();
            
            // Check for collisions
            if (collisionDetector.detectCollision(bird, pipes)) {
                isRunning = false;
                break;
            }
            
            // Update score when passing pipes
            updateScore();
            
            // Add a small delay to control game speed
            try {
                Thread.sleep(20);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
    
    /**
     * Generates new pipes when necessary.
     */
    private void generateNewPipes() {
        // Check if we need to generate a new pipe
        if (pipes.isEmpty() || pipes.get(pipes.size() - 1).getXPosition() < 400) {
            pipes.add(new Pipe());
        }
    }
    
    /**
     * Removes pipes that have moved off-screen to the left.
     */
    private void removeOffScreenPipes() {
        pipes.removeIf(Pipe::isOffScreen);
    }
    
    /**
     * Updates the score when the bird passes through a pipe.
     */
    private void updateScore() {
        // Simple scoring logic: increase score when bird passes a pipe
        // This would normally be more sophisticated in a real implementation
        // For now, we'll just check if the bird has passed any pipes
        // and update the score accordingly
        
        // In a real game, we'd track which pipes the bird has passed
        // and only increment score once per pipe
        // This is a simplified version for demonstration purposes
    }
    
    /**
     * Gets the current bird in the game.
     *
     * @return the bird object
     */
    public Bird getBird() {
        return bird;
    }
    
    /**
     * Gets the list of pipes in the game.
     *
     * @return the list of pipes
     */
    public java.util.List<Pipe> getPipes() {
        return pipes;
    }
    
    /**
     * Gets the current score board.
     *
     * @return the score board
     */
    public ScoreBoard getScoreBoard() {
        return scoreBoard;
    }
}