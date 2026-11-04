/**
 * Detects collisions between the bird and pipes in the Flappy Bird game.
 * Implements pure collision detection logic without any UI or environment dependencies.
 */
public class CollisionDetector {
    
    /** Default width of the bird */
    private static final int BIRD_WIDTH = 30;
    
    /** Default height of the bird */
    private static final int BIRD_HEIGHT = 30;
    
    /** Default gap size between top and bottom pipes */
    private static final int PIPE_GAP = 150;
    
    /** Default width of the pipe */
    private static final int PIPE_WIDTH = 50;
    
    /**
     * Detects if there is a collision between the bird and a pipe.
     * 
     * @param bird the bird object
     * @param pipe the pipe object
     * @return true if collision occurs, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe pipe) {
        // Get bird's position and dimensions
        int birdX = bird.getX();
        int birdY = bird.getY();
        
        // Get pipe's position and dimensions
        int pipeX = pipe.getX();
        int topPipeHeight = pipe.getTopPipeHeight();
        int bottomPipeHeight = pipe.getBottomPipeHeight();
        
        // Define bird's boundaries
        int birdLeft = birdX;
        int birdRight = birdX + BIRD_WIDTH;
        int birdTop = birdY;
        int birdBottom = birdY + BIRD_HEIGHT;
        
        // Define pipe boundaries
        int pipeLeft = pipeX;
        int pipeRight = pipeX + PIPE_WIDTH;
        
        // Check if bird's horizontal range overlaps with pipe's horizontal range
        if (birdRight > pipeLeft && birdLeft < pipeRight) {
            // Check if bird hits top pipe
            if (birdBottom > 0 && birdTop < topPipeHeight) {
                return true;
            }
            
            // Check if bird hits bottom pipe
            if (birdTop < 400 && birdBottom > (400 - bottomPipeHeight)) {
                return true;
            }
        }
        
        return false;
    }
}