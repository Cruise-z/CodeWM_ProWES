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
     * @param pipes List of pipe objects
     * @return true if collision detected, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe[] pipes) {
        // Get bird's position and dimensions
        int birdX = bird.getXPosition();
        int birdY = bird.getYPosition();
        
        // Check collision with each pipe
        for (Pipe pipe : pipes) {
            // Skip null pipes
            if (pipe == null) {
                continue;
            }
            
            int pipeX = pipe.getXPosition();
            int topPipeY = pipe.getTopPipeY();
            int bottomPipeY = pipe.getBottomPipeY();
            
            // Check if bird is within the horizontal bounds of the pipe
            if (birdX + BIRD_WIDTH > pipeX && birdX < pipeX + PIPE_WIDTH) {
                // Check if bird collides with top pipe
                if (birdY < topPipeY + PIPE_HEIGHT) {
                    return true;
                }
                
                // Check if bird collides with bottom pipe
                if (birdY + BIRD_HEIGHT > bottomPipeY) {
                    return true;
                }
            }
            
            // Check if bird hits the ground or ceiling
            if (birdY + BIRD_HEIGHT > 600 || birdY < 0) {
                return true;
            }
        }
        
        return false;
    }
}