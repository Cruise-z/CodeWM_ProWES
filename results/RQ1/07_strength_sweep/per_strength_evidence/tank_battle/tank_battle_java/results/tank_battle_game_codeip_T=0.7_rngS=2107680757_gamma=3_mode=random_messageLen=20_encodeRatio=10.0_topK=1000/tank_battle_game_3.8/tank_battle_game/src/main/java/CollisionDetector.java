/**
 * CollisionDetector class is responsible for detecting collisions between game entities.
 * It implements the core collision detection logic for bullets, tanks, and map boundaries.
 */
public class CollisionDetector {
    // List to store detected collisions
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
     * This method checks for collisions between bullets and tanks, as well as 
     * boundary collisions for bullets and tanks.
     *
     * @param bullets Array of bullets in the game
     * @param enemies Array of enemy tanks
     * @param player The player tank
     * @param map The game map
     */
    public void detectCollisions(Bullet[] bullets, Tank[] enemies, Tank player, Map map) {
        // Clear previous collisions
        this.collisions.clear();
        
        // Get map boundaries
        java.awt.Rectangle mapBounds = map.getBoundaries();
        
        // Check collisions for each bullet
        for (Bullet bullet : bullets) {
            if (bullet == null) {
                continue;
            }
            
            // Check bullet boundary collision
            if (!mapBounds.contains(bullet.getX(), bullet.getY())) {
                this.collisions.add(new Collision(Collision.Type.BULLET_BOUNDARY, bullet, null));
                continue;
            }
            
            // Check bullet-enemy collision
            for (Tank enemy : enemies) {
                if (enemy == null) {
                    continue;
                }
                
                if (isColliding(bullet, enemy)) {
                    this.collisions.add(new Collision(Collision.Type.BULLET_ENEMY, bullet, enemy));
                    break; // One collision per bullet
                }
            }
            
            // Check bullet-player collision
            if (player != null && isColliding(bullet, player)) {
                this.collisions.add(new Collision(Collision.Type.BULLET_PLAYER, bullet, player));
            }
        }
        
        // Check player boundary collision
        if (player != null) {
            if (!mapBounds.contains(player.getX(), player.getY())) {
                this.collisions.add(new Collision(Collision.Type.TANK_BOUNDARY, player, null));
            }
        }
        
        // Check enemy boundary collisions
        for (Tank enemy : enemies) {
            if (enemy == null) {
                continue;
            }
            
            if (!mapBounds.contains(enemy.getX(), enemy.getY())) {
                this.collisions.add(new Collision(Collision.Type.TANK_BOUNDARY, enemy, null));
            }
        }
    }

    /**
     * Checks if two game entities are colliding.
     * This is a simple bounding box collision check.
     *
     * @param entity1 First entity to check
     * @param entity2 Second entity to check
     * @return true if entities are colliding, false otherwise
     */
    private boolean isColliding(GameEntity entity1, GameEntity entity2) {
        // Simple rectangular collision detection
        return entity1.getX() < entity2.getX() + 30 &&  // Assuming 30px width
               entity1.getX() + 30 > entity2.getX() &&
               entity1.getY() < entity2.getY() + 30 &&  // Assuming 30px height
               entity1.getY() + 30 > entity2.getY();
    }

    /**
     * Gets the list of detected collisions.
     *
     * @return List of collisions detected
     */
    public java.util.List<Collision> getCollisions() {
        return this.collisions;
    }
    
    /**
     * Inner class representing a collision event.
     */
    public static class Collision {
        public enum Type {
            BULLET_ENEMY,
            BULLET_PLAYER,
            BULLET_BOUNDARY,
            TANK_BOUNDARY
        }
        
        private Type type;
        private GameEntity entity1;
        private GameEntity entity2;
        
        /**
         * Constructor for Collision class.
         *
         * @param type The type of collision
         * @param entity1 First entity involved in collision
         * @param entity2 Second entity involved in collision (can be null)
         */
        public Collision(Type type, GameEntity entity1, GameEntity entity2) {
            this.type = type;
            this.entity1 = entity1;
            this.entity2 = entity2;
        }
        
        /**
         * Gets the type of collision.
         *
         * @return The collision type
         */
        public Type getType() {
            return this.type;
        }
        
        /**
         * Gets the first entity involved in collision.
         *
         * @return First entity
         */
        public GameEntity getEntity1() {
            return this.entity1;
        }
        
        /**
         * Gets the second entity involved in collision.
         *
         * @return Second entity (may be null)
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