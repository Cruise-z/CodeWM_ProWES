/**
 * CollisionDetector class is responsible for detecting collisions between game entities.
 * It handles collision detection between bullets, tanks, and map boundaries.
 */
public class CollisionDetector {
    
    // Collision result container
    private CollisionResult[] collisions;
    
    /**
     * Constructor for CollisionDetector class.
     * Initializes the collision detection system.
     */
    public CollisionDetector() {
        // Initialize collisions array - will be populated during detection
        this.collisions = new CollisionResult[0];
    }
    
    /**
     * Detects collisions between bullets, tanks, and map boundaries.
     * 
     * @param bullets array of bullets in the game
     * @param enemies array of enemy tanks
     * @param player the player tank
     * @param map the game map
     */
    public void detectCollisions(Bullet[] bullets, Tank[] enemies, Tank player, Map map) {
        // Clear previous collisions
        this.collisions = new CollisionResult[0];
        
        // Check collisions between bullets and enemies
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            if (bullet == null) {
                continue;
            }
            
            // Check collision with each enemy tank
            for (int j = 0; j < enemies.length; j++) {
                Tank enemy = enemies[j];
                if (enemy == null || enemy.getHealth() <= 0) {
                    continue;
                }
                
                // Simple bounding box collision detection
                if (isColliding(bullet, enemy)) {
                    // Add collision result
                    addCollision(new CollisionResult(CollisionType.BULLET_ENEMY, bullet, enemy));
                    // Remove bullet and damage enemy
                    bullets[i] = null;
                    enemy.setHealth(enemy.getHealth() - 10);
                    break;
                }
            }
            
            // Check collision with player tank
            if (player != null && player.getHealth() > 0) {
                if (isColliding(bullet, player)) {
                    // Add collision result
                    addCollision(new CollisionResult(CollisionType.BULLET_PLAYER, bullet, player));
                    // Remove bullet and damage player
                    bullets[i] = null;
                    player.setHealth(player.getHealth() - 10);
                    break;
                }
            }
            
            // Check if bullet is out of bounds
            if (!map.isBulletWithinBounds(bullet)) {
                // Remove bullet
                bullets[i] = null;
            }
        }
        
        // Check collisions between tanks and map boundaries
        checkTankBoundaryCollisions(enemies, map);
        if (player != null) {
            checkTankBoundaryCollisions(new Tank[]{player}, map);
        }
    }
    
    /**
     * Helper method to check if two entities are colliding.
     * 
     * @param bullet the bullet to check
     * @param tank the tank to check
     * @return true if they are colliding, false otherwise
     */
    private boolean isColliding(Bullet bullet, Tank tank) {
        // Simple circle-based collision detection
        int bulletX = bullet.getX();
        int bulletY = bullet.getY();
        int tankX = tank.getX();
        int tankY = tank.getY();
        int bulletSize = bullet.getSize();
        int tankSize = 20; // Assuming tank size is 20x20
        
        // Calculate distance between centers
        int dx = bulletX - tankX;
        int dy = bulletY - tankY;
        int distanceSquared = dx * dx + dy * dy;
        
        // Compare with sum of radii squared
        int radiusSum = bulletSize / 2 + tankSize / 2;
        return distanceSquared <= radiusSum * radiusSum;
    }
    
    /**
     * Helper method to check collisions between tanks and map boundaries.
     * 
     * @param tanks array of tanks to check
     * @param map the game map
     */
    private void checkTankBoundaryCollisions(Tank[] tanks, Map map) {
        for (Tank tank : tanks) {
            if (tank == null || tank.getHealth() <= 0) {
                continue;
            }
            
            // Check if tank is outside map boundaries
            if (!map.isTankWithinBounds(tank)) {
                // Add collision result for boundary collision
                addCollision(new CollisionResult(CollisionType.TANK_BOUNDARY, tank, map));
                // Optionally reduce tank health or reset position
                tank.setHealth(tank.getHealth() - 5);
            }
        }
    }
    
    /**
     * Adds a collision result to the collisions array.
     * 
     * @param collision the collision result to add
     */
    private void addCollision(CollisionResult collision) {
        // Resize array and add new collision
        CollisionResult[] newCollisions = new CollisionResult[collisions.length + 1];
        System.arraycopy(collisions, 0, newCollisions, 0, collisions.length);
        newCollisions[collisions.length] = collision;
        collisions = newCollisions;
    }
    
    /**
     * Gets the array of detected collisions.
     * 
     * @return array of collision results
     */
    public CollisionResult[] getCollisions() {
        return collisions;
    }
    
    /**
     * Enum representing different types of collisions.
     */
    public enum CollisionType {
        BULLET_ENEMY,
        BULLET_PLAYER,
        TANK_BOUNDARY
    }
    
    /**
     * Class representing a collision result.
     */
    public static class CollisionResult {
        private CollisionType type;
        private Bullet bullet;
        private Tank tank;
        private Map map;
        
        /**
         * Constructor for CollisionResult.
         * 
         * @param type the type of collision
         * @param bullet the bullet involved in collision (can be null)
         * @param tank the tank involved in collision (can be null)
         */
        public CollisionResult(CollisionType type, Bullet bullet, Tank tank) {
            this.type = type;
            this.bullet = bullet;
            this.tank = tank;
        }
        
        /**
         * Constructor for CollisionResult involving map boundary.
         * 
         * @param type the type of collision
         * @param tank the tank involved in collision
         * @param map the map involved in collision
         */
        public CollisionResult(CollisionType type, Tank tank, Map map) {
            this.type = type;
            this.tank = tank;
            this.map = map;
        }
        
        /**
         * Gets the type of collision.
         * 
         * @return collision type
         */
        public CollisionType getType() {
            return type;
        }
        
        /**
         * Gets the bullet involved in collision.
         * 
         * @return bullet or null
         */
        public Bullet getBullet() {
            return bullet;
        }
        
        /**
         * Gets the tank involved in collision.
         * 
         * @return tank or null
         */
        public Tank getTank() {
            return tank;
        }
        
        /**
         * Gets the map involved in collision.
         * 
         * @return map or null
         */
        public Map getMap() {
            return map;
        }
    }
}