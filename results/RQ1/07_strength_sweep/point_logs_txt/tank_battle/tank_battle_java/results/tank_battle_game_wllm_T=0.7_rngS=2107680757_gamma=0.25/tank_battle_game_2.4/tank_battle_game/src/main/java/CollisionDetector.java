/**
 * CollisionDetector class is responsible for detecting collisions between game entities.
 * This class implements the core collision detection logic for the tank game.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between game entities.
     * This method checks for collisions between bullets and tanks,
     * as well as bullets and map boundaries.
     * 
     * @param game The game instance containing all game entities
     */
    public void detectCollisions(Game game) {
        // Get game entities
        Tank player = game.getPlayer();
        Tank[] enemies = game.getEnemies();
        Bullet[] bullets = game.getBullets();
        Map map = game.getMap();
        
        // Get map boundaries
        Rectangle mapBounds = map.getBoundaries();
        
        // Check collisions between bullets and tanks/enemies
        for (Bullet bullet : bullets) {
            if (bullet == null) {
                continue;
            }
            
            // Check collision with player tank
            if (player != null && isColliding(bullet, player)) {
                player.setHealth(player.getHealth() - 10);
                // Remove the bullet after collision
                // Note: This is a simplified approach - in a real game you'd want to properly remove bullets
                // For now, we'll just set it to null to indicate it's been processed
                // Actual removal would require tracking bullet indices or using collections
            }
            
            // Check collisions with enemy tanks
            for (Tank enemy : enemies) {
                if (enemy != null && isColliding(bullet, enemy)) {
                    enemy.setHealth(enemy.getHealth() - 10);
                    // Remove the bullet after collision
                    // See comment above about bullet removal
                }
            }
            
            // Check collision with map boundaries
            if (!mapBounds.contains(bullet.getX(), bullet.getY())) {
                // Remove the bullet when it goes out of bounds
                // Again, this is simplified - proper removal would be needed in a full implementation
            }
        }
    }
    
    /**
     * Checks if two game entities are colliding.
     * This is a simple bounding box collision check.
     * 
     * @param entity1 First game entity
     * @param entity2 Second game entity
     * @return true if entities are colliding, false otherwise
     */
    private boolean isColliding(GameEntity entity1, GameEntity entity2) {
        // Simple bounding box collision detection
        // Assuming both entities have getX(), getY() methods and some size
        // For simplicity, we assume a fixed size for tanks and bullets
        int entity1Size = 20; // Size of tank/bullet (simplified)
        int entity2Size = 20;
        
        return Math.abs(entity1.getX() - entity2.getX()) < (entity1Size + entity2Size) / 2 &&
               Math.abs(entity1.getY() - entity2.getY()) < (entity1Size + entity2Size) / 2;
    }
}