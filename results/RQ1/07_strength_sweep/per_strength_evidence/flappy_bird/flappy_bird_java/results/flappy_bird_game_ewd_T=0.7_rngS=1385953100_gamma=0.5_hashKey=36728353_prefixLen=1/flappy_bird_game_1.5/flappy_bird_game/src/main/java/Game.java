/**
 * Game class orchestrates the Flappy Bird game logic.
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
    
    /** The width of the game window */
    private static final int WINDOW_WIDTH = 800;
    
    /** The height of the game window */
    private static final int WINDOW_HEIGHT = 600;
    
    /** The interval at which pipes are generated */
    private static final int PIPE_GENERATION_INTERVAL = 150;
    
    /** The current distance traveled for pipe generation */
    private int distanceTraveled = 0;
    
    /** Indicates if the game is over */
    private boolean gameOver = false;

    /**
     * Constructor for Game class.
     * Initializes game components.
     */
    public Game() {
        this.bird = new Bird();
        this.pipes = new java.util.ArrayList<>();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        // Add an initial pipe
        this.pipes.add(new Pipe(WINDOW_WIDTH));
    }
    
    /**
     * Starts the game loop.
     * This method contains the main game logic update cycle.
     */
    public void startGame() {
        // In a real implementation, this would contain a game loop
        // For now, we'll simulate a single frame update
        update();
    }
    
    /**
     * Updates the game state.
     * This includes moving the bird, pipes, checking collisions, and updating score.
     */
    public void update() {
        if (gameOver) {
            return;
        }
        
        // Move the bird
        bird.move();
        
        // Move all pipes
        for (Pipe pipe : pipes) {
            pipe.move();
        }
        
        // Generate new pipes
        distanceTraveled += 3; // Assuming speed of 3 for pipe movement
        if (distanceTraveled >= PIPE_GENERATION_INTERVAL) {
            pipes.add(new Pipe(WINDOW_WIDTH));
            distanceTraveled = 0;
        }
        
        // Remove off-screen pipes
        pipes.removeIf(Pipe::isOffScreen);
        
        // Check for pipe passing and update score
        checkPipePassing();
        
        // Check for collisions
        if (checkCollisions()) {
            gameOver = true;
            return;
        }
    }
    
    /**
     * Checks if the bird has passed any pipes and updates the score accordingly.
     */
    private void checkPipePassing() {
        for (Pipe pipe : pipes) {
            if (!pipe.isPassed() && pipe.getX() + pipe.getWidth() < bird.getX()) {
                pipe.setPassed();
                scoreBoard.updateScore();
            }
        }
    }
    
    /**
     * Checks for collisions between the bird and pipes or ground/ceiling.
     * 
     * @return true if a collision occurred, false otherwise
     */
    private boolean checkCollisions() {
        // Check collision with pipes
        for (Pipe pipe : pipes) {
            if (collisionDetector.detectPipeCollision(bird, pipe)) {
                return true;
            }
        }
        
        // Check collision with ground or ceiling
        if (collisionDetector.detectGroundCeilingCollision(bird)) {
            return true;
        }
        
        return false;
    }
    
    /**
     * Makes the bird flap upward.
     */
    public void flap() {
        bird.flap();
    }
    
    /**
     * Gets the current score.
     * 
     * @return the current score
     */
    public int getScore() {
        return scoreBoard.getScore();
    }
    
    /**
     * Gets the bird object.
     * 
     * @return the bird object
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
     * Checks if the game is over.
     * 
     * @return true if the game is over, false otherwise
     */
    public boolean isGameOver() {
        return gameOver;
    }
}