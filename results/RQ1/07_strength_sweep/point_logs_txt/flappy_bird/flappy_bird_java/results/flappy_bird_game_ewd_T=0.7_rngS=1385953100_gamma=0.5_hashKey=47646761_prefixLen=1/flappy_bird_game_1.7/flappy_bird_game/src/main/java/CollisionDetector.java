/**
 * Detects collisions between the bird and pipes in the Flappy Bird game.
 * Implements pure collision detection logic without any UI or environment dependencies.
 */
public class CollisionDetector {
    
    /** Default width of the bird */
    private static final int BIRD_WIDTH = 30;
    
    /** Default height of the bird */
    private static final int BIRD_HEIGHT = 30;
    
    /** Default width of the pipe */
    private static final int PIPE_WIDTH = 50;
    
    /** Default gap size between top and bottom pipes */
    private static final int PIPE_GAP = 150;
    
    /**
     * Detects if there is a collision between the bird and a pipe.
     * 
     * @param bird the bird object
     * @param pipe the pipe object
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
        
        // Check if bird's bounding box intersects with top pipe
        boolean topPipeCollision = (
            birdX + BIRD_WIDTH > pipeX &&
            birdX < pipeX + PIPE_WIDTH &&
            birdY < topPipeHeight
        );
        
        // Check if bird's bounding box intersects with bottom pipe
        boolean bottomPipeCollision = (
            birdX + BIRD_WIDTH > pipeX &&
            birdX < pipeX + PIPE_WIDTH &&
            birdY + BIRD_HEIGHT > 400 - bottomPipeHeight
        );
        
        return topPipeCollision || bottomPipeCollision;
    }
    
    /**
     * Detects if the bird has hit the ground or ceiling.
     * 
     * @param bird the bird object
     * @return true if bird hits ground or ceiling, false otherwise
     */
    public boolean detectBoundaryCollision(Bird bird) {
        int birdY = bird.getYPosition();
        
        // Bird hits the ground (y position exceeds screen height)
        if (birdY + BIRD_HEIGHT > 400) {
            return true;
        }
        
        // Bird hits the ceiling (y position is negative)
        if (birdY < 0) {
            return true;
        }
        
        return false;
    }
}