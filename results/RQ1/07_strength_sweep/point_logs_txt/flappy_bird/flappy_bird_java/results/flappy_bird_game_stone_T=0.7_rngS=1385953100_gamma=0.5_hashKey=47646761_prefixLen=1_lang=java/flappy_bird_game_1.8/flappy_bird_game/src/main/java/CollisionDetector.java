/**
 * Detects collisions between the bird and pipes in the Flappy Bird game.
 * Implements pure collision detection logic without any UI or environment dependencies.
 */
public class CollisionDetector {
    
    /** The width of the bird */
    private static final double BIRD_WIDTH = 40.0;
    
    /** The height of the bird */
    private static final double BIRD_HEIGHT = 30.0;
    
    /**
     * Detects if the bird has collided with any pipe.
     * 
     * @param bird the bird object
     * @param pipe the pipe object
     * @return true if collision detected, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe pipe) {
        // Get bird's position
        double birdX = 100; // Fixed x position for bird as per typical game design
        double birdY = bird.getY();
        
        // Get pipe properties
        double pipeX = pipe.getX();
        double pipeTopHeight = pipe.getTopHeight();
        double pipeBottomTopY = pipe.getBottomPipeTopY();
        double pipeWidth = pipe.getWidth();
        
        // Check collision with top pipe
        if (birdX + BIRD_WIDTH > pipeX && 
            birdX < pipeX + pipeWidth && 
            birdY < pipeTopHeight) {
            return true;
        }
        
        // Check collision with bottom pipe
        if (birdX + BIRD_WIDTH > pipeX && 
            birdX < pipeX + pipeWidth && 
            birdY + BIRD_HEIGHT > pipeBottomTopY) {
            return true;
        }
        
        return false;
    }
}