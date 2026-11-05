/**
 * CollisionDetector class is responsible for detecting collisions between game entities.
 * It implements the core collision rules for the tank game.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between bullets and tanks, as well as bullets and map boundaries.
     * This method updates the state of collided entities accordingly.
     * 
     * @param game The game instance containing all entities to check for collisions
     */
    public void detectCollisions(Game game) {
        // Get all game entities
        Tank player = game.getPlayer();
        Tank[] enemies = game.getEnemies();
        Bullet[] bullets = game.getBullets();
        Map map = game.getMap();
        
        // Get map boundaries
        java.awt.Rectangle mapBounds = map.getBoundaries();
        
        // Check collisions between bullets and tanks
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            if (bullet == null) continue;
            
            // Check collision with player tank
            if (isColliding(player, bullet)) {
                player.setHealth(player.getHealth() - 10);
                // Remove the bullet after collision
                removeBulletAt(game, i);
                continue;
            }
            
            // Check collision with enemy tanks
            for (int j = 0; j < enemies.length; j++) {
                Tank enemy = enemies[j];
                if (enemy == null) continue;
                
                if (isColliding(enemy, bullet)) {
                    enemy.setHealth(enemy.getHealth() - 10);
                    // Remove the bullet after collision
                    removeBulletAt(game, i);
                    break;
                }
            }
        }
        
        // Check collisions between bullets and map boundaries
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            if (bullet == null) continue;
            
            // Check if bullet is out of map bounds
            if (!mapBounds.contains(bullet.getX(), bullet.getY())) {
                // Remove the bullet
                removeBulletAt(game, i);
            }
        }
    }
    
    /**
     * Checks if two game entities are colliding.
     * For simplicity, uses bounding box collision detection.
     * 
     * @param entity1 First entity to check
     * @param entity2 Second entity to check
     * @return true if entities are colliding, false otherwise
     */
    private boolean isColliding(Tank entity1, Bullet entity2) {
        // Simple bounding box collision - assuming tank is 20x20 and bullet is 5x5
        int tankX = entity1.getX();
        int tankY = entity1.getY();
        int bulletX = entity2.getX();
        int bulletY = entity2.getY();
        
        // Check if bullet is within tank's bounding box
        return (bulletX >= tankX && bulletX <= tankX + 20 &&
                bulletY >= tankY && bulletY <= tankY + 20);
    }
    
    /**
     * Removes a bullet at the specified index from the game's bullet array.
     * 
     * @param game The game instance
     * @param index The index of the bullet to remove
     */
    private void removeBulletAt(Game game, int index) {
        Bullet[] bullets = game.getBullets();
        if (index >= 0 && index < bullets.length) {
            // Create new array with one less element
            Bullet[] newBullets = new Bullet[bullets.length - 1];
            
            // Copy elements before the index
            System.arraycopy(bullets, 0, newBullets, 0, index);
            
            // Copy elements after the index
            System.arraycopy(bullets, index + 1, newBullets, index, 
                           bullets.length - index - 1);
            
            // Update the game's bullet array reference
            game.setBullets(newBullets);
        }
    }
}