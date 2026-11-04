/**
 * Detects collisions between the bird and pipes in the Flappy Bird game.
 * Implements pure collision detection logic without any UI or environment dependencies.
 */
public class CollisionDetector {
    
    /** Default width of the bird for collision detection */
    private static final int DEFAULT_BIRD_WIDTH = 34;
    /** Default height of the bird for collision detection */
    private static final int DEFAULT_BIRD_HEIGHT = 24;
    
    /** Width of the bird */
    private final int birdWidth;
    /** Height of the bird */
    private final int birdHeight;
    
    /**
     * Constructor for CollisionDetector class with default bird dimensions.
     */
    public CollisionDetector() {
        this.birdWidth = DEFAULT_BIRD_WIDTH;
        this.birdHeight = DEFAULT_BIRD_HEIGHT;
    }
    
    /**
     * Constructor for CollisionDetector class with custom bird dimensions.
     *
     * @param birdWidth width of the bird
     * @param birdHeight height of the bird
     */
    public CollisionDetector(int birdWidth, int birdHeight) {
        this.birdWidth = birdWidth;
        this.birdHeight = birdHeight;
    }
    
    /**
     * Detects if the bird has collided with a pipe.
     * 
     * @param bird the bird object
     * @param pipe the pipe object
     * @return true if collision detected, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe pipe) {
        // Get bird position and dimensions
        double birdX = bird.getX();
        double birdY = bird.getY();
        
        // Get pipe position and dimensions
        double pipeX = pipe.getX();
        double topPipeY = pipe.getTopY();
        double bottomPipeY = pipe.getBottomY();
        int pipeWidth = pipe.getWidth();
        int pipeHeight = pipe.getHeight();
        
        // Check if bird's rectangle intersects with top pipe rectangle
        boolean topCollision = birdX + birdWidth > pipeX && 
                              birdX < pipeX + pipeWidth &&
                              birdY + birdHeight > topPipeY && 
                              birdY < topPipeY + pipeHeight;
        
        // Check if bird's rectangle intersects with bottom pipe rectangle
        boolean bottomCollision = birdX + birdWidth > pipeX && 
                                 birdX < pipeX + pipeWidth &&
                                 birdY + birdHeight > bottomPipeY && 
                                 birdY < bottomPipeY + pipeHeight;
        
        // Return true if either collision occurred
        return topCollision || bottomCollision;
    }
    
    /**
     * Detects if the bird has hit the ground or ceiling.
     * 
     * @param bird the bird object
     * @return true if bird hits ground or ceiling, false otherwise
     */
    public boolean detectBoundaryCollision(Bird bird) {
        double birdY = bird.getY();
        
        // Assuming ground level is at y=400 and ceiling is at y=0
        // These values could be made configurable if needed
        return birdY <= 0 || birdY >= 400 - birdHeight;
    }
}