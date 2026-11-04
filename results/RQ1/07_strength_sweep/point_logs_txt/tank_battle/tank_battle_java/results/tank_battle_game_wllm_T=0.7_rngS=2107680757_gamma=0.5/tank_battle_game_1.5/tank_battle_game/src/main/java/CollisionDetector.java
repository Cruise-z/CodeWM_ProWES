/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the core collision rules for the tank game.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between game entities.
     * This method checks for collisions between bullets and tanks,
     * and updates the game state accordingly.
     * 
     * @param game The game instance containing all entities
     */
    public void detectCollisions(Game game) {
        // Get game entities
        Tank player = game.getPlayer();
        Tank[] enemies = game.getEnemies();
        Bullet[] bullets = game.getBullets();
        
        // Check collisions between bullets and player tank
        for (Bullet bullet : bullets) {
            if (bullet != null && player != null) {
                // Simple distance-based collision detection
                int dx = bullet.getX() - player.getX();
                int dy = bullet.getY() - player.getY();
                int distanceSquared = dx * dx + dy * dy;
                
                // Assume tank has a radius of 20 for collision detection
                if (distanceSquared < 400) { // 20^2
                    // Player hit by bullet
                    player.setHealth(player.getHealth() - 10);
                    
                    // Remove the bullet
                    removeBullet(game, bullet);
                    
                    // Check if player is destroyed
                    if (player.getHealth() <= 0) {
                        game.setRunning(false);
                    }
                    break; // Only one collision per bullet
                }
            }
        }
        
        // Check collisions between bullets and enemy tanks
        for (Bullet bullet : bullets) {
            if (bullet == null) continue;
            
            for (Tank enemy : enemies) {
                if (enemy == null) continue;
                
                // Simple distance-based collision detection
                int dx = bullet.getX() - enemy.getX();
                int dy = bullet.getY() - enemy.getY();
                int distanceSquared = dx * dx + dy * dy;
                
                // Assume tank has a radius of 20 for collision detection
                if (distanceSquared < 400) { // 20^2
                    // Enemy hit by bullet
                    enemy.setHealth(enemy.getHealth() - 10);
                    
                    // Remove the bullet
                    removeBullet(game, bullet);
                    
                    // Check if enemy is destroyed
                    if (enemy.getHealth() <= 0) {
                        // Enemy destroyed - remove from enemies array
                        // For simplicity, we'll mark it as null
                        for (int i = 0; i < enemies.length; i++) {
                            if (enemies[i] == enemy) {
                                enemies[i] = null;
                                break;
                            }
                        }
                    }
                    break; // Only one collision per bullet
                }
            }
        }
    }
    
    /**
     * Removes a bullet from the game.
     * 
     * @param game The game instance
     * @param bullet The bullet to remove
     */
    private void removeBullet(Game game, Bullet bullet) {
        Bullet[] bullets = game.getBullets();
        Bullet[] newBullets = new Bullet[bullets.length - 1];
        int newIndex = 0;
        
        for (Bullet b : bullets) {
            if (b != bullet) {
                newBullets[newIndex++] = b;
            }
        }
        
        game.setBullets(newBullets);
    }
}