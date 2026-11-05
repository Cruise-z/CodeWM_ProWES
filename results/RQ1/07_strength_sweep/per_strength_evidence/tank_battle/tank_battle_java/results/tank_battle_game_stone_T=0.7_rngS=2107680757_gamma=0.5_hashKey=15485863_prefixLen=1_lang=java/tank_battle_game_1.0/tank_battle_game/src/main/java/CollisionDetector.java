/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the pure rule logic for detecting collisions
 * between tanks, bullets, and map boundaries.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between game entities.
     * Checks for collisions between bullets and tanks, and ensures
     * bullets don't go out of map bounds.
     *
     * @param game the game instance containing all entities
     */
    public void detectCollisions(Game game) {
        // Get game entities
        Bullet[] bullets = game.getBullets();
        Tank[] enemies = game.getEnemies();
        Tank player = game.getPlayer();
        Map map = game.getMap();
        
        // Get map boundaries
        java.awt.Rectangle mapBounds = map.getBoundaries();
        
        // Check each bullet for collisions
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            if (bullet == null) {
                continue;
            }
            
            // Check if bullet is out of map bounds
            if (!mapBounds.contains(bullet.getX(), bullet.getY())) {
                // Remove bullet that went out of bounds
                removeBullet(game, i);
                continue;
            }
            
            // Check collision with player tank
            if (player != null && isColliding(bullet, player)) {
                // Reduce player health
                player.setHealth(player.getHealth() - 10);
                // Remove bullet
                removeBullet(game, i);
                continue;
            }
            
            // Check collision with enemy tanks
            for (int j = 0; j < enemies.length; j++) {
                Tank enemy = enemies[j];
                if (enemy != null && isColliding(bullet, enemy)) {
                    // Reduce enemy health
                    enemy.setHealth(enemy.getHealth() - 10);
                    // Remove bullet
                    removeBullet(game, i);
                    break;
                }
            }
        }
    }
    
    /**
     * Checks if two game entities are colliding.
     * Assumes simple rectangular collision detection.
     *
     * @param entity1 first entity
     * @param entity2 second entity
     * @return true if entities are colliding, false otherwise
     */
    private boolean isColliding(GameEntity entity1, GameEntity entity2) {
        // Simple rectangular collision check
        int x1 = entity1.getX();
        int y1 = entity1.getY();
        int x2 = entity2.getX();
        int y2 = entity2.getY();
        
        // Assuming both entities have a size of 50x50 for collision detection
        int size = 50;
        
        return (x1 < x2 + size &&
                x1 + size > x2 &&
                y1 < y2 + size &&
                y1 + size > y2);
    }
    
    /**
     * Removes a bullet from the game at the specified index.
     * 
     * @param game the game instance
     * @param index the index of the bullet to remove
     */
    private void removeBullet(Game game, int index) {
        // Get current bullets array
        Bullet[] currentBullets = game.getBullets();
        
        // Create new array with one less element
        Bullet[] newBullets = new Bullet[currentBullets.length - 1];
        
        // Copy elements before the removed index
        System.arraycopy(currentBullets, 0, newBullets, 0, index);
        
        // Copy elements after the removed index
        System.arraycopy(currentBullets, index + 1, newBullets, index, 
                        currentBullets.length - index - 1);
        
        // Update game's bullets array
        game.setBullets(newBullets);
    }
}