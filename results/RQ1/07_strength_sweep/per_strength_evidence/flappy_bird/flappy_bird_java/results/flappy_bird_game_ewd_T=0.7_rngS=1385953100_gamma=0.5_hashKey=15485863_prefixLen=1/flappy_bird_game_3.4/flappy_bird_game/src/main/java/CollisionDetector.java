/**
 * Detects collisions between the bird and pipes in the Flappy Bird game.
 * Implements pure rule logic for collision detection.
 */
public class CollisionDetector {
    
    /** Default width of the bird */
    private static final int DEFAULT_BIRD_WIDTH = 34;
    
    /** Default height of the bird */
    private static final int DEFAULT_BIRD_HEIGHT = 24;
    
    /** Default width of the pipe */
    private static final int DEFAULT_PIPE_WIDTH = 52;
    
    /** Default gap between pipes */
    private static final int DEFAULT_GAP_SIZE = 150;
    
    /** Width of the bird */
    private int birdWidth;
    
    /** Height of the bird */
    private int birdHeight;
    
    /** Width of the pipe */
    private int pipeWidth;
    
    /** Gap between pipes */
    private int gapSize;
    
    /**
     * Constructs a new CollisionDetector with default values.
     */
    public CollisionDetector() {
        this.birdWidth = DEFAULT_BIRD_WIDTH;
        this.birdHeight = DEFAULT_BIRD_HEIGHT;
        this.pipeWidth = DEFAULT_PIPE_WIDTH;
        this.gapSize = DEFAULT_GAP_SIZE;
    }
    
    /**
     * Constructs a new CollisionDetector with specified dimensions.
     *
     * @param birdWidth width of the bird
     * @param birdHeight height of the bird
     * @param pipeWidth width of the pipe
     * @param gapSize gap between pipes
     */
    public CollisionDetector(int birdWidth, int birdHeight, int pipeWidth, int gapSize) {
        this.birdWidth = birdWidth;
        this.birdHeight = birdHeight;
        this.pipeWidth = pipeWidth;
        this.gapSize = gapSize;
    }
    
    /**
     * Detects if there is a collision between the bird and a pipe.
     * 
     * @param bird the bird object
     * @param pipe the pipe object
     * @param screenHeight height of the game screen
     * @return true if collision occurs, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe pipe, int screenHeight) {
        // Get bird's position
        int birdX = bird.getXPosition();
        int birdY = bird.getYPosition();
        
        // Get pipe's properties
        int pipeX = pipe.getXPosition();
        int topPipeHeight = pipe.getTopPipeHeight();
        int bottomPipeHeight = pipe.getBottomPipeHeight();
        
        // Define collision boundaries for bird
        int birdLeft = birdX;
        int birdRight = birdX + birdWidth;
        int birdTop = birdY;
        int birdBottom = birdY + birdHeight;
        
        // Define collision boundaries for top pipe
        int topPipeLeft = pipeX;
        int topPipeRight = pipeX + pipeWidth;
        int topPipeTop = 0;
        int topPipeBottom = topPipeHeight;
        
        // Define collision boundaries for bottom pipe
        int bottomPipeLeft = pipeX;
        int bottomPipeRight = pipeX + pipeWidth;
        int bottomPipeTop = screenHeight - bottomPipeHeight;
        int bottomPipeBottom = screenHeight;
        
        // Check collision with top pipe
        boolean topPipeCollision = birdRight > topPipeLeft && 
                                  birdLeft < topPipeRight && 
                                  birdBottom > topPipeTop && 
                                  birdTop < topPipeBottom;
        
        // Check collision with bottom pipe
        boolean bottomPipeCollision = birdRight > bottomPipeLeft && 
                                     birdLeft < bottomPipeRight && 
                                     birdBottom > bottomPipeTop && 
                                     birdTop < bottomPipeBottom;
        
        // Return true if either pipe collides with bird
        return topPipeCollision || bottomPipeCollision;
    }
}