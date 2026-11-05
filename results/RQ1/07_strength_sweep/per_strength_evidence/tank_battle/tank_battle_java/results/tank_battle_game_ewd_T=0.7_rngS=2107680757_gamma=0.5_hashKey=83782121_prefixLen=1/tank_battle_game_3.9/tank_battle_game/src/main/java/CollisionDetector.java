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
                
                // Check if bullet hits enemy
                if (isColliding(bullet, enemy)) {
                    // Reduce enemy health
                    enemy.setHealth(enemy.getHealth() - 10);
                    
                    // Remove bullet
                    bullets[i] = null;
                    
                    // Update score
                    scoreBoard.updateScore(50); // Award points for hitting enemy
                    
                    // If enemy health is depleted, remove enemy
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
     * Checks if two game entities are colliding.
     * This simple implementation uses bounding box collision detection.
     *
     * @param entity1 First game entity (bullet or tank)
     * @param entity2 Second game entity (bullet or tank)
     * @return true if entities are colliding, false otherwise
     */
    private boolean isColliding(GameEntity entity1, GameEntity entity2) {
        // For simplicity, assume both entities are squares with width and height of 20 pixels
        int entity1X = entity1.getX();
        int entity1Y = entity1.getY();
        int entity2X = entity2.getX();
        int entity2Y = entity2.getY();
        
        // Simple axis-aligned bounding box collision
        return (entity1X < entity2X + 20 && 
                entity1X + 20 > entity2X && 
                entity1Y < entity2Y + 20 && 
                entity1Y + 20 > entity2Y);
    }
}