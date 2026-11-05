/**
 * Detects collisions between the bird and pipes in the Flappy Bird game.
 * This class implements pure collision detection rules without any UI or environment dependencies.
 */
public class CollisionDetector {
    
    /** The width of the bird for collision detection. */
    private static final int BIRD_WIDTH = 30;
    
    /** The height of the bird for collision detection. */
    private static final int BIRD_HEIGHT = 30;
    
    /** The width of the pipe for collision detection. */
    private static final int PIPE_WIDTH = 50;
    
    /** The gap size between pipes for collision detection. */
    private static final int GAP_SIZE = 150;
    
    /**
     * Checks if the bird has collided with any pipe.
     * 
     * @param bird The bird object to check collision for
     * @param pipes The list of pipes to check against
     * @return true if collision occurred, false otherwise
     */
    public boolean detectCollision(Bird bird, java.util.List<Pipe> pipes) {
        double birdX = 0; // Bird is always at x=0 in this simplified model
        double birdY = bird.getYPosition();
        
        // Check collision with each pipe
        for (Pipe pipe : pipes) {
            double pipeX = pipe.getXPosition();
            
            // Check if bird is within pipe's horizontal range
            if (birdX + BIRD_WIDTH > pipeX && birdX < pipeX + PIPE_WIDTH) {
                // Check if bird is above top pipe or below bottom pipe
                if (birdY < pipe.getTopPipeHeight() || 
                    birdY + BIRD_HEIGHT > pipe.getTopPipeHeight() + GAP_SIZE) {
                    return true;
                }
            }
            
            // Check if bird hits the ground or ceiling
            if (birdY <= 0 || birdY + BIRD_HEIGHT >= 400) {
                return true;
            }
        }
        
        return false;
    }
}