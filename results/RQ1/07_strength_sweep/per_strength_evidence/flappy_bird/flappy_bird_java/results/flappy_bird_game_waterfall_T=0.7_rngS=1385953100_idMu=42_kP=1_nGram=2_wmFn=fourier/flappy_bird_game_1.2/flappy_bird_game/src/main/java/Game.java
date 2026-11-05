/**
 * Game class orchestrates the main game loop and manages the state of all game components.
 * It coordinates between the bird, pipes, collision detection, and scoring systems.
 */
public class Game {
    
    /** The bird object representing the player's character */
    private Bird bird;
    
    /** The array of pipes currently active in the game */
    private Pipe[] pipes;
    
    /** The collision detector responsible for detecting collisions */
    private CollisionDetector collisionDetector;
    
    /** The scoreboard tracking the player's score */
    private ScoreBoard scoreBoard;
    
    /** The maximum number of pipes allowed on screen at once */
    private static final int MAX_PIPES = 10;
    
    /** The interval at which new pipes are generated */
    private static final int PIPE_GENERATION_INTERVAL = 150;
    
    /** The current frame count for pipe generation */
    private int frameCount;
    
    /**
     * Constructs a new Game object and initializes all game components.
     */
    public Game() {
        this.bird = new Bird();
        this.pipes = new Pipe[MAX_PIPES];
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        this.frameCount = 0;
    }
    
    /**
     * Starts the game loop and manages the overall game execution.
     * This method contains the main game logic including movement, collision detection,
     * and score updates.
     */
    public void startGame() {
        // In a real implementation, this would contain a game loop
        // For now, we'll simulate a basic game flow
        
        // Move the bird
        this.bird.move();
        
        // Move pipes
        for (int i = 0; i < pipes.length; i++) {
            if (pipes[i] != null) {
                pipes[i].move();
                
                // Remove pipes that have gone off screen
                if (pipes[i].isOffScreen()) {
                    pipes[i] = null;
                }
            }
        }
        
        // Generate new pipes periodically
        this.frameCount++;
        if (this.frameCount % PIPE_GENERATION_INTERVAL == 0) {
            generateNewPipe();
        }
        
        // Check for collisions
        if (this.collisionDetector.detectCollision(this.bird, this.pipes)) {
            // Handle collision - in a real game, this might end the game
            System.out.println("Collision detected! Game over.");
        }
        
        // Update score (simple example - increment when a pipe is passed)
        // In a real implementation, this would be more sophisticated
        updateScore();
    }
    
    /**
     * Generates a new pipe and adds it to the pipes array.
     * If the pipes array is full, the oldest pipe is replaced.
     */
    private void generateNewPipe() {
        // Find the first empty slot in the pipes array
        for (int i = 0; i < pipes.length; i++) {
            if (pipes[i] == null) {
                pipes[i] = new Pipe();
                return;
            }
        }
        
        // If all slots are filled, replace the first pipe
        pipes[0] = new Pipe();
    }
    
    /**
     * Updates the score based on successful pipe passes.
     * In this simplified version, we just increment the score.
     */
    private void updateScore() {
        // In a more complex implementation, this would check if the bird passed a pipe
        // For now, we simply increment the score
        this.scoreBoard.updateScore();
    }
    
    /**
     * Gets the current score of the player.
     *
     * @return the current score
     */
    public int getScore() {
        return this.scoreBoard.getScore();
    }
    
    /**
     * Gets the bird object.
     *
     * @return the bird object
     */
    public Bird getBird() {
        return this.bird;
    }
    
    /**
     * Gets the array of pipes.
     *
     * @return the pipes array
     */
    public Pipe[] getPipes() {
        return this.pipes;
    }
}