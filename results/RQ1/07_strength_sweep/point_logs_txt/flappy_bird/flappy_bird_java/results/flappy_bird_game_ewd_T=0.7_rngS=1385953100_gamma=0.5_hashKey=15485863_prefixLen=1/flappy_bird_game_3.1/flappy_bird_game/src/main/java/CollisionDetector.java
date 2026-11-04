/**
 * Detects collisions between game objects in the Flappy Bird game.
 * Implements pure collision detection rules without any side effects.
 */
public class CollisionDetector {
    
    /** Default width of the bird */
    private static final int DEFAULT_BIRD_WIDTH = 34;
    
    /** Default height of the bird */
    private static final int DEFAULT_BIRD_HEIGHT = 24;
    
    /** Default width of the pipe */
    private static final int DEFAULT_PIPE_WIDTH = 52;
    
    /** Default top pipe height */
    private static final int DEFAULT_TOP_PIPE_HEIGHT = 200;
    
    /** Default bottom pipe height */
    private static final int DEFAULT_BOTTOM_PIPE_HEIGHT = 200;
    
    /** Default gap size between pipes */
    private static final int DEFAULT_GAP_SIZE = 150;
    
    /**
     * Checks if the bird collides with the ground.
     * 
     * @param birdYPosition current y position of the bird
     * @param groundLevel y position of the ground
     * @return true if collision with ground occurs, false otherwise
     */
    public boolean checkGroundCollision(int birdYPosition, int groundLevel) {
        return birdYPosition >= groundLevel - DEFAULT_BIRD_HEIGHT;
    }
    
    /**
     * Checks if the bird collides with the ceiling.
     * 
     * @param birdYPosition current y position of the bird
     * @return true if collision with ceiling occurs, false otherwise
     */
    public boolean checkCeilingCollision(int birdYPosition) {
        return birdYPosition <= 0;
    }
    
    /**
     * Checks if the bird collides with a pipe.
     * 
     * @param birdXPosition x position of the bird
     * @param birdYPosition y position of the bird
     * @param pipeXPosition x position of the pipe
     * @param pipeWidth width of the pipe
     * @param topPipeHeight height of the top pipe
     * @param bottomPipeHeight height of the bottom pipe
     * @param gapSize gap between top and bottom pipes
     * @param screenHeight height of the game screen
     * @return true if collision with pipe occurs, false otherwise
     */
    public boolean checkPipeCollision(
            int birdXPosition, 
            int birdYPosition, 
            int pipeXPosition, 
            int pipeWidth,
            int topPipeHeight, 
            int bottomPipeHeight, 
            int gapSize, 
            int screenHeight) {
        
        // Check if bird is within pipe's horizontal bounds
        if (birdXPosition + DEFAULT_BIRD_WIDTH > pipeXPosition && 
            birdXPosition < pipeXPosition + pipeWidth) {
            
            // Check collision with top pipe
            if (birdYPosition < topPipeHeight) {
                return true;
            }
            
            // Check collision with bottom pipe
            if (birdYPosition + DEFAULT_BIRD_HEIGHT > screenHeight - bottomPipeHeight) {
                return true;
            }
        }
        
        return false;
    }
}