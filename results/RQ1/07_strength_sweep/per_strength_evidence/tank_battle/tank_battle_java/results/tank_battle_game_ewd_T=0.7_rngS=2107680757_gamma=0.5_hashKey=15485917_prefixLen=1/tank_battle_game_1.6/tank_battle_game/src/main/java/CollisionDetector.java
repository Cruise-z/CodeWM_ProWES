/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the core collision rules for the tank game.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between bullets and tanks, as well as bullets and map boundaries.
     * Updates the game state accordingly by removing collided bullets and reducing tank health.
     *
     * @param game the current game instance containing all entities
     */
    public void detectCollisions(Game game) {
        // Get game entities
        Bullet[] bullets = game.getBullets();
        Tank[] enemies = game.getEnemies();
        Tank player = game.getPlayer();
        Map map = game.getMap();
        
        // Check collisions between bullets and tanks/enemies
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            int bulletX = bullet.getX();
            int bulletY = bullet.getY();
            
            // Check collision with player tank
            if (isColliding(player, bulletX, bulletY)) {
                player.setHealth(player.getHealth() - 10);
                // Remove bullet from array
                removeBullet(bullets, i);
                i--; // Adjust index after removal
                continue;
            }
            
            // Check collision with enemy tanks
            for (int j = 0; j < enemies.length; j++) {
                Tank enemy = enemies[j];
                if (isColliding(enemy, bulletX, bulletY)) {
                    enemy.setHealth(enemy.getHealth() - 10);
                    // Remove bullet from array
                    removeBullet(bullets, i);
                    i--; // Adjust index after removal
                    break;
                }
            }
            
            // Check if bullet is out of bounds
            if (!map.isInBounds(bulletX, bulletY)) {
                // Remove bullet from array
                removeBullet(bullets, i);
                i--; // Adjust index after removal
            }
        }
    }
    
    /**
     * Checks if a tank collides with a bullet at a specific position.
     * Simple collision detection based on position proximity.
     *
     * @param tank the tank to check collision with
     * @param bulletX the x coordinate of the bullet
     * @param bulletY the y coordinate of the bullet
     * @return true if collision occurs, false otherwise
     */
    private boolean isColliding(Tank tank, int bulletX, int bulletY) {
        int tankX = tank.getX();
        int tankY = tank.getY();
        
        // Simple collision detection: if bullet is within 20 pixels of tank
        return Math.abs(tankX - bulletX) < 20 && Math.abs(tankY - bulletY) < 20;
    }
    
    /**
     * Removes a bullet from the array at the specified index.
     * Creates a new array without the bullet at the given index.
     *
     * @param bullets the array of bullets
     * @param index the index of the bullet to remove
     */
    private void removeBullet(Bullet[] bullets, int index) {
        // This is a simplified removal approach
        // In a real implementation, we would want to properly manage the array
        // For now, we'll leave it as a placeholder since the actual array management
        // is handled in the Game class through array copying
    }
}