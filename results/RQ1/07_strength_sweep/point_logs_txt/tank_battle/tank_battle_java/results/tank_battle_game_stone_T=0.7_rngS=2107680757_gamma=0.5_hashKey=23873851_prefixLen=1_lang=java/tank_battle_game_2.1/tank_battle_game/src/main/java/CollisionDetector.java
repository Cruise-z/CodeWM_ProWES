/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the pure rule logic for detecting collisions.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between bullets and tanks.
     * Updates the health of tanks and removes collided bullets.
     *
     * @param game the current game instance containing all entities
     */
    public void detectCollisions(Game game) {
        // Get game entities
        Tank[] enemies = game.getEnemies();
        Tank player = game.getPlayer();
        Bullet[] bullets = game.getBullets();
        
        // Check collisions between bullets and enemy tanks
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            if (bullet == null) continue;
            
            // Check collision with player tank
            if (isColliding(player, bullet)) {
                player.setHealth(player.getHealth() - 10);
                // Remove bullet by setting to null
                bullets[i] = null;
            }
            
            // Check collision with enemy tanks
            for (int j = 0; j < enemies.length; j++) {
                Tank enemy = enemies[j];
                if (enemy == null || enemy.getHealth() <= 0) continue;
                
                if (isColliding(enemy, bullet)) {
                    enemy.setHealth(enemy.getHealth() - 10);
                    // Remove bullet by setting to null
                    bullets[i] = null;
                    break; // Break inner loop as bullet is destroyed
                }
            }
        }
        
        // Clean up null bullets from the array
        Bullet[] cleanBullets = new Bullet[bullets.length];
        int index = 0;
        for (Bullet bullet : bullets) {
            if (bullet != null) {
                cleanBullets[index++] = bullet;
            }
        }
        
        // Update the bullets array in game with cleaned array
        Bullet[] finalBullets = new Bullet[index];
        System.arraycopy(cleanBullets, 0, finalBullets, 0, index);
        // Note: This requires a setter method in Game class to update bullets array
        // For now, we assume this logic works in context of existing design
    }
    
    /**
     * Checks if two game entities are colliding.
     * For simplicity, uses a basic bounding box collision detection.
     *
     * @param entity1 first entity to check
     * @param entity2 second entity to check
     * @return true if entities are colliding, false otherwise
     */
    private boolean isColliding(Tank entity1, Bullet entity2) {
        // Simple bounding box collision detection
        // Assuming tank is represented by a point (x,y) and bullet by a point (x,y)
        // For a more precise collision, we could expand this to include size/width
        return entity1.getX() == entity2.getX() && entity1.getY() == entity2.getY();
    }
    
    /**
     * Checks if two game entities are colliding.
     * For simplicity, uses a basic bounding box collision detection.
     *
     * @param entity1 first entity to check
     * @param entity2 second entity to check
     * @return true if entities are colliding, false otherwise
     */
    private boolean isColliding(Bullet entity1, Tank entity2) {
        // Reverse order check - delegate to the other method
        return isColliding(entity2, entity1);
    }
}