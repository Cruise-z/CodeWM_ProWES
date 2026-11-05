/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the pure rule logic for detecting collisions.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between game entities.
     * This method checks for collisions between bullets and tanks,
     * and updates the game state accordingly.
     *
     * @param game the game instance containing all entities
     */
    public void detectCollisions(Game game) {
        // Get game entities
        Tank player = game.getPlayer();
        Tank[] enemies = game.getEnemies();
        Bullet[] bullets = game.getBullets();
        
        // Check collisions between bullets and player tank
        if (player != null) {
            for (int i = 0; i < bullets.length; i++) {
                Bullet bullet = bullets[i];
                if (bullet != null && isColliding(player, bullet)) {
                    // Handle player hit by bullet
                    player.setHealth(player.getHealth() - 10);
                    
                    // Remove the bullet that caused the collision
                    bullets[i] = null;
                }
            }
        }
        
        // Check collisions between bullets and enemy tanks
        for (int i = 0; i < enemies.length; i++) {
            Tank enemy = enemies[i];
            if (enemy != null) {
                for (int j = 0; j < bullets.length; j++) {
                    Bullet bullet = bullets[j];
                    if (bullet != null && isColliding(enemy, bullet)) {
                        // Handle enemy hit by bullet
                        enemy.setHealth(enemy.getHealth() - 10);
                        
                        // Remove the bullet that caused the collision
                        bullets[j] = null;
                    }
                }
            }
        }
        
        // Update the bullets array in the game
        game.setBullets(removeNullBullets(bullets));
    }
    
    /**
     * Checks if two game entities are colliding.
     * This is a simple bounding box collision detection.
     *
     * @param entity1 the first game entity
     * @param entity2 the second game entity
     * @return true if the entities are colliding, false otherwise
     */
    private boolean isColliding(Tank entity1, Bullet entity2) {
        // Simple bounding box collision detection
        // Assuming tank size is 30x30 and bullet size is 5x5
        int tankSize = 30;
        int bulletSize = 5;
        
        return (entity1.getX() < entity2.getX() + bulletSize &&
                entity1.getX() + tankSize > entity2.getX() &&
                entity1.getY() < entity2.getY() + bulletSize &&
                entity1.getY() + tankSize > entity2.getY());
    }
    
    /**
     * Removes null elements from the bullet array.
     * This helper method cleans up the bullet array after collisions.
     *
     * @param bullets the original bullet array which may contain nulls
     * @return a new array with null elements removed
     */
    private Bullet[] removeNullBullets(Bullet[] bullets) {
        // Count non-null bullets
        int count = 0;
        for (Bullet bullet : bullets) {
            if (bullet != null) {
                count++;
            }
        }
        
        // Create new array with only non-null bullets
        Bullet[] newBullets = new Bullet[count];
        int index = 0;
        for (Bullet bullet : bullets) {
            if (bullet != null) {
                newBullets[index++] = bullet;
            }
        }
        
        return newBullets;
    }
}