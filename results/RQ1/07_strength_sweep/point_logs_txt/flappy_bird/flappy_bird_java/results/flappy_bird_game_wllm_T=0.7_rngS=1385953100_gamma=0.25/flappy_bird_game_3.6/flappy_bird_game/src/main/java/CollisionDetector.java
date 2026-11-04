/**
 * CollisionDetector class handles collision detection logic for the Flappy Bird game.
 * It checks for collisions between the bird and pipes, as well as bird and ground/celling.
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
     * Detects if there is a collision between the bird and any pipe.
     * 
     * @param bird The bird object to check collision for
     * @param pipe The pipe object to check collision with
     * @return true if collision occurs, false otherwise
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
        
        // Bird's hitbox boundaries
        int birdLeft = birdX;
        int birdRight = birdX + 30; // Assuming bird width is 30
        int birdTop = birdY;
        int birdBottom = birdY + 30; // Assuming bird height is 30
        
        // Top pipe hitbox boundaries
        int topPipeLeft = pipeX;
        int topPipeRight = pipeX + 50; // Assuming pipe width is 50
        int topPipeTop = 0;
        int topPipeBottom = topPipeHeight;
        
        // Bottom pipe hitbox boundaries
        int bottomPipeLeft = pipeX;
        int bottomPipeRight = pipeX + 50; // Assuming pipe width is 50
        int bottomPipeTop = topPipeHeight + gapSize;
        int bottomPipeBottom = windowHeight;
        
        // Check if bird collides with top pipe
        boolean topPipeCollision = birdRight > topPipeLeft && 
                                   birdLeft < topPipeRight && 
                                   birdBottom > topPipeTop && 
                                   birdTop < topPipeBottom;
        
        // Check if bird collides with bottom pipe
        boolean bottomPipeCollision = birdRight > bottomPipeLeft && 
                                      birdLeft < bottomPipeRight && 
                                      birdBottom > bottomPipeTop && 
                                      birdTop < bottomPipeBottom;
        
        return topPipeCollision || bottomPipeCollision;
    }

    /**
     * Detects if the bird has collided with the ground or ceiling.
     * 
     * @param bird The bird object to check collision for
     * @return true if collision with ground or ceiling occurs, false otherwise
     */
    public boolean detectGroundOrCeilingCollision(Bird bird) {
        int birdY = bird.getYPosition();
        
        // Check if bird hits the ground or ceiling
        return birdY >= groundLevel || birdY <= ceilingLevel;
    }

    /**
     * Set the height of the game window.
     * 
     * @param windowHeight new height of the game window
     */
    public void setWindowHeight(int windowHeight) {
        this.windowHeight = windowHeight;
    }

    /**
     * Set the width of the game window.
     * 
     * @param windowWidth new width of the game window
     */
    public void setWindowWidth(int windowWidth) {
        this.windowWidth = windowWidth;
    }

    /**
     * Set the ground level position.
     * 
     * @param groundLevel new ground level position
     */
    public void setGroundLevel(int groundLevel) {
        this.groundLevel = groundLevel;
    }

    /**
     * Set the ceiling level position.
     * 
     * @param ceilingLevel new ceiling level position
     */
    public void setCeilingLevel(int ceilingLevel) {
        this.ceilingLevel = ceilingLevel;
    }
}