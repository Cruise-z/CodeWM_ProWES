/**
 * CollisionDetector class is responsible for detecting collisions between game entities.
 * It implements the core collision detection logic for the tank game.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between bullets and tanks, as well as bullets and map boundaries.
     * This method updates the game state by removing collided entities and updating health/scores.
     *
     * @param game The current game instance containing all game entities
     */
    public void detectCollisions(Game game) {
        // Get references to game entities
        Tank player = game.getPlayer();
        Tank[] enemies = game.getEnemies();
        Bullet[] bullets = game.getBullets();
        Map map = game.getMap();
        ScoreBoard scoreBoard = game.getScoreBoard();
        
        // Get map boundaries
        Rectangle mapBoundaries = map.getBoundaries();
        
        // Check collisions between bullets and tanks/enemies
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            
            // Skip null bullets
            if (bullet == null) {
                continue;
            }
            
            // Check collision with player tank
            if (player != null && isColliding(bullet, player)) {
                // Reduce player health
                player.setHealth(player.getHealth() - 10);
                
                // Remove bullet
                bullets[i] = null;
                
                // Update score
                scoreBoard.updateScore(10); // Award points for hitting player
                continue;
            }
            
            // Check collision with enemy tanks
            for (int j = 0; j < enemies.length; j++) {
                Tank enemy = enemies[j];
                
                // Skip null enemies
                if (enemy == null) {
                    continue;
                }
                
                // Check if bullet hits this enemy
                if (isColliding(bullet, enemy)) {
                    // Reduce enemy health
                    enemy.setHealth(enemy.getHealth() - 10);
                    
                    // Remove bullet
                    bullets[i] = null;
                    
                    // Update score
                    scoreBoard.updateScore(50); // Award points for hitting enemy
                    
                    // If enemy is destroyed, remove it
                    if (enemy.getHealth() <= 0) {
                        enemies[j] = null;
                    }
                    
                    // Break inner loop since bullet is now gone
                    break;
                }
            }
            
            // Check if bullet has hit map boundary (remove if so)
            if (bullet != null && !mapBoundaries.contains(bullet.getX(), bullet.getY())) {
                // Remove bullet
                bullets[i] = null;
            }
        }
    }
    
    /**
     * Checks if two game entities (bullet and tank) are colliding.
     * This simple implementation uses bounding box collision detection.
     *
     * @param bullet The bullet entity
     * @param tank The tank entity
     * @return true if the entities are colliding, false otherwise
     */
    private boolean isColliding(Bullet bullet, Tank tank) {
        // Simple bounding box collision detection
        // Assuming tank size is 20x20 pixels and bullet size is 5x5 pixels
        int tankLeft = tank.getX() - 10;
        int tankRight = tank.getX() + 10;
        int tankTop = tank.getY() - 10;
        int tankBottom = tank.getY() + 10;
        
        int bulletLeft = bullet.getX() - 2;
        int bulletRight = bullet.getX() + 2;
        int bulletTop = bullet.getY() - 2;
        int bulletBottom = bullet.getY() + 2;
        
        return !(tankLeft > bulletRight || 
                 tankRight < bulletLeft || 
                 tankTop > bulletBottom || 
                 tankBottom < bulletTop);
    }
}