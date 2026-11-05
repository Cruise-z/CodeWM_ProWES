/**
 * CollisionDetector class is responsible for detecting collisions between game entities.
 * It implements the core collision detection logic for the tank game.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between game entities including tanks, bullets, and map boundaries.
     * 
     * @param player the player tank
     * @param enemies array of enemy tanks
     * @param bullets array of bullets
     * @param map the game map
     */
    public void detectCollisions(Tank player, Tank[] enemies, Bullet[] bullets, Map map) {
        // Check player-tank collisions
        checkPlayerTankCollisions(player, enemies);
        
        // Check player-bullet collisions
        checkPlayerBulletCollisions(player, bullets);
        
        // Check enemy-tank collisions
        checkEnemyTankCollisions(enemies);
        
        // Check enemy-bullet collisions
        checkEnemyBulletCollisions(enemies, bullets);
        
        // Check bullet-map collisions
        checkBulletMapCollisions(bullets, map);
    }
    
    /**
     * Checks for collisions between the player tank and enemy tanks.
     * 
     * @param player the player tank
     * @param enemies array of enemy tanks
     */
    private void checkPlayerTankCollisions(Tank player, Tank[] enemies) {
        Rectangle playerRect = createRectangle(player);
        
        for (Tank enemy : enemies) {
            if (enemy != null) {
                Rectangle enemyRect = createRectangle(enemy);
                if (playerRect.intersects(enemyRect)) {
                    // Handle collision - reduce health or trigger other effects
                    // For simplicity, we just print a message
                    System.out.println("Player collided with an enemy tank!");
                }
            }
        }
    }
    
    /**
     * Checks for collisions between the player tank and bullets.
     * 
     * @param player the player tank
     * @param bullets array of bullets
     */
    private void checkPlayerBulletCollisions(Tank player, Bullet[] bullets) {
        Rectangle playerRect = createRectangle(player);
        
        for (Bullet bullet : bullets) {
            if (bullet != null) {
                Rectangle bulletRect = createRectangle(bullet);
                if (playerRect.intersects(bulletRect)) {
                    // Handle collision - reduce player health
                    // For simplicity, we just print a message
                    System.out.println("Player hit by a bullet!");
                }
            }
        }
    }
    
    /**
     * Checks for collisions between enemy tanks.
     * 
     * @param enemies array of enemy tanks
     */
    private void checkEnemyTankCollisions(Tank[] enemies) {
        for (int i = 0; i < enemies.length; i++) {
            if (enemies[i] != null) {
                Rectangle enemy1Rect = createRectangle(enemies[i]);
                for (int j = i + 1; j < enemies.length; j++) {
                    if (enemies[j] != null) {
                        Rectangle enemy2Rect = createRectangle(enemies[j]);
                        if (enemy1Rect.intersects(enemy2Rect)) {
                            // Handle collision - reduce health or trigger other effects
                            // For simplicity, we just print a message
                            System.out.println("Two enemy tanks collided!");
                        }
                    }
                }
            }
        }
    }
    
    /**
     * Checks for collisions between enemy bullets and player tank.
     * 
     * @param enemies array of enemy tanks
     * @param bullets array of bullets
     */
    private void checkEnemyBulletCollisions(Tank[] enemies, Bullet[] bullets) {
        Rectangle playerRect = createRectangle(enemies[0]); // Assume first enemy is player for this check
        
        for (Bullet bullet : bullets) {
            if (bullet != null) {
                Rectangle bulletRect = createRectangle(bullet);
                if (playerRect.intersects(bulletRect)) {
                    // Handle collision - reduce player health
                    // For simplicity, we just print a message
                    System.out.println("Player hit by an enemy bullet!");
                }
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
        Rectangle mapBounds = map.getBoundaries();
        
        for (Bullet bullet : bullets) {
            if (bullet != null) {
                Rectangle bulletRect = createRectangle(bullet);
                if (!mapBounds.intersects(bulletRect)) {
                    // Handle bullet going out of bounds - remove bullet
                    // For simplicity, we just print a message
                    System.out.println("Bullet went out of bounds!");
                }
            }
        }
    }
    
    /**
     * Creates a Rectangle representation of a game entity based on its position and dimensions.
     * 
     * @param entity the game entity (tank or bullet)
     * @return a Rectangle representing the entity's bounds
     */
    private Rectangle createRectangle(Tank entity) {
        return new Rectangle(entity.getX(), entity.getY(), entity.getWidth(), entity.getHeight());
    }
    
    /**
     * Creates a Rectangle representation of a bullet based on its position and dimensions.
     * 
     * @param bullet the bullet entity
     * @return a Rectangle representing the bullet's bounds
     */
    private Rectangle createRectangle(Bullet bullet) {
        return new Rectangle(bullet.getX(), bullet.getY(), bullet.getWidth(), bullet.getHeight());
    }
}