/**
 * CollisionDetector class handles collision detection between game entities.
 * It implements the core rules for determining when collisions occur.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between game entities and updates the game state accordingly.
     * This method checks for collisions between bullets and tanks, and updates scores
     * and health values as needed.
     *
     * @param game the game instance containing all entities to check for collisions
     */
    public void detectCollisions(Game game) {
        // Get game entities
        Tank player = game.getPlayer();
        Tank[] enemies = game.getEnemies();
        Bullet[] bullets = game.getBullets();
        Map map = game.getMap();
        ScoreBoard scoreBoard = game.getScoreBoard();
        
        // Check collisions between bullets and tanks
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            if (bullet == null) {
                continue;
            }
            
            // Check collision with player tank
            if (isColliding(player, bullet)) {
                player.setHealth(player.getHealth() - 10);
                bullets[i] = null; // Remove bullet
                scoreBoard.updateScore(); // Update score for hit
                continue;
            }
            
            // Check collision with enemy tanks
            for (int j = 0; j < enemies.length; j++) {
                Tank enemy = enemies[j];
                if (enemy == null) {
                    continue;
                }
                
                if (isColliding(enemy, bullet)) {
                    enemy.setHealth(enemy.getHealth() - 10);
                    bullets[i] = null; // Remove bullet
                    scoreBoard.updateScore(); // Update score for hit
                    break; // Break inner loop as bullet is destroyed
                }
            }
        }
        
        // Check if any enemies are destroyed (health <= 0)
        for (int i = 0; i < enemies.length; i++) {
            if (enemies[i] != null && enemies[i].getHealth() <= 0) {
                enemies[i] = null; // Remove destroyed enemy
                scoreBoard.updateScore(); // Update score for destruction
            }
        }
        
        // Check if player is destroyed
        if (player.getHealth() <= 0) {
            // Game over logic would go here
            // For now, just set player health to 0
            player.setHealth(0);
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
        // Assuming tank is represented by a 20x20 rectangle
        // Assuming bullet is represented by a 5x5 rectangle
        int tankX = entity1.getX();
        int tankY = entity1.getY();
        int bulletX = entity2.getX();
        int bulletY = entity2.getY();
        
        // Check if bullet is within tank bounds
        return bulletX >= tankX && bulletX <= tankX + 20 &&
               bulletY >= tankY && bulletY <= tankY + 20;
    }
    
    /**
     * Overloaded method to check collision between two tanks.
     * This is a simple bounding box collision detection.
     *
     * @param tank1 the first tank
     * @param tank2 the second tank
     * @return true if the tanks are colliding, false otherwise
     */
    private boolean isColliding(Tank tank1, Tank tank2) {
        // Simple bounding box collision detection
        // Assuming tank is represented by a 20x20 rectangle
        int x1 = tank1.getX();
        int y1 = tank1.getY();
        int x2 = tank2.getX();
        int y2 = tank2.getY();
        
        // Check if tanks overlap
        return x1 < x2 + 20 && x1 + 20 > x2 &&
               y1 < y2 + 20 && y1 + 20 > y2;
    }
}