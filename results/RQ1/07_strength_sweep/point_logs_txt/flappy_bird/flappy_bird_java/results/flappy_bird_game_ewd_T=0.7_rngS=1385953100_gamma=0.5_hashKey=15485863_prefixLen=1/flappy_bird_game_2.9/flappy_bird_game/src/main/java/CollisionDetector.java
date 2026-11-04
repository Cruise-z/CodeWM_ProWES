/**
 * Detects collisions between the bird and pipes or ground/ceiling.
 * Implements pure collision detection rules without side effects.
 */
public class CollisionDetector {
    
    /** Default height of the game window */
    private static final int DEFAULT_WINDOW_HEIGHT = 600;
    
    /** Default width of the game window */
    private static final int DEFAULT_WINDOW_WIDTH = 400;
    
    /** Default ground level position */
    private static final int DEFAULT_GROUND_LEVEL = 550;
    
    /** Default ceiling level position */
    private static final int DEFAULT_CEILING_LEVEL = 0;
    
    /** Height of the game window */
    private int windowHeight;
    
    /** Width of the game window */
    private int windowWidth;
    
    /** Ground level position */
    private int groundLevel;
    
    /** Ceiling level position */
    private int ceilingLevel;
    
    /**
     * Constructs a new CollisionDetector with default values.
     */
    public CollisionDetector() {
        this.windowHeight = DEFAULT_WINDOW_HEIGHT;
        this.windowWidth = DEFAULT_WINDOW_WIDTH;
        this.groundLevel = DEFAULT_GROUND_LEVEL;
        this.ceilingLevel = DEFAULT_CEILING_LEVEL;
    }
    
    /**
     * Constructs a new CollisionDetector with specified window dimensions.
     *
     * @param windowHeight height of the game window
     * @param windowWidth width of the game window
     * @param groundLevel ground level position
     * @param ceilingLevel ceiling level position
     */
    public CollisionDetector(int windowHeight, int windowWidth, int groundLevel, int ceilingLevel) {
        this.windowHeight = windowHeight;
        this.windowWidth = windowWidth;
        this.groundLevel = groundLevel;
        this.ceilingLevel = ceilingLevel;
    }
    
    /**
     * Detects if there is a collision between the bird and pipes or boundaries.
     *
     * @param bird the bird object
     * @param pipes list of pipes to check collision against
     * @return true if collision occurred, false otherwise
     */
    public boolean detectCollision(Bird bird, java.util.List<Pipe> pipes) {
        int birdX = bird.getXPosition();
        int birdY = bird.getYPosition();
        
        // Check collision with ground
        if (birdY >= groundLevel) {
            return true;
        }
        
        // Check collision with ceiling
        if (birdY <= ceilingLevel) {
            return true;
        }
        
        // Check collision with pipes
        for (Pipe pipe : pipes) {
            int pipeX = pipe.getXPosition();
            int topPipeHeight = pipe.getTopPipeHeight();
            int bottomPipeHeight = pipe.getBottomPipeHeight();
            int gapSize = pipe.getGapSize();
            
            // Check if bird is within pipe horizontal bounds
            if (birdX + 30 > pipeX && birdX < pipeX + 50) {
                // Check collision with top pipe
                if (birdY < topPipeHeight) {
                    return true;
                }
                
                // Check collision with bottom pipe
                if (birdY + 30 > windowHeight - bottomPipeHeight) {
                    return true;
                }
            }
        }
        
        return false;
    }
}