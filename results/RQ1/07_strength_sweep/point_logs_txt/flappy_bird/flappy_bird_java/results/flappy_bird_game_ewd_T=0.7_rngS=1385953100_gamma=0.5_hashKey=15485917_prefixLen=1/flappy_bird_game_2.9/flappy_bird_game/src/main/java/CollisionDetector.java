/**
 * Detects collisions between the bird and pipes or ground/ceiling in the Flappy Bird game.
 * This class contains pure rules for collision detection without any side effects.
 */
public class CollisionDetector {
    
    /** The height of the game window (used for ground/ceiling collision). */
    private static final int GAME_WINDOW_HEIGHT = 600;
    
    /** The ground level position (bird collides with ground if yPosition >= groundLevel). */
    private static final int GROUND_LEVEL = 550;
    
    /** The ceiling level position (bird collides with ceiling if yPosition <= ceilingLevel). */
    private static final int CEILING_LEVEL = 0;

    /**
     * Detects if there is a collision between the bird and any pipe or with the ground/ceiling.
     * 
     * @param bird The bird object to check for collisions.
     * @param pipes The list of pipes to check for collisions.
     * @return true if a collision occurred, false otherwise.
     */
    public boolean detectCollision(Bird bird, java.util.List<Pipe> pipes) {
        // Check collision with ground
        if (bird.getYPosition() + bird.getHeight() >= GROUND_LEVEL) {
            return true;
        }
        
        // Check collision with ceiling
        if (bird.getYPosition() <= CEILING_LEVEL) {
            return true;
        }
        
        // Check collision with pipes
        for (Pipe pipe : pipes) {
            // Get pipe boundaries
            double pipeX = pipe.getXPosition();
            double pipeTopHeight = pipe.getTopPipeHeight();
            double pipeBottomY = pipeTopHeight + pipe.getPipeGap();
            double pipeBottomHeight = GAME_WINDOW_HEIGHT - pipeBottomY;
            
            // Check if bird's x position is within pipe's horizontal range
            if (bird.getYPosition() + bird.getHeight() > pipeTopHeight && 
                bird.getYPosition() < pipeTopHeight + pipe.getPipeWidth()) {
                
                // Check if bird's y position collides with top pipe
                if (bird.getYPosition() + bird.getHeight() >= pipeTopHeight) {
                    return true;
                }
                
                // Check if bird's y position collides with bottom pipe
                if (bird.getYPosition() <= pipeBottomY) {
                    return true;
                }
            }
        }
        
        return false;
    }
}