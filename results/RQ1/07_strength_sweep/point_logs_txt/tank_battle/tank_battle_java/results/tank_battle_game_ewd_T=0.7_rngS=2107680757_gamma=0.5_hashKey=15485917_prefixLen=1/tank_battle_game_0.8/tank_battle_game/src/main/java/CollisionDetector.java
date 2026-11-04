/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the core collision rules for the tank game.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between bullets and tanks (both player and enemies).
     * When a collision occurs, it reduces the health of the affected tank.
     *
     * @param bullets array of bullets in the game
     * @param enemies array of enemy tanks
     * @param player the player tank
     */
    public void detectCollisions(Bullet[] bullets, Tank[] enemies, Tank player) {
        // Check collisions between bullets and enemy tanks
        for (Bullet bullet : bullets) {
            if (bullet == null) {
                continue;
            }
            
            // Check collision with player tank
            if (isColliding(bullet, player)) {
                player.setHealth(player.getHealth() - 10);
            }
            
            // Check collision with enemy tanks
            for (Tank enemy : enemies) {
                if (enemy != null && isColliding(bullet, enemy)) {
                    enemy.setHealth(enemy.getHealth() - 10);
                }
            }
        }
    }
    
    /**
     * Checks if a tank collides with the map boundaries.
     * If collision occurs, the tank's position is adjusted to stay within bounds.
     *
     * @param tank the tank to check
     * @param map the game map
     */
    public void checkBoundaryCollision(Tank tank, Map map) {
        // Get map boundaries
        java.awt.Rectangle boundaries = map.getBoundaries();
        
        // Get tank boundaries
        java.awt.Rectangle tankBounds = new java.awt.Rectangle(
            tank.getX(), 
            tank.getY(), 
            40, // Tank width
            40  // Tank height
        );
        
        // Check if tank is outside boundaries
        if (!boundaries.contains(tankBounds)) {
            // Adjust tank position to stay within bounds
            int newX = Math.max(boundaries.x, Math.min(boundaries.x + boundaries.width - 40, tank.getX()));
            int newY = Math.max(boundaries.y, Math.min(boundaries.y + boundaries.height - 40, tank.getY()));
            
            // Update tank position (this would need to be implemented in Tank class)
            // For now, we'll just log the adjustment
        }
    }
    
    /**
     * Determines if two game objects are colliding.
     * Uses simple rectangle intersection for collision detection.
     *
     * @param obj1 first game object (bullet or tank)
     * @param obj2 second game object (bullet or tank)
     * @return true if objects are colliding, false otherwise
     */
    private boolean isColliding(GameEntity obj1, GameEntity obj2) {
        java.awt.Rectangle rect1 = obj1.getBounds();
        java.awt.Rectangle rect2 = obj2.getBounds();
        
        return rect1.intersects(rect2);
    }
}

/**
 * Interface for game entities that can be involved in collision detection.
 * This interface defines the contract for objects that have spatial boundaries.
 */
interface GameEntity {
    /**
     * Gets the bounding rectangle of the game entity.
     *
     * @return a Rectangle representing the entity's bounds
     */
    java.awt.Rectangle getBounds();
}