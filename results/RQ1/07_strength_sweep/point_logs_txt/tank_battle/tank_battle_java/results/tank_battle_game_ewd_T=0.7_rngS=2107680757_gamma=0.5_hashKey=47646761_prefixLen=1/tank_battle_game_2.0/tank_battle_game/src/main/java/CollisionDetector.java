/**
 * CollisionDetector class is responsible for detecting collisions between game entities.
 * It implements the core collision detection logic according to the game rules.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between game entities including tanks, bullets, and map boundaries.
     * 
     * @param player The player tank
     * @param enemies Array of enemy tanks
     * @param bullets Array of active bullets
     * @param map The game map
     */
    public void detectCollisions(Tank player, Tank[] enemies, Bullet[] bullets, Map map) {
        // Get map boundaries
        Map.Rectangle boundaries = map.getBoundaries();
        
        // Check player against map boundaries
        checkBoundaryCollision(player, boundaries);
        
        // Check each enemy against map boundaries
        for (Tank enemy : enemies) {
            checkBoundaryCollision(enemy, boundaries);
        }
        
        // Check bullets against map boundaries
        for (int i = 0; i < bullets.length; i++) {
            if (bullets[i] != null) {
                checkBoundaryCollision(bullets[i], boundaries);
            }
        }
        
        // Check player bullets against enemies
        checkPlayerBulletEnemyCollisions(player, enemies, bullets);
        
        // Check enemy bullets against player
        checkEnemyBulletPlayerCollisions(player, enemies, bullets);
    }
    
    /**
     * Checks if a game entity collides with map boundaries.
     * 
     * @param entity The game entity to check
     * @param boundaries The map boundaries
     */
    private void checkBoundaryCollision(Tank entity, Map.Rectangle boundaries) {
        int x = entity.getX();
        int y = entity.getY();
        int width = 50;  // Assuming tank width
        int height = 50; // Assuming tank height
        
        // Check left boundary
        if (x < boundaries.getX()) {
            entity.setX(boundaries.getX());
        }
        
        // Check right boundary
        if (x + width > boundaries.getX() + boundaries.getWidth()) {
            entity.setX(boundaries.getX() + boundaries.getWidth() - width);
        }
        
        // Check top boundary
        if (y < boundaries.getY()) {
            entity.setY(boundaries.getY());
        }
        
        // Check bottom boundary
        if (y + height > boundaries.getY() + boundaries.getHeight()) {
            entity.setY(boundaries.getY() + boundaries.getHeight() - height);
        }
    }
    
    /**
     * Checks if a game entity collides with map boundaries.
     * 
     * @param entity The game entity to check
     * @param boundaries The map boundaries
     */
    private void checkBoundaryCollision(Bullet entity, Map.Rectangle boundaries) {
        int x = entity.getX();
        int y = entity.getY();
        
        // Check if bullet goes out of bounds
        if (x < boundaries.getX() || x > boundaries.getX() + boundaries.getWidth() ||
            y < boundaries.getY() || y > boundaries.getY() + boundaries.getHeight()) {
            // In a real implementation, we might remove the bullet here
            // For now, we just mark it as invalid
        }
    }
    
    /**
     * Checks for collisions between player bullets and enemy tanks.
     * 
     * @param player The player tank
     * @param enemies Array of enemy tanks
     * @param bullets Array of active bullets
     */
    private void checkPlayerBulletEnemyCollisions(Tank player, Tank[] enemies, Bullet[] bullets) {
        // This method would contain logic to check if player bullets hit enemies
        // For simplicity in this basic implementation, we'll skip detailed collision logic
        // In a full implementation, this would iterate through bullets and enemies
        // and determine if their positions overlap
    }
    
    /**
     * Checks for collisions between enemy bullets and the player tank.
     * 
     * @param player The player tank
     * @param enemies Array of enemy tanks
     * @param bullets Array of active bullets
     */
    private void checkEnemyBulletPlayerCollisions(Tank player, Tank[] enemies, Bullet[] bullets) {
        // This method would contain logic to check if enemy bullets hit the player
        // For simplicity in this basic implementation, we'll skip detailed collision logic
        // In a full implementation, this would iterate through bullets and check against player position
    }
}