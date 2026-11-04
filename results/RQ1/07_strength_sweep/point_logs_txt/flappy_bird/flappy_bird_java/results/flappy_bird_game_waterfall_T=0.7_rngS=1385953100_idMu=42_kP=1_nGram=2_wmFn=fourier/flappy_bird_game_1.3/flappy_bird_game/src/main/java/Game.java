/**
 * Game class orchestrates the main game loop and manages the state of all game components.
 * It coordinates between the bird, pipes, collision detection, and scoring systems.
 */
public class Game {
    
    /** The bird object representing the player-controlled character */
    private Bird bird;
    
    /** The array of pipes currently in the game */
    private Pipe[] pipes;
    
    /** The collision detector responsible for detecting collisions */
    private CollisionDetector collisionDetector;
    
    /** The scoreboard tracking the player's score */
    private ScoreBoard scoreBoard;
    
    /** The maximum number of pipes allowed on screen at once */
    private static final int MAX_PIPES = 10;
    
    /** The interval at which new pipes are generated */
    private static final double PIPE_GENERATION_INTERVAL = 150.0;
    
    /** The current distance traveled for pipe generation */
    private double pipeGenerationDistance;
    
    /**
     * Constructor initializes all game components
     */
    public Game() {
        this.bird = new Bird();
        this.pipes = new Pipe[MAX_PIPES];
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        this.pipeGenerationDistance = 0.0;
    }
    
    /**
     * Starts the game loop and manages game state updates
     */
    public void startGame() {
        // Initialize the first pipe
        this.pipes[0] = new Pipe(400.0);
        
        // Game loop
        while (true) {
            // Move the bird
            this.bird.move();
            
            // Move all pipes
            for (int i = 0; i < this.pipes.length; i++) {
                if (this.pipes[i] != null) {
                    this.pipes[i].move();
                }
            }
            
            // Generate new pipes periodically
            this.pipeGenerationDistance += 3.0; // Same as pipe speed
            if (this.pipeGenerationDistance >= PIPE_GENERATION_INTERVAL) {
                this.generateNewPipe();
                this.pipeGenerationDistance = 0.0;
            }
            
            // Remove pipes that have moved off-screen
            this.removeOffScreenPipes();
            
            // Check for collisions
            if (this.collisionDetector.detectCollision(this.bird, this.pipes)) {
                // Game over logic would go here
                System.out.println("Game Over! Final Score: " + this.scoreBoard.getScore());
                break;
            }
            
            // Update score
            this.scoreBoard.updateScore(this.pipes);
            
            // For demonstration purposes, print current score
            System.out.println("Current Score: " + this.scoreBoard.getScore());
            
            // Small delay to control game speed (simulating frame rate)
            try {
                Thread.sleep(50);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
    
    /**
     * Generates a new pipe and adds it to the pipes array
     */
    private void generateNewPipe() {
        for (int i = 0; i < this.pipes.length; i++) {
            if (this.pipes[i] == null) {
                this.pipes[i] = new Pipe(400.0);
                break;
            }
        }
    }
    
    /**
     * Removes pipes that have moved completely off-screen
     */
    private void removeOffScreenPipes() {
        for (int i = 0; i < this.pipes.length; i++) {
            if (this.pipes[i] != null && this.pipes[i].getXPosition() + this.pipes[i].getPipeWidth() < 0) {
                this.pipes[i] = null;
            }
        }
    }
}