/**
 * CollisionDetector class handles collision detection between the bird and pipes.
 * It implements pure rules for detecting collisions in the Flappy Bird game.
 */
public class CollisionDetector {
    
    /** Width of the bird */
    private static final int BIRD_WIDTH = 30;
    /** Height of the bird */
    private static final int BIRD_HEIGHT = 30;
    /** Width of the pipe */
    private static final int PIPE_WIDTH = 50;
    
    /**
     * Detect collision between the bird and a pipe.
     * 
     * @param bird The bird object
     * @param pipe The pipe object
     * @return true if collision occurred, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe pipe) {
        // Get bird's position
        int birdX = bird.getXPosition();
        int birdY = bird.getYPosition();
        
        // Get pipe's position and dimensions
        int pipeX = pipe.getXPosition();
        int topPipeHeight = pipe.getTopPipeHeight();
        int bottomPipeHeight = pipe.getBottomPipeHeight();
        int gapSize = pipe.getGapSize();
        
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
            birdY + BIRD_HEIGHT > 600 - bottomPipeHeight
        );
        
        // Return true if either pipe has collision
        return topPipeCollision || bottomPipeCollision;
    }
    
    /**
     * Check if bird hits the ground or ceiling.
     * 
     * @param bird The bird object
     * @return true if bird hits ground or ceiling, false otherwise
     */
    public boolean detectGroundOrCeilingCollision(Bird bird) {
        int birdY = bird.getYPosition();
        
        // Bird hits the ground (y position exceeds screen height)
        if (birdY + BIRD_HEIGHT > 600) {
            return true;
        }
        
        // Bird hits the ceiling (y position is negative)
        if (birdY < 0) {
            return true;
        }
        
        return false;
    }
}