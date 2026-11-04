/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the pure rule logic for detecting collisions.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between bullets and tanks.
     * 
     * @param bullets Array of bullets to check for collisions
     * @param enemies Array of enemy tanks to check for collisions
     * @param player The player tank to check for collisions
     * @param scoreBoard The scoreboard to update when collisions occur
     */
    public void detectCollisions(Bullet[] bullets, Tank[] enemies, Tank player, ScoreBoard scoreBoard) {
        // Check collisions between bullets and enemy tanks
        for (Bullet bullet : bullets) {
            if (bullet == null) {
                continue;
            }
            
            // Check collision with player tank
            if (checkCollision(bullet, player)) {
                // Handle player hit
                player.takeDamage(10);
                scoreBoard.updateScore(10); // Award points for hitting player
                // Remove bullet
                // Note: Actual removal logic would need to modify the bullets array
                // This is a simplified implementation for demonstration purposes
            }
            
            // Check collision with enemy tanks
            for (Tank enemy : enemies) {
                if (enemy == null) {
                    continue;
                }
                
                if (checkCollision(bullet, enemy)) {
                    // Handle enemy hit
                    enemy.takeDamage(20);
                    scoreBoard.updateScore(50); // Award points for hitting enemy
                    // Remove bullet
                    // Note: Actual removal logic would need to modify the bullets array
                    // This is a simplified implementation for demonstration purposes
                }
            }
        }
    }
    
    /**
     * Checks if two game entities collide.
     * 
     * @param entity1 First game entity
     * @param entity2 Second game entity
     * @return true if entities collide, false otherwise
     */
    private boolean checkCollision(GameEntity entity1, GameEntity entity2) {
        if (entity1 == null || entity2 == null) {
            return false;
        }
        
        // Simple rectangle-based collision detection
        return entity1.getX() < entity2.getX() + entity2.getWidth() &&
               entity1.getX() + entity1.getWidth() > entity2.getX() &&
               entity1.getY() < entity2.getY() + entity2.getHeight() &&
               entity1.getY() + entity1.getHeight() > entity2.getY();
    }
}