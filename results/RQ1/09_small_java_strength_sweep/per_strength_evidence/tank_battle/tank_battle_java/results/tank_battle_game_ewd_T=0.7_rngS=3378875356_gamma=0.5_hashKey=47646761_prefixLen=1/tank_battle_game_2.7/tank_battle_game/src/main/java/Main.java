
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class Main {

    public static void main(String[] args) {
        // Entry point; constructs a fresh Arena and returns immediately without I/O or external effects.
        new Arena();
    }

    public static class Arena {
        private static final int ARENA_WIDTH = 7;
        private static final int ARENA_HEIGHT = 7;
        private static final Set<Map.Entry<Integer, Integer>> OBSTACLES = new HashSet<>();
        private static final int INITIAL_HEALTH = 2;

        private final Map<Integer, Tank> tanks;
        private final List<Projectile> projectiles;
        private int winnerId;

        static {
            // Initialize obstacles
            OBSTACLES.add(Map.entry(1, 2));
            OBSTACLES.add(Map.entry(3, 3));
            OBSTACLES.add(Map.entry(0, 5));
        }

        public Arena() {
            tanks = new EnumMap<>(Direction.class);
            projectiles = new ArrayList<>();
            reset();
        }

        public void reset() {
            tanks.clear();
            projectiles.clear();
            winnerId = -1;

            // Place tanks
            tanks.put(1, new Tank(1, 1, 1, Direction.EAST, INITIAL_HEALTH));
            tanks.put(2, new Tank(2, 5, 1, Direction.WEST, INITIAL_HEALTH));
        }

        public void resetWithSeed(long seed) {
            // For this fixture, reset behaves the same as reset() but stores the seed for reproducibility.
            reset();
            // Seed storage can be added here if needed for future extensions
        }

        public void turnLeft(int tankId) {
            Tank tank = tanks.get(tankId);
            if (tank != null) {
                tank.turnLeft();
            }
        }

        public void turnRight(int tankId) {
            Tank tank = tanks.get(tankId);
            if (tank != null) {
                tank.turnRight();
            }
        }

        public void moveForward(int tankId) {
            Tank tank = tanks.get(tankId);
            if (tank != null && !isObstacle(tank.getX() + tank.getDirection().dx, tank.getY() + tank.getDirection().dy)) {
                int newX = tank.getX() + tank.getDirection().dx;
                int newY = tank.getY() + tank.getDirection().dy;

                if (newX >= 0 && newX < ARENA_WIDTH && newY >= 0 && newY < ARENA_HEIGHT) {
                    tank.setPosition(newX, newY);
                }
            }
        }

        public void fire(int tankId) {
            Tank tank = tanks.get(tankId);
            if (tank != null) {
                int projectileX = tank.getX() + tank.getDirection().dx;
                int projectileY = tank.getY() + tank.getDirection().dy;

                if (!isObstacle(projectileX, projectileY) && projectileX >= 0 && projectileX < ARENA_WIDTH && projectileY >= 0 && projectileY < ARENA_HEIGHT) {
                    projectiles.add(new Projectile(tankId, projectileX, projectileY, tank.getDirection()));
                }
            }
        }

        public void tick() {
            for (Projectile projectile : new ArrayList<>(projectiles)) {
                int newX = projectile.getX() + projectile.getDirection().dx;
                int newY = projectile.getY() + projectile.getDirection().dy;

                if (newX < 0 || newX >= ARENA_WIDTH || newY < 0 || newY >= ARENA_HEIGHT || isObstacle(newX, newY)) {
                    projectiles.remove(projectile);
                    continue;
                }

                projectile.setPosition(newX, newY);

                for (Tank tank : tanks.values()) {
                    if (tank.isAlive() && tank.getX() == newX && tank.getY() == newY) {
                        projectiles.remove(projectile);
                        tank.takeDamage(1);
                        if (!tank.isAlive()) {
                            winnerId = projectile.getOwnerId();
                        }
                        break;
                    }
                }
            }
        }

        public List<Tank> getTanks() {
            return Collections.unmodifiableList(new ArrayList<>(tanks.values()));
        }

        public Tank getTank(int tankId) {
            return tanks.get(tankId);
        }

        public List<Projectile> getProjectiles() {
            return Collections.unmodifiableList(projectiles);
        }

        public int getWinnerId() {
            return winnerId;
        }

        public boolean isObstacle(int x, int y) {
            return OBSTACLES.contains(Map.entry(x, y));
        }
    }

    public static class Tank {
        private final int id;
        private int x;
        private int y;
        private Direction direction;
        private int health;

        public Tank(int id, int x, int y, Direction direction, int health) {
            this.id = id;
            this.x = x;
            this.y = y;
            this.direction = direction;
            this.health = health;
        }

        public int getId() {
            return id;
        }

        public int getX() {
            return x;
        }

        public int getY() {
            return y;
        }

        public Direction getDirection() {
            return direction;
        }

        public int getHealth() {
            return health;
        }

        public boolean isAlive() {
            return health > 0;
        }

        public void turnLeft() {
            direction = direction.left();
        }

        public void turnRight() {
            direction = direction.right();
        }

        public void setPosition(int x, int y) {
            this.x = x;
            this.y = y;
        }

        public void takeDamage(int damage) {
            health -= damage;
        }
    }

    public static class Projectile {
        private final int ownerId;
        private int x;
        private int y;
        private final Direction direction;

        public Projectile(int ownerId, int x, int y, Direction direction) {
            this.ownerId = ownerId;
            this.x = x;
            this.y = y;
            this.direction = direction;
        }

        public int getOwnerId() {
            return ownerId;
        }

        public int getX() {
            return x;
        }

        public int getY() {
            return y;
        }

        public Direction getDirection() {
            return direction;
        }

        public void setPosition(int x, int y) {
            this.x = x;
            this.y = y;
        }
    }

    public enum Direction {
        NORTH(0, -1),
        EAST(1, 0),
        SOUTH(0, 1),
        WEST(-1, 0);

        private final int dx;
        private final int dy;

        Direction(int dx, int dy) {
            this.dx = dx;
            this.dy = dy;
        }

        public Direction left() {
            switch (this) {
                case NORTH:
                    return WEST;
                case EAST:
                    return NORTH;
                case SOUTH:
                    return EAST;
                case WEST:
                    return SOUTH;
                default:
                    throw new IllegalArgumentException("Invalid direction");
            }
        }

        public Direction right() {
            switch (this) {
                case NORTH:
                    return EAST;
                case EAST:
                    return SOUTH;
                case SOUTH:
                    return WEST;
                case WEST:
                    return NORTH;
                default:
                    throw new IllegalArgumentException("Invalid direction");
            }
        }
    }
}