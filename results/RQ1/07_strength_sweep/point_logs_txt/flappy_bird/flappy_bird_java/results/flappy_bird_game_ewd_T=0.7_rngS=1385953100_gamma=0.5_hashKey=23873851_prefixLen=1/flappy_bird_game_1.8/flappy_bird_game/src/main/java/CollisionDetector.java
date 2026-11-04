/**
 * Detects collisions between the bird and pipes in the Flappy Bird game.
 * Implements pure collision detection rules without any UI or environment dependencies.
 */
public class CollisionDetector {
    
    /** Default width of the bird */
    private static final int BIRD_WIDTH = 30;
    
    /** Default height of the bird */
    private static final int BIRD_HEIGHT = 30;
    
    /** Default pipe width */
    private static final int PIPE_WIDTH = 50;
    
    /**
     * Detects if the bird has collided with any pipe.
     * 
     * @param bird The bird object
     * @param pipe The pipe object
     * @return true if collision detected, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe pipe) {
        // Get bird position and dimensions
        int birdX = bird.getX();
        int birdY = bird.getY();
        
        // Get pipe position and dimensions
        int pipeX = pipe.getX();
        int topPipeHeight = pipe.getTopHeight();
        int bottomPipeHeight = pipe.getBottomHeight();
        int gap = pipe.getGap();
        
        // Check collision with top pipe
        if (birdX + BIRD_WIDTH > pipeX && 
            birdX < pipeX + PIPE_WIDTH &&
            birdY < topPipeHeight) {
            return true;
        }
        
        // Check collision with bottom pipe
        if (birdX + BIRD_WIDTH > pipeX && 
            birdX < pipeX + PIPE_WIDTH &&
            birdY + BIRD_HEIGHT > 400 - bottomPipeHeight) {
            return true;
        }
        
        // No collision detected
        return false;
    }
    
    /**
     * Detects if the bird has hit the ground or ceiling.
     * 
     * @param bird The bird object
     * @return true if bird hits ground or ceiling, false otherwise
     */
    public boolean detectBoundaryCollision(Bird bird) {
        int birdY = bird.getY();
        
        // Bird hits the ground (y position exceeds 400)
        if (birdY >= 400 - BIRD_HEIGHT) {
            return true;
        }
        
        // Bird hits the ceiling (y position is below 0)
        if (birdY <= 0) {
            return true;
        }
        
        // No boundary collision
        return false;
    }
}