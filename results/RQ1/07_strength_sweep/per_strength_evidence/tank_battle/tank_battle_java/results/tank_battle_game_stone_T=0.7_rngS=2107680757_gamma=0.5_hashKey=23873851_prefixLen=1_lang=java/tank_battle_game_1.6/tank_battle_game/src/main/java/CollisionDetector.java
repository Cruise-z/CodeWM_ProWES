/**
 * CollisionDetector class handles collision detection between game entities.
 * It implements the core collision rules for the tank game.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between game entities.
     * This method checks for collisions between bullets and tanks,
     * as well as bullets and map boundaries.
     *
     * @param game the current game instance containing all entities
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
            if (bullet == null) {
                continue;
            }
            
            // Check collision with player tank
            if (isColliding(player, bullet)) {
                player.setHealth(player.getHealth() - 10);
                // Remove the bullet after collision
                removeBullet(game, i);
                continue;
            }
            
            // Check collision with enemy tanks
            for (int j = 0; j < enemies.length; j++) {
                Tank enemy = enemies[j];
                if (enemy != null && isColliding(enemy, bullet)) {
                    enemy.setHealth(enemy.getHealth() - 10);
                    // Remove the bullet after collision
                    removeBullet(game, i);
                    break;
                }
            }
        }
        
        // Check if bullets go out of map boundaries
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            if (bullet == null) {
                continue;
            }
            
            java.awt.Rectangle boundaries = map.getBoundaries();
            if (!boundaries.contains(bullet.getX(), bullet.getY())) {
                // Remove the bullet if it goes out of bounds
                removeBullet(game, i);
            }
        }
    }
    
    /**
     * Checks if two game entities are colliding.
     * Uses simple bounding box collision detection.
     *
     * @param entity1 first game entity
     * @param entity2 second game entity
     * @return true if entities are colliding, false otherwise
     */
    private boolean isColliding(Tank entity1, Bullet entity2) {
        // Simple bounding box collision detection
        // Assuming tank is 20x20 pixels and bullet is 5x5 pixels
        int tankX = entity1.getX();
        int tankY = entity1.getY();
        int bulletX = entity2.getX();
        int bulletY = entity2.getY();
        
        // Check if bullet is within tank's bounding box
        return (bulletX >= tankX && bulletX <= tankX + 20 &&
                bulletY >= tankY && bulletY <= tankY + 20);
    }
    
    /**
     * Checks if two game entities are colliding.
     * Uses simple bounding box collision detection.
     *
     * @param entity1 first game entity
     * @param entity2 second game entity
     * @return true if entities are colliding, false otherwise
     */
    private boolean isColliding(Bullet entity1, Tank entity2) {
        // Simply delegate to the other method
        return isColliding(entity2, entity1);
    }
    
    /**
     * Removes a bullet from the game at the specified index.
     * This method properly manages the bullet array to avoid null references.
     *
     * @param game the current game instance
     * @param index the index of the bullet to remove
     */
    private void removeBullet(Game game, int index) {
        Bullet[] bullets = game.getBullets();
        if (index >= 0 && index < bullets.length) {
            // Create a new array with one less element
            Bullet[] newBullets = new Bullet[bullets.length - 1];
            
            // Copy elements before the index
            System.arraycopy(bullets, 0, newBullets, 0, index);
            
            // Copy elements after the index
            System.arraycopy(bullets, index + 1, newBullets, index, 
                            bullets.length - index - 1);
            
            // Replace the old array
            game.setBullets(newBullets);
        }
    }
}