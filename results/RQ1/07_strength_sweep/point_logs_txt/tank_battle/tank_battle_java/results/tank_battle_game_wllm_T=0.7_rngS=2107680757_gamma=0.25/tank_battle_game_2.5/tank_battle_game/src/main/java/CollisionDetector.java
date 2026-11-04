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
                if (isColliding(bullet, player)) {
                    // Reduce player health when hit
                    player.setHealth(player.getHealth() - 10);
                    
                    // Remove the bullet that hit the player
                    removeBullet(game, bullet);
                }
            }
        }
        
        // Check collisions between bullets and enemy tanks
        for (Bullet bullet : bullets) {
            if (bullet != null) {
                for (Tank enemy : enemies) {
                    if (enemy != null && isColliding(bullet, enemy)) {
                        // Reduce enemy health when hit
                        enemy.setHealth(enemy.getHealth() - 10);
                        
                        // Remove the bullet that hit the enemy
                        removeBullet(game, bullet);
                        
                        // Break inner loop since bullet is removed
                        break;
                    }
                }
            }
        }
        
        // Check collisions between player tank and enemy tanks
        for (Tank enemy : enemies) {
            if (player != null && enemy != null) {
                if (isColliding(player, enemy)) {
                    // Reduce both tanks' health when they collide
                    player.setHealth(player.getHealth() - 5);
                    enemy.setHealth(enemy.getHealth() - 5);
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
        // Simple bounding box collision detection
        return entity1.getX() < entity2.getX() + 30 &&
               entity1.getX() + 30 > entity2.getX() &&
               entity1.getY() < entity2.getY() + 30 &&
               entity1.getY() + 30 > entity2.getY();
    }
    
    /**
     * Removes a bullet from the game.
     * This method removes the specified bullet from the game's bullet array.
     * 
     * @param game The game instance
     * @param bulletToRemove The bullet to remove
     */
    private void removeBullet(Game game, Bullet bulletToRemove) {
        // Get current bullets
        Bullet[] bullets = game.getBullets();
        
        // Create a new array without the removed bullet
        Bullet[] newBullets = new Bullet[bullets.length - 1];
        int newIndex = 0;
        
        // Copy all bullets except the one to remove
        for (Bullet bullet : bullets) {
            if (bullet != bulletToRemove) {
                newBullets[newIndex++] = bullet;
            }
        }
        
        // Update the game's bullet array
        game.setBullets(newBullets);
    }
}