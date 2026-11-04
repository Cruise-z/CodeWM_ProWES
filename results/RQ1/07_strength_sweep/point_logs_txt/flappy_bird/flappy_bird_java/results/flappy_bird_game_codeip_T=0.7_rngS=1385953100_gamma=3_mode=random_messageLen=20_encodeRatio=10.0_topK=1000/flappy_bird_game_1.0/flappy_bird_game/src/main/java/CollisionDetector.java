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
    
    /** Default pipe width */
    private static final int PIPE_WIDTH = 50;
    
    /**
     * Detects if there is a collision between the bird and pipes.
     * 
     * @param bird the bird object
     * @param pipe the pipe object
     * @return true if collision detected, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe pipe) {
        // Get bird coordinates
        int birdX = bird.getX();
        int birdY = bird.getY();
        
        // Get pipe coordinates and dimensions
        int pipeX = pipe.getX();
        int topPipeHeight = pipe.getTopPipeHeight();
        int bottomPipeHeight = pipe.getBottomPipeHeight();
        
        // Define bird hitbox boundaries
        int birdLeft = birdX;
        int birdRight = birdX + BIRD_WIDTH;
        int birdTop = birdY;
        int birdBottom = birdY + BIRD_HEIGHT;
        
        // Define pipe hitbox boundaries
        int pipeLeft = pipeX;
        int pipeRight = pipeX + PIPE_WIDTH;
        
        // Top pipe hitbox
        int topPipeBottom = topPipeHeight;
        
        // Bottom pipe hitbox
        int bottomPipeTop = topPipeHeight + PIPE_GAP;
        int bottomPipeBottom = 400; // Assuming game height is 400
        
        // Check for collision with top pipe
        if (birdRight > pipeLeft && 
            birdLeft < pipeRight && 
            birdBottom > 0 && 
            birdTop < topPipeBottom) {
            return true;
        }
        
        // Check for collision with bottom pipe
        if (birdRight > pipeLeft && 
            birdLeft < pipeRight && 
            birdBottom > bottomPipeTop && 
            birdTop < bottomPipeBottom) {
            return true;
        }
        
        // No collision detected
        return false;
    }
}