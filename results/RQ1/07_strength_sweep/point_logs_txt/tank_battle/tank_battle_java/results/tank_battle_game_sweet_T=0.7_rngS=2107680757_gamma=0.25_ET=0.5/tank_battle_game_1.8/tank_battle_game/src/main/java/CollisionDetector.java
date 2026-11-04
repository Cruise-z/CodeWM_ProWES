/**
 * CollisionDetector class is responsible for detecting collisions between game entities.
 * It implements the core collision detection logic for the tank game.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between game entities.
     * This method checks for collisions between the player tank, enemy tanks,
     * bullets, and map boundaries.
     *
     * @param player the player tank
     * @param enemies array of enemy tanks
     * @param bullets array of bullets
     * @param map the game map
     */
    public void detectCollisions(Tank player, Tank[] enemies, Bullet[] bullets, Map map) {
        // Check player-tank collisions
        checkPlayerTankCollisions(player, enemies);
        
        // Check bullet-map collisions
        checkBulletMapCollisions(bullets, map);
        
        // Check bullet-tank collisions
        checkBulletTankCollisions(bullets, player, enemies);
    }
    
    /**
     * Checks for collisions between the player tank and enemy tanks.
     *
     * @param player the player tank
     * @param enemies array of enemy tanks
     */
    private void checkPlayerTankCollisions(Tank player, Tank[] enemies) {
        // Get player tank boundaries
        int playerX = player.getX();
        int playerY = player.getY();
        int playerWidth = player.getWidth();
        int playerHeight = player.getHeight();
        
        // Check collision with each enemy tank
        for (Tank enemy : enemies) {
            if (enemy == null) {
                continue;
            }
            
            int enemyX = enemy.getX();
            int enemyY = enemy.getY();
            int enemyWidth = enemy.getWidth();
            int enemyHeight = enemy.getHeight();
            
            // Simple rectangle collision detection
            if (playerX < enemyX + enemyWidth &&
                playerX + playerWidth > enemyX &&
                playerY < enemyY + enemyHeight &&
                playerY + playerHeight > enemyY) {
                
                // Collision detected - reduce health
                player.setHealth(player.getHealth() - 10);
                enemy.setHealth(enemy.getHealth() - 10);
            }
        }
    }
    
    /**
     * Checks for collisions between bullets and map boundaries.
     *
     * @param bullets array of bullets
     * @param map the game map
     */
    private void checkBulletMapCollisions(Bullet[] bullets, Map map) {
        // Get map boundaries
        Map.Rectangle mapBounds = map.getBoundaries();
        int mapWidth = mapBounds.getWidth();
        int mapHeight = mapBounds.getHeight();
        
        // Check each bullet
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            if (bullet == null) {
                continue;
            }
            
            int bulletX = bullet.getX();
            int bulletY = bullet.getY();
            
            // Check if bullet is outside map boundaries
            if (bulletX < 0 || bulletX > mapWidth || bulletY < 0 || bulletY > mapHeight) {
                // Remove bullet from array (mark as null)
                bullets[i] = null;
            }
        }
    }
    
    /**
     * Checks for collisions between bullets and tanks (both player and enemies).
     *
     * @param bullets array of bullets
     * @param player the player tank
     * @param enemies array of enemy tanks
     */
    private void checkBulletTankCollisions(Bullet[] bullets, Tank player, Tank[] enemies) {
        // Get player tank boundaries
        int playerX = player.getX();
        int playerY = player.getY();
        int playerWidth = player.getWidth();
        int playerHeight = player.getHeight();
        
        // Check each bullet against player and enemies
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            if (bullet == null) {
                continue;
            }
            
            int bulletX = bullet.getX();
            int bulletY = bullet.getY();
            int bulletRadius = bullet.getRadius();
            
            // Check collision with player tank
            if (isCircleRectangleCollision(bulletX, bulletY, bulletRadius, playerX, playerY, playerWidth, playerHeight)) {
                // Player hit - reduce health
                player.setHealth(player.getHealth() - 5);
                // Remove bullet
                bullets[i] = null;
                continue;
            }
            
            // Check collision with each enemy tank
            for (Tank enemy : enemies) {
                if (enemy == null) {
                    continue;
                }
                
                int enemyX = enemy.getX();
                int enemyY = enemy.getY();
                int enemyWidth = enemy.getWidth();
                int enemyHeight = enemy.getHeight();
                
                // Check collision with enemy
                if (isCircleRectangleCollision(bulletX, bulletY, bulletRadius, enemyX, enemyY, enemyWidth, enemyHeight)) {
                    // Enemy hit - reduce health
                    enemy.setHealth(enemy.getHealth() - 10);
                    // Remove bullet
                    bullets[i] = null;
                    break; // Break inner loop since bullet is destroyed
                }
            }
        }
    }
    
    /**
     * Checks if a circle and rectangle are colliding.
     * This is a simple implementation for circle-rectangle collision detection.
     *
     * @param circleX x-coordinate of circle center
     * @param circleY y-coordinate of circle center
     * @param radius radius of the circle
     * @param rectX x-coordinate of rectangle top-left corner
     * @param rectY y-coordinate of rectangle top-left corner
     * @param rectWidth width of the rectangle
     * @param rectHeight height of the rectangle
     * @return true if collision detected, false otherwise
     */
    private boolean isCircleRectangleCollision(int circleX, int circleY, int radius, 
                                               int rectX, int rectY, int rectWidth, int rectHeight) {
        // Find the closest point to the circle within the rectangle
        int closestX = Math.max(rectX, Math.min(circleX, rectX + rectWidth));
        int closestY = Math.max(rectY, Math.min(circleY, rectY + rectHeight));
        
        // Calculate distance between circle center and closest point
        int distanceX = circleX - closestX;
        int distanceY = circleY - closestY;
        
        // Check if distance is less than or equal to radius
        return (distanceX * distanceX + distanceY * distanceY) <= (radius * radius);
    }
}