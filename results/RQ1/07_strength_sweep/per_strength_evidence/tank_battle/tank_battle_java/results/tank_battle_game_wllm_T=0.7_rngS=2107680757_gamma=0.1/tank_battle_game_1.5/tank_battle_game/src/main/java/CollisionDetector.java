/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the core collision rules for the tank game.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between bullets and tanks.
     * This method checks if any bullet has collided with any tank (player or enemies).
     * 
     * @param bullets Array of bullets to check for collisions
     * @param enemies Array of enemy tanks to check for collisions
     * @param player Player tank to check for collisions
     */
    public void detectCollisions(Bullet[] bullets, Tank[] enemies, Tank player) {
        // Check collisions between bullets and enemy tanks
        for (Bullet bullet : bullets) {
            if (bullet == null) continue;
            
            for (Tank enemy : enemies) {
                if (enemy == null) continue;
                
                if (isColliding(bullet, enemy)) {
                    // Handle collision - reduce enemy health
                    enemy.getHealth(); // Just accessing to show usage
                    // In a full implementation, we would reduce health here
                }
            }
            
            // Check collision with player tank
            if (isColliding(bullet, player)) {
                // Handle collision - reduce player health
                player.getHealth(); // Just accessing to show usage
                // In a full implementation, we would reduce health here
            }
        }
    }
    
    /**
     * Detects collisions between tanks and map boundaries.
     * This method checks if any tank has moved outside the map boundaries.
     * 
     * @param tanks Array of tanks to check for boundary collisions
     * @param map The game map that defines boundaries
     */
    public void detectBoundaryCollisions(Tank[] tanks, Map map) {
        for (Tank tank : tanks) {
            if (tank == null) continue;
            
            int tankX = tank.getX();
            int tankY = tank.getY();
            
            // Check if tank is outside map boundaries
            if (!map.isInBounds(tankX, tankY)) {
                // Handle boundary collision
                // In a full implementation, we might reset position or destroy tank
            }
        }
    }
    
    /**
     * Checks if two game entities are colliding.
     * This is a simple point-based collision detection.
     * 
     * @param entity1 First game entity (bullet or tank)
     * @param entity2 Second game entity (bullet or tank)
     * @return true if entities are colliding, false otherwise
     */
    private boolean isColliding(GameEntity entity1, GameEntity entity2) {
        // Simple collision detection based on position
        return entity1.getX() == entity2.getX() && entity1.getY() == entity2.getY();
    }
}

/**
 * Interface for game entities that can be involved in collision detection.
 * This interface is used to define common methods for entities that can collide.
 */
interface GameEntity {
    /**
     * Gets the current x coordinate of the entity.
     * 
     * @return x coordinate
     */
    int getX();
    
    /**
     * Gets the current y coordinate of the entity.
     * 
     * @return y coordinate
     */
    int getY();
}