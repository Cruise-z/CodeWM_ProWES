/**
 * Game class orchestrates the core game logic for Flappy Bird.
 * This class manages the game state, including the bird, pipes, collision detection, and scoring.
 */
public class Game {
    /** The bird entity in the game */
    private Bird bird;
    
    /** The collection of pipes in the game */
    private java.util.List<Pipe> pipes;
    
    /** The collision detector for checking game collisions */
    private CollisionDetector collisionDetector;
    
    /** The scoreboard for tracking the player's score */
    private ScoreBoard scoreBoard;
    
    /** The height of the game screen */
    private static final int SCREEN_HEIGHT = 600;
    
    /** The width of the game screen */
    private static final int SCREEN_WIDTH = 400;
    
    /** The interval at which new pipes are generated */
    private static final int PIPE_GENERATION_INTERVAL = 150;
    
    /** Counter for tracking pipe generation */
    private int pipeGenerationCounter;

    /**
     * Constructs a new Game object and initializes game components.
     */
    public Game() {
        this.bird = new Bird();
        this.pipes = new java.util.ArrayList<>();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        this.pipeGenerationCounter = 0;
    }

    /**
     * Starts the game loop and manages the overall game flow.
     * This method runs the core game logic including bird movement, pipe generation,
     * collision detection, and score updates.
     */
    public void startGame() {
        // Initialize the first pipe
        pipes.add(new Pipe(SCREEN_WIDTH));
        
        // Game loop simulation
        for (int i = 0; i < 1000; i++) { // Simulating game ticks
            // Move the bird
            bird.move();
            
            // Move all pipes
            for (Pipe pipe : pipes) {
                pipe.move();
            }
            
            // Generate new pipes periodically
            pipeGenerationCounter++;
            if (pipeGenerationCounter >= PIPE_GENERATION_INTERVAL) {
                pipes.add(new Pipe(SCREEN_WIDTH));
                pipeGenerationCounter = 0;
            }
            
            // Remove pipes that have moved off screen
            pipes.removeIf(Pipe::isOffScreen);
            
            // Check for collisions
            if (collisionDetector.checkScreenCollision(bird, SCREEN_HEIGHT)) {
                System.out.println("Game Over! Bird hit the screen boundary.");
                break;
            }
            
            // Check for pipe collisions
            for (Pipe pipe : pipes) {
                if (collisionDetector.checkPipeCollision(bird, pipe)) {
                    System.out.println("Game Over! Bird hit a pipe.");
                    break;
                }
            }
            
            // Update score when passing pipes
            // Note: In a real implementation, we would need to track which pipes have been passed
            // For simplicity, we're not implementing this part here
            
            // Print current game state
            System.out.printf("Bird Position: %.2f, Score: %d%n", bird.getYPosition(), scoreBoard.getScore());
        }
    }
}