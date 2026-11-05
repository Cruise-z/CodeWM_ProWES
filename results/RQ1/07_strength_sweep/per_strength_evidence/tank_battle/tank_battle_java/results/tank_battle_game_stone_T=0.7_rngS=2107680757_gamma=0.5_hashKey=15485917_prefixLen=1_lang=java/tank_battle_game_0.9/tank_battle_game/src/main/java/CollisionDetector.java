/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the core collision rules for the tank game.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between game entities and handles appropriate responses.
     * This method checks for collisions between bullets and tanks, and updates
     * the game state accordingly.
     *
     * @param game the current game instance containing all entities
     */
    public void detectCollisions(Game game) {
        // Get game entities
        Bullet[] bullets = game.getBullets();
        Tank[] enemies = game.getEnemies();
        Tank player = game.getPlayer();
        
        // Check collisions between bullets and tanks
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            if (bullet == null) continue;
            
            // Check collision with player tank
            if (isColliding(player, bullet)) {
                player.setHealth(player.getHealth() - 10);
                // Remove the bullet
                removeBullet(game, i);
                continue;
            }
            
            // Check collision with enemy tanks
            for (int j = 0; j < enemies.length; j++) {
                Tank enemy = enemies[j];
                if (enemy == null || enemy.getHealth() <= 0) continue;
                
                if (isColliding(enemy, bullet)) {
                    enemy.setHealth(enemy.getHealth() - 10);
                    // Remove the bullet
                    removeBullet(game, i);
                    break;
                }
            }
        }
    }
    
    /**
     * Checks if two game entities are colliding.
     * This is a simple point-based collision detection.
     *
     * @param entity1 the first game entity
     * @param entity2 the second game entity
     * @return true if the entities are colliding, false otherwise
     */
    private boolean isColliding(Tank entity1, Bullet entity2) {
        // Simple point collision - check if bullet position matches tank position
        return entity1.getX() == entity2.getX() && entity1.getY() == entity2.getY();
    }
    
    /**
     * Removes a bullet from the game at the specified index.
     * This method updates the bullets array to exclude the bullet at the given index.
     *
     * @param game the current game instance
     * @param index the index of the bullet to remove
     */
    private void removeBullet(Game game, int index) {
        // Get current bullets array
        Bullet[] bullets = game.getBullets();
        
        // Create new array with one less element
        Bullet[] newBullets = new Bullet[bullets.length - 1];
        
        // Copy elements before the index
        System.arraycopy(bullets, 0, newBullets, 0, index);
        
        // Copy elements after the index
        System.arraycopy(bullets, index + 1, newBullets, index, bullets.length - index - 1);
        
        // Replace the bullets array
        game.getBullets()[index] = null; // Mark as removed
    }
}