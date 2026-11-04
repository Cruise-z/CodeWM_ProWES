/**
 * CollisionDetector class is responsible for detecting collisions between game entities.
 * It implements the core collision detection logic for the tank game.
 */
public class CollisionDetector {
    // Store detected collisions
    private java.util.List<Collision> collisions;

    /**
     * Constructor for the CollisionDetector class.
     * Initializes the collisions list.
     */
    public CollisionDetector() {
        this.collisions = new java.util.ArrayList<>();
    }

    /**
     * Detects collisions between tanks, bullets, and map boundaries.
     * This method checks for collisions between player tanks, enemy tanks,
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
        if (player != null) {
            for (Tank enemy : enemies) {
                if (enemy != null && enemy.getHealth() > 0) {
                    if (isColliding(player, enemy)) {
                        this.collisions.add(new Collision(player, enemy, CollisionType.TANK_TO_TANK));
                    }
                }
            }
            
            // Check collisions between player and bullets (enemy bullets)
            for (Bullet bullet : bullets) {
                if (bullet != null) {
                    if (isColliding(player, bullet)) {
                        this.collisions.add(new Collision(player, bullet, CollisionType.TANK_TO_BULLET));
                    }
                }
            }
        }
        
        // Check collisions between enemies and bullets
        for (Tank enemy : enemies) {
            if (enemy != null && enemy.getHealth() > 0) {
                for (Bullet bullet : bullets) {
                    if (bullet != null) {
                        if (isColliding(enemy, bullet)) {
                            this.collisions.add(new Collision(enemy, bullet, CollisionType.TANK_TO_BULLET));
                        }
                    }
                }
            }
        }
        
        // Check collisions between bullets and map boundaries
        for (Bullet bullet : bullets) {
            if (bullet != null) {
                if (!map.isWithinBoundaries(bullet.getX(), bullet.getY())) {
                    this.collisions.add(new Collision(bullet, map, CollisionType.BULLET_TO_BOUNDARY));
                }
            }
        }
    }

    /**
     * Checks if two entities are colliding.
     * This is a simple bounding box collision detection.
     *
     * @param entity1 first entity
     * @param entity2 second entity
     * @return true if entities are colliding, false otherwise
     */
    private boolean isColliding(Entity entity1, Entity entity2) {
        if (entity1 == null || entity2 == null) {
            return false;
        }
        
        // Get positions and sizes of both entities
        int x1 = entity1.getX();
        int y1 = entity1.getY();
        int size1 = entity1.getSize();
        
        int x2 = entity2.getX();
        int y2 = entity2.getY();
        int size2 = entity2.getSize();
        
        // Simple bounding box collision detection
        return x1 < x2 + size2 &&
               x1 + size1 > x2 &&
               y1 < y2 + size2 &&
               y1 + size1 > y2;
    }

    /**
     * Gets the list of detected collisions.
     *
     * @return list of collisions
     */
    public java.util.List<Collision> getCollisions() {
        return this.collisions;
    }
    
    /**
     * Represents a collision between two entities.
     */
    public static class Collision {
        private Entity entity1;
        private Entity entity2;
        private CollisionType type;
        
        /**
         * Constructor for the Collision class.
         *
         * @param entity1 first entity involved in collision
         * @param entity2 second entity involved in collision
         * @param type type of collision
         */
        public Collision(Entity entity1, Entity entity2, CollisionType type) {
            this.entity1 = entity1;
            this.entity2 = entity2;
            this.type = type;
        }
        
        /**
         * Gets the first entity involved in the collision.
         *
         * @return first entity
         */
        public Entity getEntity1() {
            return this.entity1;
        }
        
        /**
         * Gets the second entity involved in the collision.
         *
         * @return second entity
         */
        public Entity getEntity2() {
            return this.entity2;
        }
        
        /**
         * Gets the type of collision.
         *
         * @return collision type
         */
        public CollisionType getType() {
            return this.type;
        }
    }
    
    /**
     * Enum representing different types of collisions.
     */
    public enum CollisionType {
        TANK_TO_TANK,
        TANK_TO_BULLET,
        BULLET_TO_BOUNDARY
    }
}