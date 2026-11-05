/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the pure rule logic for detecting collisions
 * between tanks, bullets, and map boundaries.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between game entities.
     * This method checks for collisions between bullets and tanks,
     * as well as bullets going out of map bounds.
     *
     * @param game the game instance containing all entities
     */
    public void detectCollisions(Game game) {
        // Get game entities
        Bullet[] bullets = game.getBullets();
        Tank[] enemies = game.getEnemies();
        Tank player = game.getPlayer();
        Map map = game.getMap();
        
        // Check collisions between bullets and tanks
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            
            // Check collision with player tank
            if (checkCollision(bullet, player)) {
                // Reduce player health
                player.setHealth(player.getHealth() - 10);
                
                // Remove bullet
                removeBullet(game, i);
                i--; // Adjust index after removal
                continue;
            }
            
            // Check collision with enemy tanks
            for (int j = 0; j < enemies.length; j++) {
                if (enemies[j] != null && checkCollision(bullet, enemies[j])) {
                    // Reduce enemy health
                    enemies[j].setHealth(enemies[j].getHealth() - 10);
                    
                    // Remove bullet
                    removeBullet(game, i);
                    i--; // Adjust index after removal
                    break;
                }
            }
        }
        
        // Check if bullets go out of bounds
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            if (!isWithinBounds(bullet, map)) {
                // Remove bullet that went out of bounds
                removeBullet(game, i);
                i--; // Adjust index after removal
            }
        }
    }
    
    /**
     * Checks if two game entities collide.
     * Uses axis-aligned bounding box collision detection.
     *
     * @param entity1 first entity to check
     * @param entity2 second entity to check
     * @return true if entities collide, false otherwise
     */
    private boolean checkCollision(GameObject entity1, GameObject entity2) {
        return entity1.getX() < entity2.getX() + entity2.getWidth() &&
               entity1.getX() + entity1.getWidth() > entity2.getX() &&
               entity1.getY() < entity2.getY() + entity2.getHeight() &&
               entity1.getY() + entity1.getHeight() > entity2.getY();
    }
    
    /**
     * Checks if a bullet is within the game boundaries.
     *
     * @param bullet the bullet to check
     * @param map the game map
     * @return true if the bullet is within bounds, false otherwise
     */
    private boolean isWithinBounds(Bullet bullet, Map map) {
        java.awt.Rectangle boundaries = map.getBoundaries();
        return bullet.getX() >= boundaries.x && 
               bullet.getX() + bullet.getWidth() <= boundaries.x + boundaries.width &&
               bullet.getY() >= boundaries.y && 
               bullet.getY() + bullet.getHeight() <= boundaries.y + boundaries.height;
    }
    
    /**
     * Removes a bullet from the game at the specified index.
     *
     * @param game the game instance
     * @param index the index of the bullet to remove
     */
    private void removeBullet(Game game, int index) {
        Bullet[] bullets = game.getBullets();
        Bullet[] newBullets = new Bullet[bullets.length - 1];
        
        // Copy bullets before the removed one
        System.arraycopy(bullets, 0, newBullets, 0, index);
        
        // Copy bullets after the removed one
        System.arraycopy(bullets, index + 1, newBullets, index, 
                        bullets.length - index - 1);
        
        // Update game bullets array
        game.setBullets(newBullets);
    }
}