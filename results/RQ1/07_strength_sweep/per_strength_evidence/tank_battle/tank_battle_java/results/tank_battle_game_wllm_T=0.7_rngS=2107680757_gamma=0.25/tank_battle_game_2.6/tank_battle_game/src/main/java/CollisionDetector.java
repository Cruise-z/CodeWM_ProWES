/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the pure rule logic for detecting collisions
 * between tanks, bullets, and map boundaries.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between game entities.
     * This method checks for collisions between bullets and tanks,
     * as well as bullets going out of bounds.
     * 
     * @param game The game instance containing all entities
     */
    public void detectCollisions(Game game) {
        // Get game entities
        Tank player = game.getPlayer();
        Tank[] enemies = game.getEnemies();
        Bullet[] bullets = game.getBullets();
        Map map = game.getMap();
        
        // Check collisions between bullets and tanks
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            
            // Check collision with player tank
            if (isColliding(player, bullet)) {
                // Reduce player health
                player.takeDamage(10);
                
                // Remove bullet
                removeBullet(game, i);
                i--; // Adjust index after removal
                continue;
            }
            
            // Check collision with enemy tanks
            for (int j = 0; j < enemies.length; j++) {
                Tank enemy = enemies[j];
                if (isColliding(enemy, bullet)) {
                    // Reduce enemy health
                    enemy.takeDamage(10);
                    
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
            if (!map.getBoundaries().contains(bullet.getX(), bullet.getY())) {
                // Remove out-of-bounds bullet
                removeBullet(game, i);
                i--; // Adjust index after removal
            }
        }
    }
    
    /**
     * Checks if two entities are colliding.
     * This is a simple bounding box collision detection.
     * 
     * @param entity1 First entity to check
     * @param entity2 Second entity to check
     * @return true if entities are colliding, false otherwise
     */
    private boolean isColliding(Tank entity1, Bullet entity2) {
        // Simple collision detection: check if bullet is within tank's bounding box
        // Assuming tank has a size of 30x30 pixels for collision detection
        int tankX = entity1.getX();
        int tankY = entity1.getY();
        int bulletX = entity2.getX();
        int bulletY = entity2.getY();
        
        // Simple rectangular collision (30x30 tank size)
        return bulletX >= tankX && bulletX <= tankX + 30 &&
               bulletY >= tankY && bulletY <= tankY + 30;
    }
    
    /**
     * Removes a bullet from the game at the specified index.
     * 
     * @param game The game instance
     * @param index The index of the bullet to remove
     */
    private void removeBullet(Game game, int index) {
        // Get current bullets
        Bullet[] bullets = game.getBullets();
        
        // Create new array without the bullet at the specified index
        Bullet[] newBullets = new Bullet[bullets.length - 1];
        
        // Copy elements before the index
        System.arraycopy(bullets, 0, newBullets, 0, index);
        
        // Copy elements after the index
        System.arraycopy(bullets, index + 1, newBullets, index, 
                        bullets.length - index - 1);
        
        // Update bullets array in game
        game.setBullets(newBullets);
    }
}