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
                    // Reduce player health when hit
                    player.setHealth(player.getHealth() - 10);
                    
                    // Remove the bullet that caused the collision
                    // Create a new array without the collided bullet
                    Bullet[] newBullets = new Bullet[bullets.length - 1];
                    int newIndex = 0;
                    for (int j = 0; j < bullets.length; j++) {
                        if (j != i) {
                            newBullets[newIndex++] = bullets[j];
                        }
                    }
                    game.setBullets(newBullets);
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
                        // Reduce enemy health when hit
                        enemy.setHealth(enemy.getHealth() - 10);
                        
                        // Remove the bullet that caused the collision
                        Bullet[] newBullets = new Bullet[bullets.length - 1];
                        int newIndex = 0;
                        for (int k = 0; k < bullets.length; k++) {
                            if (k != j) {
                                newBullets[newIndex++] = bullets[k];
                            }
                        }
                        game.setBullets(newBullets);
                        
                        // If enemy is destroyed, remove it from the array
                        if (enemy.getHealth() <= 0) {
                            enemies[i] = null;
                        }
                        break; // Break inner loop since enemy is already destroyed
                    }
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
        // Simple collision detection based on position
        return entity1.getX() == entity2.getX() && entity1.getY() == entity2.getY();
    }
}