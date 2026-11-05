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
    
    /** Default bird width */
    private static final int DEFAULT_BIRD_WIDTH = 34;
    
    /** Default bird height */
    private static final int DEFAULT_BIRD_HEIGHT = 24;
    
    /** Default pipe width */
    private static final int DEFAULT_PIPE_WIDTH = 50;
    
    /** Game window height */
    private int windowHeight;
    
    /** Game window width */
    private int windowWidth;
    
    /** Ground level position */
    private int groundLevel;
    
    /** Ceiling level position */
    private int ceilingLevel;
    
    /** Bird width */
    private int birdWidth;
    
    /** Bird height */
    private int birdHeight;
    
    /** Pipe width */
    private int pipeWidth;
    
    /**
     * Constructs a new CollisionDetector with default settings.
     */
    public CollisionDetector() {
        this.windowHeight = DEFAULT_WINDOW_HEIGHT;
        this.windowWidth = DEFAULT_WINDOW_WIDTH;
        this.groundLevel = DEFAULT_GROUND_LEVEL;
        this.ceilingLevel = DEFAULT_CEILING_LEVEL;
        this.birdWidth = DEFAULT_BIRD_WIDTH;
        this.birdHeight = DEFAULT_BIRD_HEIGHT;
        this.pipeWidth = DEFAULT_PIPE_WIDTH;
    }
    
    /**
     * Constructs a new CollisionDetector with custom settings.
     *
     * @param windowHeight The height of the game window
     * @param windowWidth The width of the game window
     * @param groundLevel The position of the ground
     * @param ceilingLevel The position of the ceiling
     * @param birdWidth The width of the bird
     * @param birdHeight The height of the bird
     * @param pipeWidth The width of the pipe
     */
    public CollisionDetector(int windowHeight, int windowWidth, int groundLevel, 
                           int ceilingLevel, int birdWidth, int birdHeight, int pipeWidth) {
        this.windowHeight = windowHeight;
        this.windowWidth = windowWidth;
        this.groundLevel = groundLevel;
        this.ceilingLevel = ceilingLevel;
        this.birdWidth = birdWidth;
        this.birdHeight = birdHeight;
        this.pipeWidth = pipeWidth;
    }
    
    /**
     * Detects if the bird has collided with a pipe.
     *
     * @param bird The bird object
     * @param pipe The pipe object
     * @return true if collision detected, false otherwise
     */
    public boolean detectPipeCollision(Bird bird, Pipe pipe) {
        // Get bird position and dimensions
        int birdX = bird.getXPosition();
        int birdY = bird.getYPosition();
        
        // Get pipe position and dimensions
        int pipeX = pipe.getXPosition();
        int topPipeHeight = pipe.getTopPipeHeight();
        int bottomPipeHeight = pipe.getBottomPipeHeight();
        int gapSize = pipe.getGapSize();
        
        // Check if bird's x position is within the pipe's x range
        if (birdX + birdWidth > pipeX && birdX < pipeX + pipeWidth) {
            // Check if bird collides with top pipe
            if (birdY < topPipeHeight) {
                return true;
            }
            
            // Check if bird collides with bottom pipe
            if (birdY + birdHeight > windowHeight - bottomPipeHeight) {
                return true;
            }
        }
        
        return false;
    }
    
    /**
     * Detects if the bird has collided with the ground or ceiling.
     *
     * @param bird The bird object
     * @return true if collision with ground or ceiling, false otherwise
     */
    public boolean detectGroundCeilingCollision(Bird bird) {
        int birdY = bird.getYPosition();
        
        // Check if bird hits the ground
        if (birdY + birdHeight > groundLevel) {
            return true;
        }
        
        // Check if bird hits the ceiling
        if (birdY < ceilingLevel) {
            return true;
        }
        
        return false;
    }
    
    /**
     * Detects if the bird has collided with anything (pipe, ground, or ceiling).
     *
     * @param bird The bird object
     * @param pipe The pipe object
     * @return true if any collision detected, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe pipe) {
        return detectPipeCollision(bird, pipe) || detectGroundCeilingCollision(bird);
    }
}