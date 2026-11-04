/**
 * CollisionDetector class is responsible for detecting collisions between game entities.
 * It handles collision detection between bullets, tanks, and map boundaries.
 */
public class CollisionDetector {
    // Collision detection results storage
    private CollisionResult[] collisions;
    private static final int MAX_COLLISIONS = 100;

    /**
     * Constructor for CollisionDetector class.
     * Initializes the collisions array.
     */
    public CollisionDetector() {
        this.collisions = new CollisionResult[MAX_COLLISIONS];
    }

    /**
     * Detects collisions between bullets, tanks, and map boundaries.
     * 
     * @param bullets array of active bullets in the game
     * @param enemies array of enemy tanks
     * @param player player tank
     * @param map game map
     */
    public void detectCollisions(Bullet[] bullets, Tank[] enemies, Tank player, Map map) {
        // Clear previous collisions
        for (int i = 0; i < collisions.length; i++) {
            collisions[i] = null;
        }

        int collisionCount = 0;

        // Check collisions between bullets and enemies
        for (int i = 0; i < bullets.length && collisionCount < MAX_COLLISIONS; i++) {
            Bullet bullet = bullets[i];
            if (bullet == null) {
                continue;
            }

            // Check collision with player tank
            if (isColliding(bullet, player)) {
                collisions[collisionCount++] = new CollisionResult(CollisionType.BULLET_PLAYER, bullet, player);
                // Remove the bullet after collision
                bullets[i] = null;
                // Reduce player health
                player.setHealth(player.getHealth() - 10);
                continue;
            }

            // Check collision with enemy tanks
            for (int j = 0; j < enemies.length && collisionCount < MAX_COLLISIONS; j++) {
                Tank enemy = enemies[j];
                if (enemy == null || enemy.getHealth() <= 0) {
                    continue;
                }

                if (isColliding(bullet, enemy)) {
                    collisions[collisionCount++] = new CollisionResult(CollisionType.BULLET_ENEMY, bullet, enemy);
                    // Remove the bullet after collision
                    bullets[i] = null;
                    // Reduce enemy health
                    enemy.setHealth(enemy.getHealth() - 10);
                    break;
                }
            }

            // Check if bullet is out of bounds
            if (!map.isWithinBoundaries(bullet.getX(), bullet.getY())) {
                collisions[collisionCount++] = new CollisionResult(CollisionType.BULLET_BOUNDARY, bullet, null);
                // Remove the bullet after going out of bounds
                bullets[i] = null;
            }
        }

        // Check collisions between player and enemies
        for (int i = 0; i < enemies.length && collisionCount < MAX_COLLISIONS; i++) {
            Tank enemy = enemies[i];
            if (enemy == null || enemy.getHealth() <= 0) {
                continue;
            }

            if (isColliding(player, enemy)) {
                collisions[collisionCount++] = new CollisionResult(CollisionType.PLAYER_ENEMY, player, enemy);
                // Reduce player health
                player.setHealth(player.getHealth() - 5);
                // Reduce enemy health
                enemy.setHealth(enemy.getHealth() - 5);
            }
        }
    }

    /**
     * Checks if two game entities are colliding.
     * 
     * @param entity1 first game entity
     * @param entity2 second game entity
     * @return true if entities are colliding, false otherwise
     */
    private boolean isColliding(GameEntity entity1, GameEntity entity2) {
        // Simple circle-based collision detection
        int distanceX = entity1.getX() - entity2.getX();
        int distanceY = entity1.getY() - entity2.getY();
        int distanceSquared = distanceX * distanceX + distanceY * distanceY;
        
        // Assuming both entities have a radius of 20 for collision detection
        int radiusSum = 20 + 20;
        return distanceSquared < (radiusSum * radiusSum);
    }

    /**
     * Gets the array of detected collisions.
     * 
     * @return array of CollisionResult objects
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
        BULLET_BOUNDARY,
        PLAYER_ENEMY
    }

    /**
     * Class to store information about a collision event.
     */
    public static class CollisionResult {
        private final CollisionType type;
        private final GameEntity entity1;
        private final GameEntity entity2;

        /**
         * Constructor for CollisionResult.
         * 
         * @param type type of collision
         * @param entity1 first entity involved in collision
         * @param entity2 second entity involved in collision
         */
        public CollisionResult(CollisionType type, GameEntity entity1, GameEntity entity2) {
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
         * Gets the first entity involved in collision.
         * 
         * @return first entity
         */
        public GameEntity getEntity1() {
            return entity1;
        }

        /**
         * Gets the second entity involved in collision.
         * 
         * @return second entity
         */
        public GameEntity getEntity2() {
            return entity2;
        }
    }

    /**
     * Interface for game entities that can be checked for collisions.
     */
    public interface GameEntity {
        int getX();
        int getY();
    }
}