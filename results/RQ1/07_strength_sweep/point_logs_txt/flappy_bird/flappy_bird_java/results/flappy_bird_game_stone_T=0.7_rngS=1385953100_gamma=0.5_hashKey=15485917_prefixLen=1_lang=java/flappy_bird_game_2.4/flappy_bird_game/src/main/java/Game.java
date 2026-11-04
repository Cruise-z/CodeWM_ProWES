/**
 * Game class orchestrates the core game logic for Flappy Bird.
 * This class manages the game state, including bird movement, pipe generation,
 * collision detection, and score updates.
 */
public class Game {
    /** The bird entity in the game */
    private Bird bird;
    
    /** The collection of pipes in the game */
    private Pipe[] pipes;
    
    /** The collision detector for checking collisions */
    private CollisionDetector collisionDetector;
    
    /** The scoreboard for tracking the player's score */
    private ScoreBoard scoreBoard;
    
    /** The maximum number of pipes to manage */
    private static final int MAX_PIPES = 10;
    
    /** The distance between pipe pairs */
    private static final double PIPE_SPACING = 300.0;
    
    /** The initial x-position for the first pipe */
    private static final double INITIAL_PIPE_X = 600.0;

    /**
     * Constructs a new Game object with default initialization.
     */
    public Game() {
        this.bird = new Bird();
        this.pipes = new Pipe[MAX_PIPES];
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        
        // Initialize the first pipe
        this.pipes[0] = new Pipe(INITIAL_PIPE_X);
    }

    /**
     * Starts the game loop and manages the game lifecycle.
     * This method orchestrates the movement of the bird, pipes,
     * collision detection, and score updates.
     */
    public void startGame() {
        // In a real implementation, this would contain a game loop
        // For this exercise, we'll simulate a basic game flow
        
        // Move the bird
        bird.move();
        
        // Move pipes and generate new ones if needed
        movePipes();
        
        // Check for collisions
        if (collisionDetector.detectCollision(bird, pipes)) {
            // Handle collision (e.g., end game)
            System.out.println("Game Over! Final Score: " + scoreBoard.getScore());
            return;
        }
        
        // Update score if bird passes pipes
        updateScore();
    }

    /**
     * Moves all existing pipes and generates new ones when necessary.
     */
    private void movePipes() {
        // Move existing pipes
        for (int i = 0; i < pipes.length; i++) {
            if (pipes[i] != null) {
                pipes[i].move();
                
                // Remove pipes that have moved off screen
                if (pipes[i].isOffScreen()) {
                    pipes[i] = null;
                }
            }
        }
        
        // Generate new pipes if needed
        generateNewPipes();
    }

    /**
     * Generates new pipes when previous ones have moved off screen.
     */
    private void generateNewPipes() {
        // Find the last pipe that is still visible
        int lastPipeIndex = -1;
        for (int i = 0; i < pipes.length; i++) {
            if (pipes[i] != null) {
                lastPipeIndex = i;
            } else {
                break;
            }
        }
        
        // If no pipes or the last pipe is far enough, create a new one
        if (lastPipeIndex == -1 || 
            (pipes[lastPipeIndex] != null && 
             pipes[lastPipeIndex].getXPosition() < INITIAL_PIPE_X - PIPE_SPACING)) {
            
            // Find the first available slot
            for (int i = 0; i < pipes.length; i++) {
                if (pipes[i] == null) {
                    pipes[i] = new Pipe(INITIAL_PIPE_X);
                    break;
                }
            }
        }
    }

    /**
     * Updates the score when the bird successfully passes through a pipe.
     */
    private void updateScore() {
        // In a more complete implementation, this would check if bird passed a pipe
        // For now, we'll just call updateScore to demonstrate the functionality
        scoreBoard.updateScore();
    }
}