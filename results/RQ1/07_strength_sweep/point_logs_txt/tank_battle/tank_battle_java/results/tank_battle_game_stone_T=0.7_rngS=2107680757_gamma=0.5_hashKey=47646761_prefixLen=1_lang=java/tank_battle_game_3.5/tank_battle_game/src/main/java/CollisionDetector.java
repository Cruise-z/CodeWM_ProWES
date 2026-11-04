/**
 * CollisionDetector class is responsible for detecting collisions between game entities.
 * It implements the core collision detection logic for the tank game.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between bullets and tanks, as well as bullets and map boundaries.
     * This method processes all active bullets and checks for collisions with tanks
     * and map boundaries.
     * 
     * @param game The game instance containing all entities to check for collisions
     */
    public void detectCollisions(Game game) {
        // Get all game entities
        Bullet[] bullets = game.getBullets();
        Tank[] enemies = game.getEnemies();
        Tank player = game.getPlayer();
        Map map = game.getMap();
        
        // Check each bullet for collisions
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            if (bullet == null) {
                continue;
            }
            
            int bulletX = bullet.getX();
            int bulletY = bullet.getY();
            
            // Check if bullet is out of map bounds
            if (!map.isInBounds(bulletX, bulletY)) {
                // Remove bullet from game
                removeBullet(game, i);
                continue;
            }
            
            // Check collision with player tank
            if (player != null && isColliding(bulletX, bulletY, player.getX(), player.getY())) {
                // Reduce player health
                player.setHealth(player.getHealth() - 10);
                // Remove bullet from game
                removeBullet(game, i);
                continue;
            }
            
            // Check collision with enemy tanks
            for (int j = 0; j < enemies.length; j++) {
                Tank enemy = enemies[j];
                if (enemy != null && isColliding(bulletX, bulletY, enemy.getX(), enemy.getY())) {
                    // Reduce enemy health
                    enemy.setHealth(enemy.getHealth() - 10);
                    // Remove bullet from game
                    removeBullet(game, i);
                    break;
                }
            }
        }
    }
    
    /**
     * Helper method to check if two objects are colliding.
     * For simplicity, we use a basic distance-based collision check.
     * 
     * @param x1 X coordinate of first object
     * @param y1 Y coordinate of first object
     * @param x2 X coordinate of second object
     * @param y2 Y coordinate of second object
     * @return true if objects are colliding, false otherwise
     */
    private boolean isColliding(int x1, int y1, int x2, int y2) {
        // Simple collision detection using distance
        int dx = x1 - x2;
        int dy = y1 - y2;
        int distanceSquared = dx * dx + dy * dy;
        // Assuming both objects have a radius of 10 for collision detection
        int collisionRadius = 10;
        return distanceSquared <= collisionRadius * collisionRadius;
    }
    
    /**
     * Helper method to remove a bullet at the specified index.
     * 
     * @param game The game instance
     * @param index The index of the bullet to remove
     */
    private void removeBullet(Game game, int index) {
        Bullet[] bullets = game.getBullets();
        // Create new array with one less element
        Bullet[] newBullets = new Bullet[bullets.length - 1];
        // Copy elements before the index
        System.arraycopy(bullets, 0, newBullets, 0, index);
        // Copy elements after the index
        System.arraycopy(bullets, index + 1, newBullets, index, bullets.length - index - 1);
        // Replace the reference
        game.setBullets(newBullets);
    }
}