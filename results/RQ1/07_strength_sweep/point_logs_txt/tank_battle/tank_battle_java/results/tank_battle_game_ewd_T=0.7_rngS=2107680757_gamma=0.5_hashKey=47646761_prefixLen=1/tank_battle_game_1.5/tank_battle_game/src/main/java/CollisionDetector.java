/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the pure rule logic for detecting collisions
 * between tanks, bullets, and map boundaries.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between game entities.
     * This method checks for collisions between bullets and tanks,
     * as well as boundary collisions for bullets.
     * 
     * @param game the game instance containing all entities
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
                player.setHealth(player.getHealth() - 10);
                // Remove bullet
                removeBullet(bullets, i);
                i--; // Adjust index after removal
                continue;
            }
            
            // Check collision with enemy tanks
            for (int j = 0; j < enemies.length; j++) {
                Tank enemy = enemies[j];
                if (isColliding(enemy, bullet)) {
                    // Reduce enemy health
                    enemy.setHealth(enemy.getHealth() - 10);
                    // Remove bullet
                    removeBullet(bullets, i);
                    i--; // Adjust index after removal
                    break;
                }
            }
            
            // Check boundary collision for bullet
            if (!isWithinBounds(map, bullet)) {
                // Remove bullet
                removeBullet(bullets, i);
                i--; // Adjust index after removal
            }
        }
    }
    
    /**
     * Checks if two game entities are colliding.
     * 
     * @param entity1 first game entity
     * @param entity2 second game entity
     * @return true if entities are colliding, false otherwise
     */
    private boolean isColliding(Tank entity1, Bullet entity2) {
        // Simple collision detection based on distance
        int dx = entity1.getX() - entity2.getX();
        int dy = entity1.getY() - entity2.getY();
        double distance = Math.sqrt(dx * dx + dy * dy);
        
        // Assume tank radius is 20 and bullet radius is 5
        // Collision occurs if distance is less than sum of radii
        return distance < 25;
    }
    
    /**
     * Checks if a bullet is within the game map boundaries.
     * 
     * @param map the game map
     * @param bullet the bullet to check
     * @return true if bullet is within bounds, false otherwise
     */
    private boolean isWithinBounds(Map map, Bullet bullet) {
        // Get map boundaries
        int mapWidth = map.getWidth();
        int mapHeight = map.getHeight();
        
        // Check if bullet position is within map
        return bullet.getX() >= 0 && bullet.getX() <= mapWidth &&
               bullet.getY() >= 0 && bullet.getY() <= mapHeight;
    }
    
    /**
     * Removes a bullet from the bullet array at the specified index.
     * 
     * @param bullets the array of bullets
     * @param index the index of the bullet to remove
     */
    private void removeBullet(Bullet[] bullets, int index) {
        // Shift elements to fill the gap
        for (int i = index; i < bullets.length - 1; i++) {
            bullets[i] = bullets[i + 1];
        }
        // Set last element to null
        bullets[bullets.length - 1] = null;
    }
}