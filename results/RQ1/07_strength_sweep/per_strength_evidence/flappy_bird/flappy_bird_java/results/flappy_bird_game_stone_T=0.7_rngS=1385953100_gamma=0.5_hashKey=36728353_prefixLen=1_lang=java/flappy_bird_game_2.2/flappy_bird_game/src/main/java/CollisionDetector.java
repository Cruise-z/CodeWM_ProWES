/**
 * Detects collisions between game objects in the Flappy Bird game.
 * This class implements pure collision detection rules without any side effects.
 */
public class CollisionDetector {
    
    /** The width of the bird. */
    private static final int BIRD_WIDTH = 30;
    
    /** The height of the bird. */
    private static final int BIRD_HEIGHT = 30;
    
    /** The width of the pipe. */
    private static final int PIPE_WIDTH = 50;
    
    /** The gap between top and bottom pipes. */
    private static final int PIPE_GAP = 150;
    
    /** The height of the game window. */
    private static final int GAME_HEIGHT = 400;
    
    /**
     * Detects if the bird has collided with a pipe or the ground/ceiling.
     * 
     * @param bird The bird object to check for collisions
     * @param pipes The list of pipes to check for collisions
     * @return true if a collision occurred, false otherwise
     */
    public boolean detectCollision(Bird bird, java.util.List<Pipe> pipes) {
        // Check if bird hits the ground or ceiling
        if (bird.getYPosition() < 0 || bird.getYPosition() + BIRD_HEIGHT > GAME_HEIGHT) {
            return true;
        }
        
        // Check collision with each pipe
        for (Pipe pipe : pipes) {
            // Check if bird is within pipe's horizontal range
            if (bird.getXPosition() + BIRD_WIDTH > pipe.getXPosition() && 
                bird.getXPosition() < pipe.getXPosition() + PIPE_WIDTH) {
                
                // Check if bird collides with top pipe
                if (bird.getYPosition() < pipe.getTopHeight()) {
                    return true;
                }
                
                // Check if bird collides with bottom pipe
                if (bird.getYPosition() + BIRD_HEIGHT > pipe.getBottomY()) {
                    return true;
                }
            }
        }
        
        return false;
    }
}