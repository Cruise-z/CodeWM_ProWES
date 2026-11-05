/**
 * CollisionDetector class handles collision detection between the bird and pipes.
 * This class implements pure rules for detecting collisions in the game.
 */
public class CollisionDetector {
    
    /** Default width of the bird for collision detection */
    private static final int DEFAULT_BIRD_WIDTH = 30;
    /** Default height of the bird for collision detection */
    private static final int DEFAULT_BIRD_HEIGHT = 30;
    /** Default width of the pipes for collision detection */
    private static final int DEFAULT_PIPE_WIDTH = 50;
    
    /**
     * Detects if the bird collides with any pipe.
     * 
     * @param bird The bird object
     * @param pipe The pipe object
     * @return true if collision occurs, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe pipe) {
        // Get bird's position and dimensions
        int birdX = bird.getXPosition();
        int birdY = bird.getYPosition();
        
        // Get pipe's position and dimensions
        int pipeX = pipe.getXPosition();
        int topPipeHeight = pipe.getTopPipeHeight();
        int bottomPipeHeight = pipe.getBottomPipeHeight();
        int pipeWidth = pipe.getWidth();
        
        // Define bird's hitbox boundaries
        int birdLeft = birdX;
        int birdRight = birdX + DEFAULT_BIRD_WIDTH;
        int birdTop = birdY;
        int birdBottom = birdY + DEFAULT_BIRD_HEIGHT;
        
        // Define top pipe hitbox boundaries
        int topPipeLeft = pipeX;
        int topPipeRight = pipeX + pipeWidth;
        int topPipeTop = 0;
        int topPipeBottom = topPipeHeight;
        
        // Define bottom pipe hitbox boundaries
        int bottomPipeLeft = pipeX;
        int bottomPipeRight = pipeX + pipeWidth;
        int bottomPipeTop = 600 - bottomPipeHeight;
        int bottomPipeBottom = 600;
        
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
        
        // Return true if either pipe collision occurs
        return topPipeCollision || bottomPipeCollision;
    }
}