/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the pure rule logic for detecting collisions between
 * tanks, bullets, and map boundaries.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between game entities and handles the appropriate responses.
     * 
     * @param game The game instance containing all entities to check for collisions
     */
    public void detectCollisions(Game game) {
        // Get game entities
        Tank player = game.getPlayer();
        Tank[] enemies = game.getEnemies();
        Bullet[] bullets = game.getBullets();
        Map map = game.getMap();
        
        // Get map boundaries
        java.awt.Rectangle boundaries = map.getBoundaries();
        
        // Check collisions between bullets and map boundaries
        for (int i = 0; i < bullets.length; i++) {
            if (bullets[i] != null) {
                // Check if bullet hits map boundary
                if (bullets[i].getX() < 0 || 
                    bullets[i].getY() < 0 || 
                    bullets[i].getX() > boundaries.width || 
                    bullets[i].getY() > boundaries.height) {
                    // Remove bullet if it goes out of bounds
                    bullets[i] = null;
                }
            }
        }
        
        // Check collisions between player tank and enemies
        for (Tank enemy : enemies) {
            if (enemy != null && player != null) {
                // Simple distance-based collision detection
                int dx = player.getX() - enemy.getX();
                int dy = player.getY() - enemy.getY();
                int distanceSquared = dx * dx + dy * dy;
                
                // If tanks are close enough, consider them colliding
                if (distanceSquared < 100) { // Adjust threshold as needed
                    // Reduce health for both tanks
                    player.setHealth(player.getHealth() - 10);
                    enemy.setHealth(enemy.getHealth() - 10);
                    
                    // Remove enemy if health depleted
                    if (enemy.getHealth() <= 0) {
                        // Find and remove enemy from array
                        for (int j = 0; j < enemies.length; j++) {
                            if (enemies[j] == enemy) {
                                enemies[j] = null;
                                break;
                            }
                        }
                    }
                }
            }
        }
        
        // Check collisions between bullets and tanks
        for (int i = 0; i < bullets.length; i++) {
            if (bullets[i] != null) {
                // Check collision with player tank
                if (player != null) {
                    int dx = player.getX() - bullets[i].getX();
                    int dy = player.getY() - bullets[i].getY();
                    int distanceSquared = dx * dx + dy * dy;
                    
                    if (distanceSquared < 50) { // Adjust threshold as needed
                        player.setHealth(player.getHealth() - 10);
                        bullets[i] = null; // Remove bullet
                    }
                }
                
                // Check collision with enemy tanks
                for (Tank enemy : enemies) {
                    if (enemy != null) {
                        int dx = enemy.getX() - bullets[i].getX();
                        int dy = enemy.getY() - bullets[i].getY();
                        int distanceSquared = dx * dx + dy * dy;
                        
                        if (distanceSquared < 50) { // Adjust threshold as needed
                            enemy.setHealth(enemy.getHealth() - 10);
                            bullets[i] = null; // Remove bullet
                            
                            // Remove enemy if health depleted
                            if (enemy.getHealth() <= 0) {
                                // Find and remove enemy from array
                                for (int j = 0; j < enemies.length; j++) {
                                    if (enemies[j] == enemy) {
                                        enemies[j] = null;
                                        break;
                                    }
                                }
                            }
                            break; // No need to check remaining enemies for this bullet
                        }
                    }
                }
            }
        }
    }
}