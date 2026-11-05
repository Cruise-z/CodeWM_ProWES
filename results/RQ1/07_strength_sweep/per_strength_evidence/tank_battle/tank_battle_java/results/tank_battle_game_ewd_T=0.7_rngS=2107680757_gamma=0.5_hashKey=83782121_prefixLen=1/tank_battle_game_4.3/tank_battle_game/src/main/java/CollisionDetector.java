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
     * Collision is determined by checking if the bullet's position is within
     * the bounds of the tank's rectangular area.
     *
     * @param bullet The bullet entity to check collision with
     * @param tank The tank entity to check collision with
     * @return true if the bullet and tank are colliding, false otherwise
     */
    private boolean isColliding(Bullet bullet, Tank tank) {
        // Define a simple collision box around the tank (assuming 20x20 pixels)
        int tankWidth = 20;
        int tankHeight = 20;
        
        // Calculate tank's bounding box
        int tankLeft = tank.getX() - tankWidth / 2;
        int tankRight = tank.getX() + tankWidth / 2;
        int tankTop = tank.getY() - tankHeight / 2;
        int tankBottom = tank.getY() + tankHeight / 2;
        
        // Calculate bullet's position
        int bulletX = bullet.getX();
        int bulletY = bullet.getY();
        
        // Check if bullet is within tank's bounding box
        return (bulletX >= tankLeft && bulletX <= tankRight &&
                bulletY >= tankTop && bulletY <= tankBottom);
    }
}