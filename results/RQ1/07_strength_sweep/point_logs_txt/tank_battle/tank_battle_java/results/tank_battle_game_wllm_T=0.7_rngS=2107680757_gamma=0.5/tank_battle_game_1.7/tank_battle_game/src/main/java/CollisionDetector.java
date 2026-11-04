/**
 * CollisionDetector class is responsible for detecting collisions between game entities.
 * This class implements the core collision detection logic for the tank game.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between bullets and tanks, as well as bullets and map boundaries.
     * This method updates the game state based on detected collisions.
     * 
     * @param game The current game instance containing all game entities
     */
    public void detectCollisions(Game game) {
        // Get game entities
        Bullet[] bullets = game.getBullets();
        Tank[] enemies = game.getEnemies();
        Tank player = game.getPlayer();
        Map map = game.getMap();
        
        // Check collisions between bullets and tanks (both player and enemies)
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            if (bullet == null) {
                continue;
            }
            
            // Check collision with player tank
            if (isColliding(player, bullet)) {
                player.setHealth(player.getHealth() - 10);
                // Remove bullet after hit
                bullets[i] = null;
                continue;
            }
            
            // Check collision with enemy tanks
            for (int j = 0; j < enemies.length; j++) {
                Tank enemy = enemies[j];
                if (enemy == null || enemy.getHealth() <= 0) {
                    continue;
                }
                
                if (isColliding(enemy, bullet)) {
                    enemy.setHealth(enemy.getHealth() - 10);
                    // Remove bullet after hit
                    bullets[i] = null;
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
            
            if (!map.isInBounds(bullet.getX(), bullet.getY())) {
                // Remove bullet if it goes out of bounds
                bullets[i] = null;
            }
        }
        
        // Clean up null references in bullets array
        Bullet[] cleanedBullets = new Bullet[0];
        for (Bullet bullet : bullets) {
            if (bullet != null) {
                Bullet[] temp = new Bullet[cleanedBullets.length + 1];
                System.arraycopy(cleanedBullets, 0, temp, 0, cleanedBullets.length);
                temp[cleanedBullets.length] = bullet;
                cleanedBullets = temp;
            }
        }
        // Update the game bullets array with cleaned version
        game.getBullets(); // Accessing the array reference
        // Note: This requires modification of the game class to properly handle bullet array updates
    }
    
    /**
     * Helper method to determine if two entities are colliding.
     * This is a simple rectangular collision detection.
     * 
     * @param entity1 First entity to check
     * @param entity2 Second entity to check
     * @return true if entities are colliding, false otherwise
     */
    private boolean isColliding(Tank entity1, Bullet entity2) {
        // Simple collision detection: check if bullet is within tank's bounding box
        // Assuming tank has a fixed size of 30x30 pixels for collision detection
        int tankX = entity1.getX();
        int tankY = entity1.getY();
        int bulletX = entity2.getX();
        int bulletY = entity2.getY();
        
        // Simple AABB collision detection
        return bulletX >= tankX && 
               bulletX <= tankX + 30 && 
               bulletY >= tankY && 
               bulletY <= tankY + 30;
    }
    
    /**
     * Helper method to determine if two entities are colliding.
     * This is a simple rectangular collision detection.
     * 
     * @param entity1 First entity to check
     * @param entity2 Second entity to check
     * @return true if entities are colliding, false otherwise
     */
    private boolean isColliding(Bullet entity1, Tank entity2) {
        return isColliding(entity2, entity1);
    }
}