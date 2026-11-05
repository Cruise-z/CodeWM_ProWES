/**
 * CollisionDetector class is responsible for detecting collisions between game entities.
 * It implements the core collision detection logic for the tank game.
 */
public class CollisionDetector {
    
    // Collision detection results storage
    private java.util.List<Collision> collisions;
    
    /**
     * Constructor for CollisionDetector class.
     * Initializes the collision list to store detected collisions.
     */
    public CollisionDetector() {
        this.collisions = new java.util.ArrayList<>();
    }
    
    /**
     * Detects collisions between game entities.
     * This method checks for collisions between the player tank, enemy tanks,
     * bullets, and the game map boundaries.
     *
     * @param player the player tank
     * @param enemies array of enemy tanks
     * @param bullets array of bullets
     * @param map the game map
     */
    public void detectCollisions(Tank player, Tank[] enemies, Bullet[] bullets, Map map) {
        // Clear previous collisions
        this.collisions.clear();
        
        // Check collisions between player and enemies
        checkPlayerEnemyCollisions(player, enemies);
        
        // Check collisions between bullets and enemies
        checkBulletEnemyCollisions(bullets, enemies);
        
        // Check collisions between bullets and map boundaries
        checkBulletMapCollisions(bullets, map);
    }
    
    /**
     * Checks for collisions between the player tank and enemy tanks.
     *
     * @param player the player tank
     * @param enemies array of enemy tanks
     */
    private void checkPlayerEnemyCollisions(Tank player, Tank[] enemies) {
        if (player == null) {
            return;
        }
        
        for (Tank enemy : enemies) {
            if (enemy != null && isColliding(player, enemy)) {
                // Add collision between player and enemy
                collisions.add(new Collision(CollisionType.PLAYER_ENEMY, player, enemy));
            }
        }
    }
    
    /**
     * Checks for collisions between bullets and enemy tanks.
     *
     * @param bullets array of bullets
     * @param enemies array of enemy tanks
     */
    private void checkBulletEnemyCollisions(Bullet[] bullets, Tank[] enemies) {
        if (bullets == null || enemies == null) {
            return;
        }
        
        for (Bullet bullet : bullets) {
            if (bullet == null) {
                continue;
            }
            
            for (Tank enemy : enemies) {
                if (enemy != null && isColliding(bullet, enemy)) {
                    // Add collision between bullet and enemy
                    collisions.add(new Collision(CollisionType.BULLET_ENEMY, bullet, enemy));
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
        if (bullets == null || map == null) {
            return;
        }
        
        for (Bullet bullet : bullets) {
            if (bullet == null) {
                continue;
            }
            
            // Check if bullet is outside map boundaries
            if (!map.isInBounds(bullet.getX(), bullet.getY())) {
                // Add collision between bullet and map boundary
                collisions.add(new Collision(CollisionType.BULLET_MAP, bullet, map));
            }
        }
    }
    
    /**
     * Determines if two game entities are colliding.
     * This is a simple bounding box collision detection.
     *
     * @param entity1 first game entity
     * @param entity2 second game entity
     * @return true if entities are colliding, false otherwise
     */
    private boolean isColliding(GameEntity entity1, GameEntity entity2) {
        if (entity1 == null || entity2 == null) {
            return false;
        }
        
        // Simple bounding box collision detection
        // Assuming both entities have getX(), getY() methods and a radius or size
        int x1 = entity1.getX();
        int y1 = entity1.getY();
        int x2 = entity2.getX();
        int y2 = entity2.getY();
        
        // Define a simple collision threshold (e.g., 20 pixels)
        int collisionThreshold = 20;
        
        // Calculate distance between entities
        int dx = x1 - x2;
        int dy = y1 - y2;
        int distanceSquared = dx * dx + dy * dy;
        
        // Compare with squared collision threshold to avoid sqrt calculation
        return distanceSquared <= collisionThreshold * collisionThreshold;
    }
    
    /**
     * Gets the list of detected collisions.
     *
     * @return list of collision objects
     */
    public java.util.List<Collision> getCollisions() {
        return new java.util.ArrayList<>(collisions);
    }
    
    /**
     * Enum representing different types of collisions.
     */
    public enum CollisionType {
        PLAYER_ENEMY,
        BULLET_ENEMY,
        BULLET_MAP
    }
    
    /**
     * Inner class representing a collision event between two game entities.
     */
    public static class Collision {
        private final CollisionType type;
        private final GameEntity entity1;
        private final GameEntity entity2;
        
        /**
         * Constructor for Collision class.
         *
         * @param type the type of collision
         * @param entity1 first entity involved in collision
         * @param entity2 second entity involved in collision
         */
        public Collision(CollisionType type, GameEntity entity1, GameEntity entity2) {
            this.type = type;
            this.entity1 = entity1;
            this.entity2 = entity2;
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
         * Gets the first entity involved in the collision.
         *
         * @return first entity
         */
        public GameEntity getEntity1() {
            return entity1;
        }
        
        /**
         * Gets the second entity involved in the collision.
         *
         * @return second entity
         */
        public GameEntity getEntity2() {
            return entity2;
        }
    }
    
    /**
     * Interface for game entities that can participate in collision detection.
     */
    public interface GameEntity {
        int getX();
        int getY();
    }
}