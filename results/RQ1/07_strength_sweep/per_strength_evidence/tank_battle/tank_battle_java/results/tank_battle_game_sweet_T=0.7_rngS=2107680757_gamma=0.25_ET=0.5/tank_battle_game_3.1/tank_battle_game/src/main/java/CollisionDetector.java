/**
 * CollisionDetector class is responsible for detecting collisions between game entities.
 * This class implements the core collision detection logic for the tank game.
 */
public class CollisionDetector {
    // Collision detection results
    private boolean[] collisions;
    
    /**
     * Constructor initializes the collision detector.
     * Sets up internal state for tracking collisions.
     */
    public CollisionDetector() {
        // Initialize collisions array - size will be determined by game logic
        this.collisions = new boolean[0];
    }
    
    /**
     * Detect collisions between bullets, enemies, player, and map boundaries.
     * This method checks for collisions between bullets and tanks, as well as 
     * boundary collisions for bullets.
     * 
     * @param bullets Array of active bullets in the game
     * @param enemies Array of enemy tanks
     * @param player The player tank
     * @param map The game map
     */
    public void detectCollisions(Bullet[] bullets, Tank[] enemies, Tank player, Map map) {
        // Get map boundaries
        java.awt.Rectangle mapBounds = map.getBoundaries();
        
        // Reset collisions array
        collisions = new boolean[bullets.length];
        
        // Check each bullet for collisions
        for (int i = 0; i < bullets.length; i++) {
            if (bullets[i] != null) {
                // Check if bullet is out of bounds
                if (!mapBounds.contains(bullets[i].getX(), bullets[i].getY())) {
                    collisions[i] = true;
                    continue;
                }
                
                // Check collision with player tank
                if (player != null) {
                    if (isColliding(bullets[i], player)) {
                        collisions[i] = true;
                        continue;
                    }
                }
                
                // Check collision with enemy tanks
                for (Tank enemy : enemies) {
                    if (enemy != null && isColliding(bullets[i], enemy)) {
                        collisions[i] = true;
                        break;
                    }
                }
            }
        }
    }
    
    /**
     * Helper method to check if two entities are colliding.
     * This is a simple bounding box collision check.
     * 
     * @param bullet The bullet entity
     * @param tank The tank entity
     * @return true if collision detected, false otherwise
     */
    private boolean isColliding(Bullet bullet, Tank tank) {
        // Simple collision detection using bounding boxes
        // Assuming both entities have a size of 30x30 pixels
        int bulletX = bullet.getX();
        int bulletY = bullet.getY();
        int tankX = tank.getX();
        int tankY = tank.getY();
        
        // Simple collision check (rectangle intersection)
        return (bulletX < tankX + 30 && 
                bulletX + 10 > tankX && 
                bulletY < tankY + 30 && 
                bulletY + 10 > tankY);
    }
    
    /**
     * Get the array of collision flags.
     * Each index corresponds to a bullet, true if that bullet has collided.
     * 
     * @return Array of collision flags
     */
    public boolean[] getCollisions() {
        return this.collisions;
    }
}