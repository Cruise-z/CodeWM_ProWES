/**
 * Game orchestrates the main game loop and coordinates all game components.
 * This class manages the game lifecycle and delegates tasks to domain entities.
 */
public class Game {
    /** The bird object representing the player character */
    private Bird bird;
    
    /** The list of pipes currently on screen */
    private java.util.List<Pipe> pipes;
    
    /** The collision detector for checking game collisions */
    private CollisionDetector collisionDetector;
    
    /** The scoreboard for managing the player's score */
    private ScoreBoard scoreBoard;
    
    /** The game window width */
    private static final int WINDOW_WIDTH = 400;
    
    /** The game window height */
    private static final int WINDOW_HEIGHT = 400;
    
    /** The interval between pipe generations in frames */
    private static final int PIPE_GENERATION_INTERVAL = 100;
    
    /** The current frame count */
    private int frameCount;

    /**
     * Constructs a new Game object and initializes all game components.
     */
    public Game() {
        this.bird = new Bird(WINDOW_HEIGHT / 2.0);
        this.pipes = new java.util.ArrayList<>();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        this.frameCount = 0;
    }

    /**
     * Starts the main game loop.
     */
    public void startGame() {
        // Initialize the game state
        initializeGame();
        
        // Main game loop
        while (!isGameOver()) {
            updateGame();
            frameCount++;
            
            // Generate new pipes at intervals
            if (frameCount % PIPE_GENERATION_INTERVAL == 0) {
                generatePipe();
            }
            
            // Move pipes
            movePipes();
            
            // Check for collisions
            if (collisionDetector.detectCollision(bird, pipes)) {
                // Game over logic would go here
                break;
            }
            
            // Update score
            updateScore();
            
            // Move bird
            bird.move();
        }
    }

    /**
     * Initializes the game state.
     */
    private void initializeGame() {
        // Reset bird position
        bird = new Bird(WINDOW_HEIGHT / 2.0);
        
        // Clear pipes
        pipes.clear();
        
        // Reset score
        scoreBoard = new ScoreBoard();
        
        // Reset frame count
        frameCount = 0;
    }

    /**
     * Determines if the game is over.
     *
     * @return true if game is over, false otherwise
     */
    private boolean isGameOver() {
        // Game ends when bird hits ground or ceiling
        if (bird.getY() + bird.getHeight() > WINDOW_HEIGHT - 20 || bird.getY() < 0) {
            return true;
        }
        
        // Check collision with pipes
        return collisionDetector.detectCollision(bird, pipes);
    }

    /**
     * Updates the game state.
     */
    private void updateGame() {
        // Move bird
        bird.move();
        
        // Move pipes
        movePipes();
        
        // Generate new pipes
        if (frameCount % PIPE_GENERATION_INTERVAL == 0) {
            generatePipe();
        }
        
        // Update score
        updateScore();
    }

    /**
     * Moves all pipes to the left.
     */
    private void movePipes() {
        // Move existing pipes
        for (Pipe pipe : pipes) {
            pipe.move();
        }
        
        // Remove pipes that have gone off screen
        pipes.removeIf(pipe -> pipe.isOffScreen(WINDOW_WIDTH));
    }

    /**
     * Generates a new pipe.
     */
    private void generatePipe() {
        Pipe newPipe = new Pipe(WINDOW_WIDTH);
        pipes.add(newPipe);
    }

    /**
     * Updates the score based on passed pipes.
     */
    private void updateScore() {
        // For simplicity, we're assuming all pipes are passed when they're created
        // In a more complex implementation, this would check if the bird passed a pipe
        scoreBoard.updateScore();
    }

    /**
     * Handles bird flap action.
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
}