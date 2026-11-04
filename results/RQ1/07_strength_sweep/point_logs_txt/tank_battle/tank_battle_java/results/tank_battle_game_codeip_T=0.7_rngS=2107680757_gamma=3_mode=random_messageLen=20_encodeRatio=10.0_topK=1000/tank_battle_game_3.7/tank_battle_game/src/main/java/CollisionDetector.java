/**
 * CollisionDetector class is responsible for detecting collisions between game entities.
 * It implements the core collision detection logic for bullets, tanks, and map boundaries.
 */
public class CollisionDetector {
    // Store detected collisions for later processing
    private java.util.List<Collision> collisions;

    /**
     * Constructor for CollisionDetector class.
     * Initializes the collisions list.
     */
    public CollisionDetector() {
        this.collisions = new java.util.ArrayList<>();
    }

    /**
     * Detects collisions between bullets, tanks, and map boundaries.
     * This method checks for collisions between all bullets and tanks,
     * as well as boundary collisions for bullets and tanks.
     *
     * @param bullets array of bullets in the game
     * @param enemies array of enemy tanks
     * @param player the player tank
     * @param map the game map
     */
    public void detectCollisions(Bullet[] bullets, Tank[] enemies, Tank player, Map map) {
        // Clear previous collisions
        this.collisions.clear();
        
        // Get map boundaries
        java.awt.Rectangle boundaries = map.getBoundaries();
        
        // Check collisions for each bullet
        for (Bullet bullet : bullets) {
            if (bullet == null) {
                continue;
            }
            
            // Check bullet boundary collision
            if (!boundaries.contains(bullet.getX(), bullet.getY())) {
                this.collisions.add(new Collision(CollisionType.BULLET_BOUNDARY, bullet, null));
                continue;
            }
            
            // Check bullet-enemy collision
            for (Tank enemy : enemies) {
                if (enemy == null) {
                    continue;
                }
                
                if (isColliding(bullet, enemy)) {
                    this.collisions.add(new Collision(CollisionType.BULLET_ENEMY, bullet, enemy));
                    break; // One collision per bullet
                }
            }
            
            // Check bullet-player collision
            if (player != null && isColliding(bullet, player)) {
                this.collisions.add(new Collision(CollisionType.BULLET_PLAYER, bullet, player));
            }
        }
        
        // Check player boundary collision
        if (player != null) {
            if (!boundaries.contains(player.getX(), player.getY())) {
                this.collisions.add(new Collision(CollisionType.TANK_BOUNDARY, player, null));
            }
        }
        
        // Check enemy boundary collisions
        for (Tank enemy : enemies) {
            if (enemy == null) {
                continue;
            }
            
            if (!boundaries.contains(enemy.getX(), enemy.getY())) {
                this.collisions.add(new Collision(CollisionType.TANK_BOUNDARY, enemy, null));
            }
        }
    }

    /**
     * Checks if two game entities are colliding.
     * This is a simple bounding box collision check.
     *
     * @param entity1 first entity to check
     * @param entity2 second entity to check
     * @return true if entities are colliding, false otherwise
     */
    private boolean isColliding(GameEntity entity1, GameEntity entity2) {
        // Simple rectangular collision detection
        return (entity1.getX() < entity2.getX() + 30 && 
                entity1.getX() + 30 > entity2.getX() &&
                entity1.getY() < entity2.getY() + 30 &&
                entity1.getY() + 30 > entity2.getY());
    }

    /**
     * Gets the list of detected collisions.
     *
     * @return list of Collision objects
     */
    public java.util.List<Collision> getCollisions() {
        return this.collisions;
    }
    
    /**
     * Enum representing different types of collisions.
     */
    public enum CollisionType {
        BULLET_ENEMY,
        BULLET_PLAYER,
        BULLET_BOUNDARY,
        TANK_BOUNDARY
    }
    
    /**
     * Inner class representing a collision event.
     */
    public static class Collision {
        private CollisionType type;
        private GameEntity entity1;
        private GameEntity entity2;
        
        /**
         * Constructor for Collision class.
         *
         * @param type type of collision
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
            return this.type;
        }
        
        /**
         * Gets the first entity involved in collision.
         *
         * @return first entity
         */
        public GameEntity getEntity1() {
            return this.entity1;
        }
        
        /**
         * Gets the second entity involved in collision.
         *
         * @return second entity
         */
        public GameEntity getEntity2() {
            return this.entity2;
        }
    }
    
    /**
     * Interface for game entities that can be checked for collision.
     */
    public interface GameEntity {
        int getX();
        int getY();
    }
}