/**
 * Detects collisions between the bird and pipes or ground/cieling.
 * Implements pure collision detection rules without any UI or environment dependencies.
 */
public class CollisionDetector {
    
    /** Default height of the game screen */
    private static final int DEFAULT_SCREEN_HEIGHT = 400;
    
    /** Default width of the game screen */
    private static final int DEFAULT_SCREEN_WIDTH = 400;
    
    /** Default ground level */
    private static final int DEFAULT_GROUND_LEVEL = 380;
    
    /** Default ceiling level */
    private static final int DEFAULT_CEILING_LEVEL = 20;
    
    /** Screen height */
    private final int screenHeight;
    
    /** Screen width */
    private final int screenWidth;
    
    /** Ground level */
    private final int groundLevel;
    
    /** Ceiling level */
    private final int ceilingLevel;

    /**
     * Constructor for CollisionDetector class.
     * Initializes the collision detector with default screen dimensions.
     */
    public CollisionDetector() {
        this.screenHeight = DEFAULT_SCREEN_HEIGHT;
        this.screenWidth = DEFAULT_SCREEN_WIDTH;
        this.groundLevel = DEFAULT_GROUND_LEVEL;
        this.ceilingLevel = DEFAULT_CEILING_LEVEL;
    }

    /**
     * Checks if the bird has collided with any pipe.
     *
     * @param bird The bird object
     * @param pipe The pipe object
     * @return true if collision occurred, false otherwise
     */
    public boolean detectPipeCollision(Bird bird, Pipe pipe) {
        // Get bird position and dimensions
        double birdX = bird.getXPosition();
        double birdY = bird.getYPosition();
        final int BIRD_WIDTH = 30;
        final int BIRD_HEIGHT = 30;
        
        // Get pipe position and dimensions
        double pipeX = pipe.getXPosition();
        int pipeWidth = pipe.getWidth();
        int topPipeHeight = pipe.getTopPipeHeight();
        int bottomPipeHeight = pipe.getBottomPipeHeight();
        int gap = pipe.getGap();
        
        // Check collision with top pipe
        boolean topPipeCollision = 
            (birdX + BIRD_WIDTH > pipeX) && 
            (birdX < pipeX + pipeWidth) && 
            (birdY < topPipeHeight);
            
        // Check collision with bottom pipe
        boolean bottomPipeCollision = 
            (birdX + BIRD_WIDTH > pipeX) && 
            (birdX < pipeX + pipeWidth) && 
            (birdY + BIRD_HEIGHT > topPipeHeight + gap);
            
        return topPipeCollision || bottomPipeCollision;
    }

    /**
     * Checks if the bird has collided with the ground.
     *
     * @param bird The bird object
     * @return true if collision occurred, false otherwise
     */
    public boolean detectGroundCollision(Bird bird) {
        double birdY = bird.getYPosition();
        int birdHeight = 30;
        
        return (birdY + birdHeight >= groundLevel);
    }

    /**
     * Checks if the bird has collided with the ceiling.
     *
     * @param bird The bird object
     * @return true if collision occurred, false otherwise
     */
    public boolean detectCeilingCollision(Bird bird) {
        double birdY = bird.getYPosition();
        
        return (birdY <= ceilingLevel);
    }

    /**
     * Checks if the bird has collided with anything (pipes, ground, or ceiling).
     *
     * @param bird The bird object
     * @param pipe The pipe object
     * @return true if any collision occurred, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe pipe) {
        return detectPipeCollision(bird, pipe) || 
               detectGroundCollision(bird) || 
               detectCeilingCollision(bird);
    }
}