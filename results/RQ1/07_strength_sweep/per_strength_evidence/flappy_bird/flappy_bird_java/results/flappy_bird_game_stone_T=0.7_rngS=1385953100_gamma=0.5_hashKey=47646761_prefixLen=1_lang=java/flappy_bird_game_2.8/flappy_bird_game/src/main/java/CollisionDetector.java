/**
 * Detects collisions between game objects in the Flappy Bird game.
 * Implements pure rule logic for collision checking.
 */
public class CollisionDetector {
    
    /** Default pipe width for collision detection */
    private static final int DEFAULT_PIPE_WIDTH = 50;
    
    /** Default bird size for collision detection */
    private static final int DEFAULT_BIRD_SIZE = 30;
    
    /**
     * Detects if the bird has collided with a pipe or the ground/ceiling.
     * 
     * @param bird The bird object
     * @param pipe The pipe object
     * @param windowHeight The height of the game window
     * @return true if collision detected, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe pipe, int windowHeight) {
        // Get bird position and size
        int birdX = bird.getXPosition();
        int birdY = bird.getYPosition();
        int birdSize = DEFAULT_BIRD_SIZE;
        
        // Get pipe position and dimensions
        int pipeX = pipe.getXPosition();
        int pipeWidth = pipe.getPipeWidth();
        int topPipeHeight = pipe.getTopPipeHeight();
        int bottomPipeHeight = pipe.getBottomPipeHeight();
        int gapSize = pipe.getGapSize();
        
        // Check collision with top pipe
        if (birdX + birdSize > pipeX && 
            birdX < pipeX + pipeWidth &&
            birdY < topPipeHeight) {
            return true;
        }
        
        // Check collision with bottom pipe
        if (birdX + birdSize > pipeX && 
            birdX < pipeX + pipeWidth &&
            birdY + birdSize > topPipeHeight + gapSize) {
            return true;
        }
        
        // Check collision with ground
        if (birdY + birdSize > windowHeight) {
            return true;
        }
        
        // Check collision with ceiling
        if (birdY < 0) {
            return true;
        }
        
        return false;
    }
}