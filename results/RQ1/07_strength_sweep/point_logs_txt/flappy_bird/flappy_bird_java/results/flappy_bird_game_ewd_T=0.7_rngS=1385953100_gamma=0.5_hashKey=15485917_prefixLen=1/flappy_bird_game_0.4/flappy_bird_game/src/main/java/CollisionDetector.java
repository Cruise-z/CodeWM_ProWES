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
     * Detects if there is a collision between the bird and pipes.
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
        
        // Define the boundaries of the bird
        int birdLeft = birdX;
        int birdRight = birdX + BIRD_WIDTH;
        int birdTop = birdY;
        int birdBottom = birdY + BIRD_HEIGHT;
        
        // Define the boundaries of the top pipe
        int topPipeLeft = pipeX;
        int topPipeRight = pipeX + PIPE_WIDTH;
        int topPipeTop = 0;
        int topPipeBottom = topPipeHeight;
        
        // Define the boundaries of the bottom pipe
        int bottomPipeLeft = pipeX;
        int bottomPipeRight = pipeX + PIPE_WIDTH;
        int bottomPipeTop = topPipeHeight + PIPE_GAP;
        int bottomPipeBottom = 400; // Assuming screen height is 400
        
        // Check for collision with top pipe
        if (birdRight > topPipeLeft && 
            birdLeft < topPipeRight && 
            birdBottom > topPipeTop && 
            birdTop < topPipeBottom) {
            return true;
        }
        
        // Check for collision with bottom pipe
        if (birdRight > bottomPipeLeft && 
            birdLeft < bottomPipeRight && 
            birdBottom > bottomPipeTop && 
            birdTop < bottomPipeBottom) {
            return true;
        }
        
        // No collision detected
        return false;
    }
}