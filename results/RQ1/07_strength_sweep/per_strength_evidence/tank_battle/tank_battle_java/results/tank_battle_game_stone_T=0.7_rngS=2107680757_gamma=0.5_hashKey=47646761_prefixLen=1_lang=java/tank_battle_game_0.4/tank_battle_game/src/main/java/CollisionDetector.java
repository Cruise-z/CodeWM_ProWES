/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the core collision rules for the tank game.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between game entities and handles appropriate responses.
     * This method checks for collisions between bullets and tanks, and updates
     * the game state accordingly.
     *
     * @param game the game instance containing all entities to check for collisions
     */
    public void detectCollisions(Game game) {
        // Get game entities
        Tank player = game.getPlayer();
        Tank[] enemies = game.getEnemies();
        Bullet[] bullets = game.getBullets();
        Map map = game.getMap();
        
        // Check collisions between bullets and tanks
        for (Bullet bullet : bullets) {
            if (bullet == null) {
                continue;
            }
            
            // Check collision with player tank
            if (player != null && player.isAlive()) {
                if (isColliding(bullet, player)) {
                    player.takeDamage(25); // Apply damage to player
                    // In a real implementation, we might mark bullet as inactive here
                }
            }
            
            // Check collision with enemy tanks
            for (Tank enemy : enemies) {
                if (enemy != null && enemy.isAlive()) {
                    if (isColliding(bullet, enemy)) {
                        enemy.takeDamage(25); // Apply damage to enemy
                        // In a real implementation, we might mark bullet as inactive here
                    }
                }
            }
        }
        
        // Check if bullets are out of bounds and remove them
        // This is a simplified implementation - in a real game you'd have more sophisticated
        // bullet management with lifecycle tracking
        for (int i = 0; i < bullets.length; i++) {
            if (bullets[i] != null && !bullets[i].isWithinBounds(map)) {
                // Remove bullet from array (this is a simplified approach)
                // In a real implementation, you'd want to properly manage the bullet array
            }
        }
    }
    
    /**
     * Checks if two game entities are colliding.
     * This method implements basic rectangle-based collision detection.
     *
     * @param entity1 first entity to check
     * @param entity2 second entity to check
     * @return true if entities are colliding, false otherwise
     */
    private boolean isColliding(Bullet entity1, Tank entity2) {
        // Get bullet properties
        int bulletX = entity1.getX();
        int bulletY = entity1.getY();
        int bulletWidth = entity1.getWidth();
        int bulletHeight = entity1.getHeight();
        
        // Get tank properties
        int tankX = entity2.getX();
        int tankY = entity2.getY();
        int tankWidth = 30; // Assuming standard tank width
        int tankHeight = 30; // Assuming standard tank height
        
        // Simple rectangle collision detection
        return bulletX < tankX + tankWidth &&
               bulletX + bulletWidth > tankX &&
               bulletY < tankY + tankHeight &&
               bulletY + bulletHeight > tankY;
    }
    
    /**
     * Overloaded method to check collision between two tanks.
     * This method can be extended for more complex collision handling.
     *
     * @param tank1 first tank to check
     * @param tank2 second tank to check
     * @return true if tanks are colliding, false otherwise
     */
    private boolean isColliding(Tank tank1, Tank tank2) {
        // Get tank properties
        int tank1X = tank1.getX();
        int tank1Y = tank1.getY();
        int tank1Width = 30; // Assuming standard tank width
        int tank1Height = 30; // Assuming standard tank height
        
        int tank2X = tank2.getX();
        int tank2Y = tank2.getY();
        int tank2Width = 30; // Assuming standard tank width
        int tank2Height = 30; // Assuming standard tank height
        
        // Simple rectangle collision detection
        return tank1X < tank2X + tank2Width &&
               tank1X + tank1Width > tank2X &&
               tank1Y < tank2Y + tank2Height &&
               tank1Y + tank1Height > tank2Y;
    }
}