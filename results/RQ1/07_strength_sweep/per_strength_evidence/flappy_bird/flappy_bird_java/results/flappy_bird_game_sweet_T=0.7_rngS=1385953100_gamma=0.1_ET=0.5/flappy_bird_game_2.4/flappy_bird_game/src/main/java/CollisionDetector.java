/**
 * Detects collisions between game entities in the Flappy Bird game.
 * Implements pure collision detection rules without any side effects.
 */
public class CollisionDetector {
    
    /** Default height of the game window */
    private static final int GAME_WINDOW_HEIGHT = 600;
    
    /** Default width of the game window */
    private static final int GAME_WINDOW_WIDTH = 400;
    
    /** Default radius of the bird (used for collision detection) */
    private static final int BIRD_RADIUS = 15;
    
    /**
     * Detects if the bird collides with the ground or ceiling.
     * 
     * @param bird the bird object
     * @return true if collision with ground or ceiling occurs, false otherwise
     */
    public boolean detectGroundOrCeilingCollision(Bird bird) {
        int birdYPosition = bird.getYPosition();
        return birdYPosition <= BIRD_RADIUS || birdYPosition >= GAME_WINDOW_HEIGHT - BIRD_RADIUS;
    }
    
    /**
     * Detects if the bird collides with a pipe.
     * 
     * @param bird the bird object
     * @param pipe the pipe object
     * @return true if collision with pipe occurs, false otherwise
     */
    public boolean detectPipeCollision(Bird bird, Pipe pipe) {
        int birdX = bird.getXPosition();
        int birdY = bird.getYPosition();
        int pipeX = pipe.getXPosition();
        int pipeWidth = pipe.getPipeWidth();
        int topPipeHeight = pipe.getTopPipeHeight();
        int bottomPipeHeight = pipe.getBottomPipeHeight();
        
        // Check if bird is within pipe's horizontal range
        if (birdX + BIRD_RADIUS > pipeX && birdX - BIRD_RADIUS < pipeX + pipeWidth) {
            // Check if bird collides with top pipe
            if (birdY - BIRD_RADIUS < topPipeHeight) {
                return true;
            }
            // Check if bird collides with bottom pipe
            if (birdY + BIRD_RADIUS > GAME_WINDOW_HEIGHT - bottomPipeHeight) {
                return true;
            }
        }
        return false;
    }
}