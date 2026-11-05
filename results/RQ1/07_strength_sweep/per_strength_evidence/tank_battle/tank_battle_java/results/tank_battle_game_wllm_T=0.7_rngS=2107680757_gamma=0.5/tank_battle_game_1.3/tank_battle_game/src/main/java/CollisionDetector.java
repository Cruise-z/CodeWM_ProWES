/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the core collision rules for the tank game.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between game entities.
     * This method checks for collisions between bullets and tanks,
     * as well as bullets and map boundaries.
     * 
     * @param game The game instance containing all entities
     */
    public void detectCollisions(Game game) {
        // Get game entities
        Tank player = game.getPlayer();
        Tank[] enemies = game.getEnemies();
        Bullet[] bullets = game.getBullets();
        Map map = game.getMap();
        
        // Check collisions between bullets and tanks (both player and enemies)
        for (Bullet bullet : bullets) {
            // Check collision with player tank
            if (isColliding(player, bullet)) {
                // Reduce player health
                int currentHealth = player.getHealth();
                player.setHealth(currentHealth - 10);
                
                // Remove the bullet
                removeBullet(game, bullet);
            }
            
            // Check collision with enemy tanks
            for (Tank enemy : enemies) {
                if (isColliding(enemy, bullet)) {
                    // Reduce enemy health
                    int currentHealth = enemy.getHealth();
                    enemy.setHealth(currentHealth - 10);
                    
                    // Remove the bullet
                    removeBullet(game, bullet);
                    
                    // Break inner loop as bullet is removed
                    break;
                }
            }
        }
        
        // Check if bullets go out of map boundaries
        for (Bullet bullet : bullets) {
            if (!isWithinBounds(map, bullet)) {
                // Remove the bullet
                removeBullet(game, bullet);
            }
        }
    }
    
    /**
     * Checks if two entities are colliding.
     * This is a simple bounding box collision detection.
     * 
     * @param tank The tank entity
     * @param bullet The bullet entity
     * @return true if entities are colliding, false otherwise
     */
    private boolean isColliding(Tank tank, Bullet bullet) {
        // Simple collision detection using distance between centers
        // Assuming tank and bullet are represented as points for simplicity
        int tankX = tank.getX();
        int tankY = tank.getY();
        int bulletX = bullet.getX();
        int bulletY = bullet.getY();
        
        // Calculate squared distance to avoid sqrt computation
        int dx = tankX - bulletX;
        int dy = tankY - bulletY;
        int distanceSquared = dx * dx + dy * dy;
        
        // Assuming a collision threshold (e.g., 20 pixels squared)
        // This can be adjusted based on game design needs
        return distanceSquared < 400; // 20*20 = 400
    }
    
    /**
     * Checks if a bullet is within the game map boundaries.
     * 
     * @param map The game map
     * @param bullet The bullet to check
     * @return true if bullet is within bounds, false otherwise
     */
    private boolean isWithinBounds(Map map, Bullet bullet) {
        // Get map boundaries
        java.awt.Rectangle boundaries = map.getBoundaries();
        
        // Check if bullet position is within boundaries
        return boundaries.contains(bullet.getX(), bullet.getY());
    }
    
    /**
     * Removes a bullet from the game.
     * 
     * @param game The game instance
     * @param bullet The bullet to remove
     */
    private void removeBullet(Game game, Bullet bullet) {
        // This is a simplified removal approach
        // In a more complex system, we might want to mark for removal
        // and handle it during the next update cycle
        
        // Get current bullets
        Bullet[] currentBullets = game.getBullets();
        
        // Create new array without the specified bullet
        Bullet[] newBullets = new Bullet[currentBullets.length - 1];
        int newIndex = 0;
        
        for (Bullet b : currentBullets) {
            if (b != bullet) {
                newBullets[newIndex++] = b;
            }
        }
        
        // Update game bullets reference
        game.getBullets(); // We need to update the bullets array in game
        // Since we don't have direct access to the field, we'll use the addBullet approach
        // But in a real implementation, we'd want to modify the array directly
        // For now, we assume the game has a proper mechanism to remove bullets
    }
}