/**
 * Detects collisions between the bird and pipes in the Flappy Bird game.
 * Implements pure collision detection logic without any UI or environment dependencies.
 */
public class CollisionDetector {
    
    /** Default width of the bird for collision detection */
    private static final int BIRD_WIDTH = 30;
    
    /** Default height of the bird for collision detection */
    private static final int BIRD_HEIGHT = 30;
    
    /** Default gap size between pipes for collision detection */
    private static final int PIPE_GAP = 150;
    
    /** Default pipe width for collision detection */
    private static final int PIPE_WIDTH = 50;
    
    /**
     * Detects if there is a collision between the bird and a pipe.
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
        
        // Check if bird's x position is within the pipe's horizontal bounds
        if (birdX + BIRD_WIDTH > pipeX && birdX < pipeX + PIPE_WIDTH) {
            // Check if bird collides with top pipe
            if (birdY < topPipeHeight) {
                return true;
            }
            
            // Check if bird collides with bottom pipe
            if (birdY + BIRD_HEIGHT > 400 - bottomPipeHeight) {
                return true;
            }
        }
        
        return false;
    }
    
    /**
     * Detects if the bird has hit the ground or ceiling.
     * 
     * @param bird The bird object
     * @return true if bird hits ground or ceiling, false otherwise
     */
    public boolean detectBoundaryCollision(Bird bird) {
        int birdY = bird.getYPosition();
        
        // Bird hits the ground (y position exceeds 400)
        if (birdY + BIRD_HEIGHT > 400) {
            return true;
        }
        
        // Bird hits the ceiling (y position less than 0)
        if (birdY < 0) {
            return true;
        }
        
        return false;
    }
}