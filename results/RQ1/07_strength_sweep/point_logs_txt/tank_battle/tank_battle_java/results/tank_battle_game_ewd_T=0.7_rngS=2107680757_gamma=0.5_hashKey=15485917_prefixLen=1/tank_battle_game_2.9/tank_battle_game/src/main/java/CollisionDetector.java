/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the core collision rules for the tank game.
 */
public class CollisionDetector {
    
    /** 
     * Detect collisions between game entities and handle appropriate responses.
     * This method checks for collisions between bullets and tanks, and updates
     * the game state accordingly.
     * 
     * @param game Game instance containing all game entities
     */
    public void detectCollisions(Game game) {
        // Get all game entities
        Tank player = game.getPlayer();
        Tank[] enemies = game.getEnemies();
        Bullet[] bullets = game.getBullets();
        Map map = game.getMap();
        
        // Check collisions between bullets and tanks
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            
            // Check if bullet is within map boundaries
            if (!map.isBulletWithinBoundaries(bullet)) {
                // Remove bullet if it goes out of bounds
                continue;
            }
            
            // Check collision with player tank
            if (isColliding(player, bullet)) {
                // Reduce player health
                int currentHealth = player.getHealth();
                player.setHealth(currentHealth - 10);
                
                // Remove the bullet from the game
                removeBulletAtIndex(bullets, i);
                i--; // Adjust index after removal
                continue;
            }
            
            // Check collision with enemy tanks
            for (int j = 0; j < enemies.length; j++) {
                Tank enemy = enemies[j];
                if (enemy == null) {
                    continue;
                }
                
                if (isColliding(enemy, bullet)) {
                    // Reduce enemy health
                    int currentHealth = enemy.getHealth();
                    enemy.setHealth(currentHealth - 10);
                    
                    // Remove the bullet from the game
                    removeBulletAtIndex(bullets, i);
                    i--; // Adjust index after removal
                    break; // Break inner loop as bullet is destroyed
                }
            }
        }
    }
    
    /** 
     * Check if two game entities are colliding.
     * For simplicity, we assume a collision occurs when the distance
     * between their centers is less than a threshold (e.g., 20 pixels).
     * 
     * @param entity1 First game entity
     * @param entity2 Second game entity
     * @return true if entities are colliding, false otherwise
     */
    private boolean isColliding(Tank entity1, Bullet entity2) {
        int x1 = entity1.getX();
        int y1 = entity1.getY();
        int x2 = entity2.getX();
        int y2 = entity2.getY();
        
        // Calculate squared distance to avoid sqrt computation
        int dx = x1 - x2;
        int dy = y1 - y2;
        int distanceSquared = dx * dx + dy * dy;
        
        // Collision threshold (simplified for this implementation)
        int collisionThreshold = 400; // 20 pixels squared
        
        return distanceSquared <= collisionThreshold;
    }
    
    /** 
     * Remove a bullet from the bullets array at the specified index.
     * This method creates a new array without the bullet at the given index.
     * 
     * @param bullets Array of bullets
     * @param index Index of bullet to remove
     */
    private void removeBulletAtIndex(Bullet[] bullets, int index) {
        // Note: This is a simplified implementation for demonstration purposes.
        // In a production system, you might want to use a more efficient data structure
        // like ArrayList or a linked list to avoid creating new arrays repeatedly.
        if (index >= 0 && index < bullets.length) {
            // In a real implementation, you would need to properly manage the bullet array
            // This is a placeholder for the actual removal logic
        }
    }
}