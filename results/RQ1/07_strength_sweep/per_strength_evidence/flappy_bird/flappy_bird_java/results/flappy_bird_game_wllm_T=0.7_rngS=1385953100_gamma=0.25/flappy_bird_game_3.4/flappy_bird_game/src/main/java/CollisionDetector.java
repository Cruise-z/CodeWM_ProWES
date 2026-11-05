/**
 * CollisionDetector class handles collision detection logic for the Flappy Bird game.
 * It checks for collisions between the bird and pipes, as well as the ground and ceiling.
 */
public class CollisionDetector {
    
    /** Default height of the game window */
    private static final int DEFAULT_WINDOW_HEIGHT = 400;
    
    /** Default width of the game window */
    private static final int DEFAULT_WINDOW_WIDTH = 400;
    
    /** Default ground level position */
    private static final int DEFAULT_GROUND_LEVEL = 380;
    
    /** Default ceiling level position */
    private static final int DEFAULT_CEILING_LEVEL = 20;
    
    /** Height of the game window */
    private int windowHeight;
    
    /** Width of the game window */
    private int windowWidth;
    
    /** Ground level position */
    private int groundLevel;
    
    /** Ceiling level position */
    private int ceilingLevel;

    /**
     * Constructor initializes the collision detector with default values.
     */
    public CollisionDetector() {
        this.windowHeight = DEFAULT_WINDOW_HEIGHT;
        this.windowWidth = DEFAULT_WINDOW_WIDTH;
        this.groundLevel = DEFAULT_GROUND_LEVEL;
        this.ceilingLevel = DEFAULT_CEILING_LEVEL;
    }

    /**
     * Detects if there is a collision between the bird and pipes or boundaries.
     * 
     * @param bird The bird object to check for collisions
     * @param pipe The pipe object to check for collisions
     * @return true if collision occurred, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe pipe) {
        // Get bird's position
        int birdX = bird.getXPosition();
        int birdY = bird.getYPosition();
        
        // Get pipe's position and dimensions
        int pipeX = pipe.getXPosition();
        int topPipeHeight = pipe.getTopPipeHeight();
        int bottomPipeHeight = pipe.getBottomPipeHeight();
        int gapSize = pipe.getGapSize();
        
        // Check collision with ground
        if (birdY >= groundLevel) {
            return true;
        }
        
        // Check collision with ceiling
        if (birdY <= ceilingLevel) {
            return true;
        }
        
        // Check collision with pipes
        // Bird is within the pipe's horizontal range
        if (birdX + 30 > pipeX && birdX < pipeX + 50) {
            // Bird is above the top pipe
            if (birdY < topPipeHeight) {
                return true;
            }
            // Bird is below the bottom pipe
            if (birdY + 30 > groundLevel - bottomPipeHeight) {
                return true;
            }
        }
        
        return false;
    }

    /**
     * Get the height of the game window.
     * 
     * @return window height
     */
    public int getWindowHeight() {
        return windowHeight;
    }

    /**
     * Get the width of the game window.
     * 
     * @return window width
     */
    public int getWindowWidth() {
        return windowWidth;
    }

    /**
     * Get the ground level position.
     * 
     * @return ground level
     */
    public int getGroundLevel() {
        return groundLevel;
    }

    /**
     * Get the ceiling level position.
     * 
     * @return ceiling level
     */
    public int getCeilingLevel() {
        return ceilingLevel;
    }

    /**
     * Set the height of the game window.
     * 
     * @param windowHeight new window height
     */
    public void setWindowHeight(int windowHeight) {
        this.windowHeight = windowHeight;
    }

    /**
     * Set the width of the game window.
     * 
     * @param windowWidth new window width
     */
    public void setWindowWidth(int windowWidth) {
        this.windowWidth = windowWidth;
    }

    /**
     * Set the ground level position.
     * 
     * @param groundLevel new ground level
     */
    public void setGroundLevel(int groundLevel) {
        this.groundLevel = groundLevel;
    }

    /**
     * Set the ceiling level position.
     * 
     * @param ceilingLevel new ceiling level
     */
    public void setCeilingLevel(int ceilingLevel) {
        this.ceilingLevel = ceilingLevel;
    }
}