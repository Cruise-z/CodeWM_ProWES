/**
 * Detects collisions between the bird and pipes in the Flappy Bird game.
 * Implements pure collision detection logic without any UI or environment dependencies.
 */
public class CollisionDetector {
    
    /** Screen width for boundary checking */
    private static final int SCREEN_WIDTH = 400;
    
    /** Screen height for boundary checking */
    private static final int SCREEN_HEIGHT = 500;
    
    /** Ground level for bottom boundary checking */
    private static final int GROUND_LEVEL = 450;
    
    /**
     * Detects if there is a collision between the bird and pipes.
     * 
     * @param bird The bird object in the game
     * @param pipe The pipe object in the game
     * @return true if collision detected, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe pipe) {
        // Get bird's position
        int birdX = bird.getXPosition();
        int birdY = bird.getYPosition();
        
        // Get pipe's properties
        int pipeX = pipe.getXPosition();
        int pipeWidth = pipe.getPipeWidth();
        int topPipeHeight = pipe.getTopPipeHeight();
        int bottomPipeHeight = pipe.getBottomPipeHeight();
        int gapSize = pipe.getGapSize();
        
        // Check if bird is outside the screen boundaries
        if (birdY <= 0 || birdY >= GROUND_LEVEL) {
            return true;
        }
        
        // Check if bird collides with top pipe
        if (birdX + 30 > pipeX && 
            birdX < pipeX + pipeWidth && 
            birdY < topPipeHeight) {
            return true;
        }
        
        // Check if bird collides with bottom pipe
        if (birdX + 30 > pipeX && 
            birdX < pipeX + pipeWidth && 
            birdY + 30 > topPipeHeight + gapSize) {
            return true;
        }
        
        return false;
    }
}