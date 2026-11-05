/**
 * CollisionDetector class is responsible for detecting collisions between game entities.
 * This class implements the core collision detection logic for the tank game.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between game entities.
     * This method checks for collisions between bullets and tanks,
     * and updates the game state accordingly.
     * 
     * @param game The game instance containing all game entities
     */
    public void detectCollisions(Game game) {
        // Get game entities
        Tank player = game.getPlayer();
        Tank[] enemies = game.getEnemies();
        Bullet[] bullets = game.getBullets();
        
        // Check collisions between bullets and player tank
        for (Bullet bullet : bullets) {
            if (bullet != null && player != null) {
                // Simple collision detection (bounding box check)
                if (isColliding(bullet, player)) {
                    // Reduce player health
                    player.setHealth(player.getHealth() - 10);
                    
                    // Remove the bullet
                    removeBullet(game, bullet);
                }
            }
        }
        
        // Check collisions between bullets and enemy tanks
        for (Bullet bullet : bullets) {
            if (bullet != null) {
                for (Tank enemy : enemies) {
                    if (enemy != null) {
                        // Simple collision detection (bounding box check)
                        if (isColliding(bullet, enemy)) {
                            // Reduce enemy health
                            enemy.setHealth(enemy.getHealth() - 10);
                            
                            // Remove the bullet
                            removeBullet(game, bullet);
                            
                            // Optional: Remove destroyed enemy
                            if (enemy.getHealth() <= 0) {
                                // In a real game, we might want to remove the enemy
                                // For now, we just mark it as destroyed
                                enemy.setHealth(0);
                            }
                            break; // Break inner loop since bullet is removed
                        }
                    }
                }
            }
        }
    }
    
    /**
     * Checks if two game entities are colliding.
     * This is a simple bounding box collision detection.
     * 
     * @param entity1 First game entity
     * @param entity2 Second game entity
     * @return true if entities are colliding, false otherwise
     */
    private boolean isColliding(GameEntity entity1, GameEntity entity2) {
        // Simple rectangular collision detection
        // Assuming both entities have getX(), getY(), and dimensions
        int x1 = entity1.getX();
        int y1 = entity1.getY();
        int width1 = entity1.getWidth();
        int height1 = entity1.getHeight();
        
        int x2 = entity2.getX();
        int y2 = entity2.getY();
        int width2 = entity2.getWidth();
        int height2 = entity2.getHeight();
        
        return x1 < x2 + width2 &&
               x1 + width1 > x2 &&
               y1 < y2 + height2 &&
               y1 + height1 > y2;
    }
    
    /**
     * Removes a bullet from the game.
     * This method removes the specified bullet from the game's bullet array.
     * 
     * @param game The game instance
     * @param bullet The bullet to remove
     */
    private void removeBullet(Game game, Bullet bullet) {
        // Get current bullets
        Bullet[] currentBullets = game.getBullets();
        
        // Create new array without the specified bullet
        Bullet[] newBullets = new Bullet[currentBullets.length - 1];
        int newIndex = 0;
        
        for (Bullet b : currentBullets) {
            if (b != bullet) {
                newBullets[newIndex++] = b;
            }
        }
        
        // Update game's bullet array
        game.setBullets(newBullets);
    }
}