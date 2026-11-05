/**
 * Detects collisions between the bird and pipes in the Flappy Bird game.
 * Implements pure rule logic for collision detection.
 */
public class CollisionDetector {
    
    /** Default pipe width for collision detection */
    private static final int DEFAULT_PIPE_WIDTH = 50;
    
    /** Default pipe gap size for collision detection */
    private static final int DEFAULT_GAP_SIZE = 150;
    
    /** Default bird size for collision detection */
    private static final int DEFAULT_BIRD_SIZE = 30;
    
    /**
     * Detects if there is a collision between the bird and pipes.
     * 
     * @param bird The bird object
     * @param pipe The pipe object
     * @return true if collision detected, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe pipe) {
        // Get bird position and dimensions
        int birdX = bird.getXPosition();
        int birdY = bird.getYPosition();
        
        // Get pipe position and dimensions
        int pipeX = pipe.getXPosition();
        int topPipeHeight = pipe.getTopPipeHeight();
        int bottomPipeHeight = pipe.getBottomPipeHeight();
        int pipeWidth = pipe.getPipeWidth();
        
        // Define bird hitbox (simple rectangle)
        int birdLeft = birdX;
        int birdRight = birdX + DEFAULT_BIRD_SIZE;
        int birdTop = birdY;
        int birdBottom = birdY + DEFAULT_BIRD_SIZE;
        
        // Define top pipe hitbox
        int topPipeLeft = pipeX;
        int topPipeRight = pipeX + pipeWidth;
        int topPipeTop = 0;
        int topPipeBottom = topPipeHeight;
        
        // Define bottom pipe hitbox
        int bottomPipeLeft = pipeX;
        int bottomPipeRight = pipeX + pipeWidth;
        int bottomPipeTop = 600 - bottomPipeHeight;
        int bottomPipeBottom = 600;
        
        // Check for collision with top pipe
        boolean topCollision = birdRight > topPipeLeft && 
                              birdLeft < topPipeRight && 
                              birdBottom > topPipeTop && 
                              birdTop < topPipeBottom;
        
        // Check for collision with bottom pipe
        boolean bottomCollision = birdRight > bottomPipeLeft && 
                                 birdLeft < bottomPipeRight && 
                                 birdBottom > bottomPipeTop && 
                                 birdTop < bottomPipeBottom;
        
        return topCollision || bottomCollision;
    }
}