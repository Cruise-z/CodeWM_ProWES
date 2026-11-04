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
        // Check if bird hits the ground or ceiling
        if (bird.getYPosition() >= groundLevel || bird.getYPosition() <= ceilingLevel) {
            return true;
        }
        
        // Check if bird hits the pipe
        // Bird's hitbox boundaries
        int birdLeft = bird.getXPosition();
        int birdRight = bird.getXPosition() + 30; // Assuming bird width is 30
        int birdTop = bird.getYPosition();
        int birdBottom = bird.getYPosition() + 30; // Assuming bird height is 30
        
        // Top pipe boundaries
        int topPipeLeft = pipe.getXPosition();
        int topPipeRight = pipe.getXPosition() + 50; // Assuming pipe width is 50
        int topPipeTop = 0;
        int topPipeBottom = pipe.getTopPipeHeight();
        
        // Bottom pipe boundaries
        int bottomPipeLeft = pipe.getXPosition();
        int bottomPipeRight = pipe.getXPosition() + 50; // Assuming pipe width is 50
        int bottomPipeTop = pipe.getTopPipeHeight() + pipe.getGapSize();
        int bottomPipeBottom = windowHeight;
        
        // Check collision with top pipe
        if (birdRight > topPipeLeft && 
            birdLeft < topPipeRight && 
            birdBottom > topPipeTop && 
            birdTop < topPipeBottom) {
            return true;
        }
        
        // Check collision with bottom pipe
        if (birdRight > bottomPipeLeft && 
            birdLeft < bottomPipeRight && 
            birdBottom > bottomPipeTop && 
            birdTop < bottomPipeBottom) {
            return true;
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