/**
 * CollisionDetector class handles collision detection between game entities.
 * It implements the core rules for determining when collisions occur.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between bullets and tanks, as well as bullets and map boundaries.
     * 
     * @param game The game instance containing all entities to check for collisions
     */
    public void detectCollisions(Game game) {
        // Get game components
        Bullet[] bullets = game.getBullets();
        Tank[] enemies = game.getEnemies();
        Tank player = game.getPlayer();
        Map map = game.getMap();
        
        // Get map boundaries
        int[] boundaries = map.getBoundaries();
        int mapWidth = boundaries[0];
        int mapHeight = boundaries[1];
        
        // Check collisions for each bullet
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            if (bullet == null) {
                continue;
            }
            
            int bulletX = bullet.getX();
            int bulletY = bullet.getY();
            
            // Check if bullet is out of map bounds
            if (bulletX < 0 || bulletX > mapWidth || bulletY < 0 || bulletY > mapHeight) {
                // Remove bullet from game if it's out of bounds
                removeBullet(game, i);
                continue;
            }
            
            // Check collision with player tank
            if (player != null && isColliding(bulletX, bulletY, player.getX(), player.getY())) {
                // Reduce player health
                player.setHealth(player.getHealth() - 10);
                // Remove bullet
                removeBullet(game, i);
                continue;
            }
            
            // Check collision with each enemy tank
            for (int j = 0; j < enemies.length; j++) {
                Tank enemy = enemies[j];
                if (enemy != null && isColliding(bulletX, bulletY, enemy.getX(), enemy.getY())) {
                    // Reduce enemy health
                    enemy.setHealth(enemy.getHealth() - 10);
                    // Remove bullet
                    removeBullet(game, i);
                    break; // Break after first hit to avoid multiple hits
                }
            }
        }
    }
    
    /**
     * Checks if two objects are colliding based on their coordinates.
     * 
     * @param obj1X X coordinate of first object
     * @param obj1Y Y coordinate of first object
     * @param obj2X X coordinate of second object
     * @param obj2Y Y coordinate of second object
     * @return true if objects are colliding, false otherwise
     */
    private boolean isColliding(int obj1X, int obj1Y, int obj2X, int obj2Y) {
        // Simple collision detection: if distance between objects is less than a threshold
        // For simplicity, assume collision if positions are very close (within 10 pixels)
        int deltaX = Math.abs(obj1X - obj2X);
        int deltaY = Math.abs(obj1Y - obj2Y);
        return deltaX < 10 && deltaY < 10;
    }
    
    /**
     * Removes a bullet from the game at the specified index.
     * 
     * @param game The game instance
     * @param index The index of the bullet to remove
     */
    private void removeBullet(Game game, int index) {
        // This method would ideally modify the bullets array to remove the bullet
        // Since Java arrays have fixed size, we'll need to recreate the array
        Bullet[] oldBullets = game.getBullets();
        Bullet[] newBullets = new Bullet[oldBullets.length - 1];
        
        // Copy elements before the index
        System.arraycopy(oldBullets, 0, newBullets, 0, index);
        // Copy elements after the index
        System.arraycopy(oldBullets, index + 1, newBullets, index, oldBullets.length - index - 1);
        
        // Update the game's bullets array
        game.setBullets(newBullets);
    }
}