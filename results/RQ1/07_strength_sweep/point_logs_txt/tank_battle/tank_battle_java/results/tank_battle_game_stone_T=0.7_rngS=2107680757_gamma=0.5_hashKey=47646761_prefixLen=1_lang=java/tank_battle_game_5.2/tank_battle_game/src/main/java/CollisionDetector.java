/**
 * CollisionDetector class is responsible for detecting collisions between game entities.
 * It implements the core collision detection logic for the tank game.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between game entities.
     * 
     * @param player The player's tank
     * @param enemies Array of enemy tanks
     * @param bullets Array of active bullets
     * @param map The game map
     */
    public void detectCollisions(Tank player, Tank[] enemies, Bullet[] bullets, Map map) {
        // Get map boundaries
        int[] boundaries = map.getBoundaries();
        int mapWidth = boundaries[0];
        int mapHeight = boundaries[1];
        
        // Check bullet collisions with map boundaries
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            if (bullet != null) {
                // Check if bullet is out of map bounds
                if (bullet.getX() < 0 || bullet.getX() > mapWidth || 
                    bullet.getY() < 0 || bullet.getY() > mapHeight) {
                    // Remove bullet from array (mark as null)
                    bullets[i] = null;
                }
            }
        }
        
        // Check player bullet collisions with enemies
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            if (bullet != null) {
                for (Tank enemy : enemies) {
                    if (enemy != null && isColliding(bullet, enemy)) {
                        // Handle collision - remove both bullet and enemy
                        bullets[i] = null;
                        enemy.health = 0; // Assuming health reaches 0 when hit
                        break;
                    }
                }
            }
        }
        
        // Check enemy tank collisions with player
        for (Tank enemy : enemies) {
            if (enemy != null && isColliding(player, enemy)) {
                // Handle collision - reduce player health
                player.health -= 10;
            }
        }
    }
    
    /**
     * Checks if two game entities are colliding.
     * 
     * @param entity1 First game entity (bullet or tank)
     * @param entity2 Second game entity (bullet or tank)
     * @return true if entities are colliding, false otherwise
     */
    private boolean isColliding(GameEntity entity1, GameEntity entity2) {
        // Simple collision detection based on distance
        int x1 = entity1.getX();
        int y1 = entity1.getY();
        int x2 = entity2.getX();
        int y2 = entity2.getY();
        
        // Calculate distance between entities
        int dx = x1 - x2;
        int dy = y1 - y2;
        int distanceSquared = dx * dx + dy * dy;
        
        // Assume each entity has a radius of 20 for collision detection
        int collisionRadius = 20;
        int collisionDistanceSquared = collisionRadius * collisionRadius;
        
        return distanceSquared <= collisionDistanceSquared;
    }
}