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
    
    /** The current pipe generation counter */
    private int pipeGenerationCounter;
    
    /**
     * Constructor for Game class.
     * Initializes game components including bird, pipes, collision detector, and scoreboard.
     */
    public Game() {
        this.bird = new Bird();
        this.pipes = new java.util.ArrayList<>();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        this.pipeGenerationCounter = 0;
    }
    
    /**
     * Starts the game loop.
     * This method controls the game lifecycle including bird movement,
     * pipe generation and movement, collision detection, and score updates.
     */
    public void startGame() {
        // Initialize the first pipe
        pipes.add(new Pipe(WINDOW_WIDTH));
        
        // Game loop simulation
        // In a real implementation, this would be replaced with a proper game loop
        // that runs at a fixed frame rate
        for (int i = 0; i < 1000; i++) { // Simulate 1000 game steps
            // Move the bird
            bird.move();
            
            // Update pipe positions
            for (Pipe pipe : pipes) {
                pipe.move();
            }
            
            // Generate new pipes periodically
            pipeGenerationCounter++;
            if (pipeGenerationCounter >= PIPE_GENERATION_INTERVAL) {
                pipes.add(new Pipe(WINDOW_WIDTH));
                pipeGenerationCounter = 0;
            }
            
            // Remove pipes that have moved off-screen
            pipes.removeIf(Pipe::isOffScreen);
            
            // Check for collisions
            for (Pipe pipe : pipes) {
                if (collisionDetector.detectCollision(bird, pipe)) {
                    // Handle collision - in a real game, this might end the game
                    System.out.println("Collision detected! Game over.");
                    return;
                }
                
                // Check if bird has passed the pipe for scoring
                if (!pipe.isPassed() && bird.getX() > pipe.getX() + pipe.getWidth()) {
                    pipe.setPassed();
                    scoreBoard.updateScore();
                }
            }
            
            // Check if bird hits the ground or ceiling
            if (bird.getY() <= 0 || bird.getY() + bird.getHeight() >= WINDOW_HEIGHT) {
                System.out.println("Bird hit the ground or ceiling! Game over.");
                return;
            }
            
            // Print current score for debugging
            System.out.println("Current Score: " + scoreBoard.getScore());
        }
    }
}