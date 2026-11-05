/**
 * Detects collisions between the bird and pipes in the Flappy Bird game.
 * Implements pure collision detection logic without any UI or environment dependencies.
 */
public class CollisionDetector {
    
    /** Default height of the bird */
    private static final int BIRD_HEIGHT = 30;
    
    /** Default width of the bird */
    private static final int BIRD_WIDTH = 30;
    
    /** Default height of the pipe */
    private static final int PIPE_HEIGHT = 300;
    
    /** Default width of the pipe */
    private static final int PIPE_WIDTH = 50;
    
    /**
     * Detects if there is a collision between the bird and any pipe.
     * 
     * @param bird The bird object
     * @param pipe The pipe object
     * @return true if collision detected, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe pipe) {
        // Get bird's position and dimensions
        int birdX = bird.getXPosition();
        int birdY = bird.getYPosition();
        
        // Get pipe's position and dimensions
        int pipeX = pipe.getXPosition();
        int topPipeY = pipe.getTopPipeY();
        int bottomPipeY = pipe.getBottomPipeY();
        int gapSize = pipe.getGapSize();
        
        // Check if bird's x position is within the pipe's x range
        if (birdX + BIRD_WIDTH > pipeX && birdX < pipeX + PIPE_WIDTH) {
            // Check if bird's y position collides with top pipe
            if (birdY < topPipeY + PIPE_HEIGHT) {
                return true;
            }
            
            // Check if bird's y position collides with bottom pipe
            if (birdY + BIRD_HEIGHT > bottomPipeY) {
                return true;
            }
        }
        
        // No collision detected
        return false;
    }
}