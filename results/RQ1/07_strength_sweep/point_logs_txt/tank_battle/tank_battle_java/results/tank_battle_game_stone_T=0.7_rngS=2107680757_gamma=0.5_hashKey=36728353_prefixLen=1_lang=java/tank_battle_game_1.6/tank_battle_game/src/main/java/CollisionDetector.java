/**
 * CollisionDetector class is responsible for detecting collisions between game entities.
 * It implements the core collision detection logic for the tank game.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between game entities and handles the appropriate responses.
     * This method checks for collisions between bullets and tanks, and updates the game state accordingly.
     * 
     * @param game the Game instance containing all game entities
     */
    public void detectCollisions(Game game) {
        // Get references to game entities
        Tank player = game.getPlayer();
        Tank[] enemies = game.getEnemies();
        Bullet[] bullets = game.getBullets();
        Map map = game.getMap();
        
        // Check collisions between bullets and tanks
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            
            // Skip null bullets
            if (bullet == null) {
                continue;
            }
            
            // Check collision with player tank
            if (isColliding(player, bullet)) {
                player.takeDamage(10);
                // Remove the bullet after collision
                bullets[i] = null;
                continue;
            }
            
            // Check collision with enemy tanks
            for (int j = 0; j < enemies.length; j++) {
                Tank enemy = enemies[j];
                
                // Skip dead enemies
                if (enemy == null || !enemy.isAlive()) {
                    continue;
                }
                
                // Check if bullet collides with enemy
                if (isColliding(enemy, bullet)) {
                    enemy.takeDamage(20);
                    // Remove the bullet after collision
                    bullets[i] = null;
                    break; // Break out of enemy loop since bullet is destroyed
                }
            }
        }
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
        
        int tankX = entity1.getX();
        int tankY = entity1.getY();
        int bulletX = entity2.getX();
        int bulletY = entity2.getY();
        
        return (tankX < bulletX + bulletSize &&
                tankX + tankSize > bulletX &&
                tankY < bulletY + bulletSize &&
                tankY + tankSize > bulletY);
    }
    
    /**
     * Checks if two game entities are colliding.
     * This is a simple bounding box collision detection.
     * 
     * @param entity1 the first game entity
     * @param entity2 the second game entity
     * @return true if the entities are colliding, false otherwise
     */
    private boolean isColliding(Bullet entity1, Tank entity2) {
        // Reuse the existing collision detection method
        return isColliding(entity2, entity1);
    }
}