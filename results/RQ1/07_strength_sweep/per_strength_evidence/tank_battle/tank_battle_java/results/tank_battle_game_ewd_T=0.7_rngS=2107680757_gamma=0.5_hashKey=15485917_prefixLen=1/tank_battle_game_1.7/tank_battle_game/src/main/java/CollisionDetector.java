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
     *
     * @param tank the tank to check collision with
     * @param bulletX the x coordinate of the bullet
     * @param bulletY the y coordinate of the bullet
     * @return true if collision occurs, false otherwise
     */
    private boolean isColliding(Tank tank, int bulletX, int bulletY) {
        int tankX = tank.getX();
        int tankY = tank.getY();
        
        // Simple distance-based collision detection
        int dx = tankX - bulletX;
        int dy = tankY - bulletY;
        int distanceSquared = dx * dx + dy * dy;
        
        // Assuming tank size is 20x20, collision threshold is 200 (sqrt(20*20 + 20*20))
        return distanceSquared <= 200;
    }
    
    /**
     * Removes a bullet from the array at the specified index.
     * This method shifts all elements after the index to the left to fill the gap.
     *
     * @param bullets the array of bullets
     * @param index the index of the bullet to remove
     */
    private void removeBullet(Bullet[] bullets, int index) {
        // Shift elements to the left to overwrite the removed bullet
        for (int i = index; i < bullets.length - 1; i++) {
            bullets[i] = bullets[i + 1];
        }
        // Set last element to null to allow garbage collection
        bullets[bullets.length - 1] = null;
    }
}