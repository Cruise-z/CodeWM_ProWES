/**
 * Game orchestrates the main game loop and manages the state of all game entities.
 * This class coordinates between the bird, pipes, collision detection, and scoring systems.
 */
public class Game {
    
    /** The bird entity in the game. */
    private Bird bird;
    
    /** The list of pipes in the game. */
    private java.util.List<Pipe> pipes;
    
    /** The collision detector for checking game collisions. */
    private CollisionDetector collisionDetector;
    
    /** The scoreboard for tracking the player's score. */
    private ScoreBoard scoreBoard;
    
    /** The game window height. */
    private static final int GAME_HEIGHT = 400;
    
    /** The ground level position. */
    private static final int GROUND_LEVEL = GAME_HEIGHT - 20;
    
    /** The initial x-position for pipes. */
    private static final double INITIAL_PIPE_X = 400.0;
    
    /** The interval at which new pipes are generated. */
    private static final int PIPE_GENERATION_INTERVAL = 150;
    
    /** The current distance traveled by the bird. */
    private int distanceTraveled;
    
    /**
     * Constructs a new Game instance with initialized components.
     */
    public Game() {
        this.bird = new Bird();
        this.pipes = new java.util.ArrayList<>();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        this.distanceTraveled = 0;
    }
    
    /**
     * Starts the game loop.
     * This method runs the core game logic including bird movement, pipe movement,
     * collision detection, and score updates.
     */
    public void startGame() {
        // Initialize the first pipe
        pipes.add(new Pipe(INITIAL_PIPE_X));
        
        // Game loop simulation
        while (!isGameOver()) {
            // Move the bird
            bird.move();
            
            // Move all pipes
            for (Pipe pipe : pipes) {
                pipe.move();
            }
            
            // Generate new pipes periodically
            if (distanceTraveled % PIPE_GENERATION_INTERVAL == 0) {
                pipes.add(new Pipe(INITIAL_PIPE_X));
            }
            
            // Remove pipes that have moved off-screen
            pipes.removeIf(Pipe::isOffScreen);
            
            // Check for collisions
            if (collisionDetector.detectCollision(bird, pipes)) {
                // Handle game over logic here if needed
                break;
            }
            
            // Update score when passing pipes
            updateScore();
            
            // Increment distance traveled
            distanceTraveled++;
        }
    }
    
    /**
     * Checks if the game is over based on collision detection.
     *
     * @return true if game is over, false otherwise
     */
    private boolean isGameOver() {
        // Check collision with ground or ceiling
        if (bird.getYPosition() + bird.getHeight() > GROUND_LEVEL || 
            bird.getYPosition() < 0) {
            return true;
        }
        
        // Check collision with pipes
        return collisionDetector.detectCollision(bird, pipes);
    }
    
    /**
     * Updates the score when the bird passes through a pipe.
     */
    private void updateScore() {
        // Simple scoring logic: increase score when bird passes a pipe
        // This is a basic implementation - in a real game, we'd track which pipes were passed
        scoreBoard.updateScore();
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
     * Makes the bird flap upward.
     */
    public void flap() {
        bird.flap();
    }
}