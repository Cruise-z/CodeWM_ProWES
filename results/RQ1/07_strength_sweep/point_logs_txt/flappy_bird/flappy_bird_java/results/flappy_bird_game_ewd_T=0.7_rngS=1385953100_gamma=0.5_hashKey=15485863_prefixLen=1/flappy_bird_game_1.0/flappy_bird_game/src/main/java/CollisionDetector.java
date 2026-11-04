/**
 * Detects collisions between the bird and pipes in the Flappy Bird game.
 * Implements pure collision detection logic without any UI or environment dependencies.
 */
public class CollisionDetector {
    
    /** Default width of the bird */
    private static final int BIRD_WIDTH = 34;
    
    /** Default height of the bird */
    private static final int BIRD_HEIGHT = 24;
    
    /** Default width of the pipe */
    private static final int PIPE_WIDTH = 50;
    
    /** Default gap between top and bottom pipes */
    private static final int PIPE_GAP = 150;
    
    /**
     * Detects if there is a collision between the bird and any pipe.
     * 
     * @param bird the bird object
     * @param pipes list of pipes to check collision against
     * @return true if collision detected, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe[] pipes) {
        // Get bird's position
        int birdX = bird.getXPosition();
        int birdY = bird.getYPosition();
        
        // Check collision with each pipe
        for (Pipe pipe : pipes) {
            int pipeX = pipe.getXPosition();
            int topPipeHeight = pipe.getTopPipeHeight();
            int bottomPipeHeight = pipe.getBottomPipeHeight();
            
            // Check if bird is within pipe's horizontal bounds
            if (birdX + BIRD_WIDTH > pipeX && birdX < pipeX + PIPE_WIDTH) {
                // Check if bird hits top pipe
                if (birdY < topPipeHeight) {
                    return true;
                }
                
                // Check if bird hits bottom pipe
                if (birdY + BIRD_HEIGHT > 500 - bottomPipeHeight) {
                    return true;
                }
            }
        }
        
        // Check if bird hits the ground or ceiling
        if (birdY <= 0 || birdY + BIRD_HEIGHT >= 500) {
            return true;
        }
        
        return false;
    }
}