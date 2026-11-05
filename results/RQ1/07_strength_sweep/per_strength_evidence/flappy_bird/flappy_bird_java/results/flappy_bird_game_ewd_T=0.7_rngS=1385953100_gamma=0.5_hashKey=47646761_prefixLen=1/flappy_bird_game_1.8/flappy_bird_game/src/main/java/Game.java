/**
 * Orchestrates the Flappy Bird game logic.
 * Manages the game lifecycle, including bird movement, pipe generation,
 * collision detection, and score updates.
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
    
    /** The current game state */
    private boolean isRunning;
    
    /** The interval between pipe generations */
    private static final int PIPE_GENERATION_INTERVAL = 150;
    
    /** The current frame count for pipe generation */
    private int frameCount;

    /**
     * Constructs a new Game object and initializes game components.
     */
    public Game() {
        this.bird = new Bird();
        this.pipes = new java.util.ArrayList<>();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        this.isRunning = false;
        this.frameCount = 0;
    }

    /**
     * Starts the game loop.
     * Initializes the game state and begins the game cycle.
     */
    public void startGame() {
        isRunning = true;
        // In a real implementation, this would enter a game loop
        // For now, we'll simulate a single frame update
        update();
    }

    /**
     * Updates the game state for one frame.
     * Moves the bird, pipes, checks for collisions, and updates the score.
     */
    public void update() {
        if (!isRunning) {
            return;
        }
        
        // Move the bird
        bird.move();
        
        // Move all pipes
        for (Pipe pipe : pipes) {
            pipe.move();
        }
        
        // Generate new pipes periodically
        frameCount++;
        if (frameCount % PIPE_GENERATION_INTERVAL == 0) {
            pipes.add(new Pipe(400)); // Add a new pipe at the right edge
        }
        
        // Remove pipes that are off screen
        pipes.removeIf(Pipe::isOffScreen);
        
        // Check for collisions
        boolean collision = checkCollisions();
        
        // Update score based on passed pipes
        updateScore();
        
        // Handle game over condition
        if (collision) {
            isRunning = false;
        }
    }
    
    /**
     * Checks for collisions between the bird and game objects.
     * 
     * @return true if a collision occurred, false otherwise
     */
    private boolean checkCollisions() {
        // Check ground collision
        if (collisionDetector.checkGroundCollision(bird)) {
            return true;
        }
        
        // Check ceiling collision
        if (collisionDetector.checkCeilingCollision(bird)) {
            return true;
        }
        
        // Check pipe collisions
        for (Pipe pipe : pipes) {
            if (collisionDetector.checkPipeCollision(bird, pipe)) {
                return true;
            }
        }
        
        return false;
    }
    
    /**
     * Updates the score based on pipes the bird has passed.
     */
    private void updateScore() {
        for (Pipe pipe : pipes) {
            if (collisionDetector.checkScorePass(bird, pipe)) {
                scoreBoard.updateScore(true);
            }
        }
    }
    
    /**
     * Gets the current score of the game.
     * 
     * @return the current score
     */
    public int getScore() {
        return scoreBoard.getScore();
    }
    
    /**
     * Gets the bird entity.
     * 
     * @return the bird
     */
    public Bird getBird() {
        return bird;
    }
    
    /**
     * Gets the list of pipes.
     * 
     * @return the list of pipes
     */
    public java.util.List<Pipe> getPipes() {
        return pipes;
    }
    
    /**
     * Gets whether the game is currently running.
     * 
     * @return true if the game is running, false otherwise
     */
    public boolean isRunning() {
        return isRunning;
    }
    
    /**
     * Makes the bird flap upward.
     */
    public void flap() {
        bird.flap();
    }
}