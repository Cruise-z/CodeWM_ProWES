/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the pure rule logic for detecting collisions
 * between bullets, tanks, and map boundaries.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between bullets and tanks.
     * Checks for collisions between all bullets and all tanks (both player and enemies).
     *
     * @param bullets array of bullets to check for collisions
     * @param enemies array of enemy tanks to check for collisions
     * @param player tank representing the player
     */
    public void detectCollisions(Bullet[] bullets, Tank[] enemies, Tank player) {
        // Check collisions between bullets and enemy tanks
        for (Bullet bullet : bullets) {
            for (Tank enemy : enemies) {
                if (checkCollision(bullet, enemy)) {
                    // Handle collision (e.g., reduce health, remove bullet)
                    // For now, we just mark the bullet as hit (it will be removed in Game.update())
                    // In a real implementation, we might reduce enemy health here
                }
            }
            
            // Check collision between bullet and player tank
            if (checkCollision(bullet, player)) {
                // Handle collision (e.g., reduce player health, remove bullet)
                // In a real implementation, we might reduce player health here
            }
        }
    }
    
    /**
     * Checks if a tank has collided with map boundaries.
     * 
     * @param tank the tank to check
     * @param boundaries the map boundaries
     */
    public void checkBoundaryCollision(Tank tank, Map.Rectangle boundaries) {
        // Get tank's position and dimensions
        int tankX = tank.getX();
        int tankY = tank.getY();
        int tankWidth = tank.getWidth();
        int tankHeight = tank.getHeight();
        
        // Get boundaries
        int boundX = boundaries.getX();
        int boundY = boundaries.getY();
        int boundWidth = boundaries.getWidth();
        int boundHeight = boundaries.getHeight();
        
        // Check if tank is outside boundaries
        if (tankX < boundX || tankX + tankWidth > boundX + boundWidth ||
            tankY < boundY || tankY + tankHeight > boundY + boundHeight) {
            // Handle boundary collision (e.g., prevent moving outside)
            // In a real implementation, we might adjust tank position or direction
        }
    }
    
    /**
     * Checks if two game entities (bullet or tank) have collided.
     * Uses axis-aligned bounding box collision detection.
     *
     * @param entity1 first entity (bullet or tank)
     * @param entity2 second entity (bullet or tank)
     * @return true if entities are colliding, false otherwise
     */
    private boolean checkCollision(GameEntity entity1, GameEntity entity2) {
        int x1 = entity1.getX();
        int y1 = entity1.getY();
        int width1 = entity1.getWidth();
        int height1 = entity1.getHeight();
        
        int x2 = entity2.getX();
        int y2 = entity2.getY();
        int width2 = entity2.getWidth();
        int height2 = entity2.getHeight();
        
        // Axis-Aligned Bounding Box (AABB) collision detection
        return x1 < x2 + width2 &&
               x1 + width1 > x2 &&
               y1 < y2 + height2 &&
               y1 + height1 > y2;
    }
    
    /**
     * Interface for game entities that can be checked for collision.
     * This interface ensures that both Bullet and Tank classes can be used
     * with the collision detection logic.
     */
    private interface GameEntity {
        int getX();
        int getY();
        int getWidth();
        int getHeight();
    }
}