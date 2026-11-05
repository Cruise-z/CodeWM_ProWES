/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the core collision rules for the tank game.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between game entities and updates the game state accordingly.
     * 
     * @param game the current game instance containing all entities
     */
    public void detectCollisions(Game game) {
        // Get game entities
        Tank player = game.getPlayer();
        Tank[] enemies = game.getEnemies();
        Bullet[] bullets = game.getBullets();
        Map map = game.getMap();
        
        // Check collisions between player bullets and enemies
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            if (bullet == null) continue;
            
            // Check collision with each enemy
            for (int j = 0; j < enemies.length; j++) {
                Tank enemy = enemies[j];
                if (enemy == null || enemy.getHealth() <= 0) continue;
                
                // Simple distance-based collision detection
                int dx = bullet.getX() - enemy.getX();
                int dy = bullet.getY() - enemy.getY();
                double distance = Math.sqrt(dx * dx + dy * dy);
                
                // If collision detected
                if (distance < 20) { // Assuming 20 is the collision radius
                    // Reduce enemy health
                    enemy.setHealth(enemy.getHealth() - 25);
                    
                    // Remove the bullet
                    Bullet[] newBullets = new Bullet[bullets.length - 1];
                    System.arraycopy(bullets, 0, newBullets, 0, i);
                    System.arraycopy(bullets, i + 1, newBullets, i, bullets.length - i - 1);
                    game.getBullets()[i] = null; // Mark bullet as removed
                    
                    // Update score
                    game.getScoreBoard().updateScore(10);
                    break;
                }
            }
        }
        
        // Check collisions between enemy bullets and player
        // Note: This is a simplified version - in a full implementation,
        // we would need to track which bullets belong to which tank
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            if (bullet == null) continue;
            
            // Check if bullet belongs to an enemy (simple heuristic)
            // In a real game, we'd track bullet ownership
            if (bullet.getY() > player.getY()) {
                int dx = bullet.getX() - player.getX();
                int dy = bullet.getY() - player.getY();
                double distance = Math.sqrt(dx * dx + dy * dy);
                
                // If collision detected
                if (distance < 20) { // Assuming 20 is the collision radius
                    // Reduce player health
                    player.setHealth(player.getHealth() - 25);
                    
                    // Remove the bullet
                    Bullet[] newBullets = new Bullet[bullets.length - 1];
                    System.arraycopy(bullets, 0, newBullets, 0, i);
                    System.arraycopy(bullets, i + 1, newBullets, i, bullets.length - i - 1);
                    game.getBullets()[i] = null; // Mark bullet as removed
                    
                    break;
                }
            }
        }
        
        // Check if bullets go out of bounds
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            if (bullet == null) continue;
            
            // Check if bullet is out of bounds
            if (!map.isInBounds(bullet.getX(), bullet.getY())) {
                // Remove the bullet
                Bullet[] newBullets = new Bullet[bullets.length - 1];
                System.arraycopy(bullets, 0, newBullets, 0, i);
                System.arraycopy(bullets, i + 1, newBullets, i, bullets.length - i - 1);
                game.getBullets()[i] = null; // Mark bullet as removed
                break;
            }
        }
    }
}