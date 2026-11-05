/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the pure rule logic for detecting collisions between
 * tanks, bullets, and map boundaries.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between game entities.
     * This method checks for collisions between the player tank, enemy tanks,
     * bullets, and map boundaries.
     *
     * @param player    The player tank
     * @param enemies   Array of enemy tanks
     * @param bullets   Array of bullets
     * @param map       The game map
     */
    public void detectCollisions(Tank player, Tank[] enemies, Bullet[] bullets, Map map) {
        // Check player-tank collisions
        checkPlayerTankCollisions(player, enemies);
        
        // Check bullet-tank collisions
        checkBulletTankCollisions(bullets, player, enemies);
        
        // Check bullet-map boundary collisions
        checkBulletMapCollisions(bullets, map);
    }
    
    /**
     * Checks for collisions between the player tank and enemy tanks.
     *
     * @param player  The player tank
     * @param enemies Array of enemy tanks
     */
    private void checkPlayerTankCollisions(Tank player, Tank[] enemies) {
        // Simple collision detection between player and each enemy
        for (Tank enemy : enemies) {
            if (enemy != null && player != null) {
                // Simple bounding box collision
                if (isColliding(player, enemy)) {
                    // Reduce health on collision
                    player.setHealth(player.getHealth() - 10);
                    enemy.setHealth(enemy.getHealth() - 10);
                }
            }
        }
    }
    
    /**
     * Checks for collisions between bullets and tanks (both player and enemies).
     *
     * @param bullets Array of bullets
     * @param player  The player tank
     * @param enemies Array of enemy tanks
     */
    private void checkBulletTankCollisions(Bullet[] bullets, Tank player, Tank[] enemies) {
        // Check each bullet against all tanks
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            if (bullet != null) {
                // Check collision with player tank
                if (player != null && isColliding(bullet, player)) {
                    player.setHealth(player.getHealth() - 10);
                    bullets[i] = null; // Remove bullet
                }
                
                // Check collision with enemy tanks
                for (int j = 0; j < enemies.length; j++) {
                    Tank enemy = enemies[j];
                    if (enemy != null && isColliding(bullet, enemy)) {
                        enemy.setHealth(enemy.getHealth() - 10);
                        bullets[i] = null; // Remove bullet
                        break; // Break inner loop as bullet is destroyed
                    }
                }
            }
        }
    }
    
    /**
     * Checks for collisions between bullets and map boundaries.
     *
     * @param bullets Array of bullets
     * @param map     The game map
     */
    private void checkBulletMapCollisions(Bullet[] bullets, Map map) {
        // Check each bullet against map boundaries
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            if (bullet != null && !map.isBulletInBounds(bullet)) {
                bullets[i] = null; // Remove bullet if out of bounds
            }
        }
    }
    
    /**
     * Determines if two game entities are colliding.
     * Uses simple axis-aligned bounding box collision detection.
     *
     * @param entity1 First game entity
     * @param entity2 Second game entity
     * @return true if entities are colliding, false otherwise
     */
    private boolean isColliding(GameEntity entity1, GameEntity entity2) {
        // Simple AABB collision detection
        return entity1.getX() < entity2.getX() + entity2.getSize() &&
               entity1.getX() + entity1.getSize() > entity2.getX() &&
               entity1.getY() < entity2.getY() + entity2.getSize() &&
               entity1.getY() + entity1.getSize() > entity2.getY();
    }
    
    /**
     * Interface for game entities that can be checked for collision.
     * This interface is used by the collision detection logic.
     */
    private interface GameEntity {
        int getX();
        int getY();
        int getSize();
    }
    
    /**
     * Implementation of GameEntity interface for Tank class.
     * This allows Tank objects to be used in collision detection.
     */
    private static class TankEntityAdapter implements GameEntity {
        private final Tank tank;
        
        public TankEntityAdapter(Tank tank) {
            this.tank = tank;
        }
        
        @Override
        public int getX() {
            return tank.getX();
        }
        
        @Override
        public int getY() {
            return tank.getY();
        }
        
        @Override
        public int getSize() {
            return 30; // Tank size constant
        }
    }
    
    /**
     * Implementation of GameEntity interface for Bullet class.
     * This allows Bullet objects to be used in collision detection.
     */
    private static class BulletEntityAdapter implements GameEntity {
        private final Bullet bullet;
        
        public BulletEntityAdapter(Bullet bullet) {
            this.bullet = bullet;
        }
        
        @Override
        public int getX() {
            return bullet.getX();
        }
        
        @Override
        public int getY() {
            return bullet.getY();
        }
        
        @Override
        public int getSize() {
            return bullet.getSize();
        }
    }
}