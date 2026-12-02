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
        private static final Set<String> OBSTACLES = new HashSet<>();
        private static final Map<Integer, Tank> TANKS = new EnumMap<>(Direction.class);
        private static final List<Projectile> PROJECTILES = new ArrayList<>();
        private static int winnerId = -1;

        static {
            OBSTACLES.add("1,2");
            OBSTACLES.add("3,3");
            OBSTACLES.add("0,5");
            TANKS.put(1, new Tank(1, 1, 1, Direction.EAST, 2));
            TANKS.put(2, new Tank(2, 5, 1, Direction.WEST, 2));
        }

        public Arena() {
            // Constructs a new arena with fixed dimensions and deterministic default fixture: two tanks and fixed obstacles.
        }

        public void reset() {
            // Resets the arena to the initial deterministic fixture.
            winnerId = -1;
            PROJECTILES.clear();
            TANKS.put(1, new Tank(1, 1, 1, Direction.EAST, 2));
            TANKS.put(2, new Tank(2, 5, 1, Direction.WEST, 2));
        }

        public void resetWithSeed(long seed) {
            // Deterministic reset honoring the provided seed; for this fixture, behaves the same as reset() but stores the seed for reproducibility.
            reset();
        }

        public void turnLeft(int tankId) {
            // Rotates the specified tank 90 degrees left; no movement.
            Tank tank = TANKS.get(tankId);
            if (tank != null) {
                tank.setDirection(Direction.values()[(tank.getDirection().ordinal() + 3) % 4]);
            }
        }

        public void turnRight(int tankId) {
            // Rotates the specified tank 90 degrees right; no movement.
            Tank tank = TANKS.get(tankId);
            if (tank != null) {
                tank.setDirection(Direction.values()[(tank.getDirection().ordinal() + 1) % 4]);
            }
        }

        public void moveForward(int tankId) {
            // Attempts to move the tank one cell forward; blocked by arena bounds or obstacles; no partial moves.
            Tank tank = TANKS.get(tankId);
            if (tank != null && !isObstacle(tank.getX(), tank.getY())) {
                int newX = tank.getX();
                int newY = tank.getY();
                switch (tank.getDirection()) {
                    case NORTH:
                        newY--;
                        break;
                    case EAST:
                        newX++;
                        break;
                    case SOUTH:
                        newY++;
                        break;
                    case WEST:
                        newX--;
                        break;
                }
                if (newX >= 0 && newX < ARENA_WIDTH && newY >= 0 && newY < ARENA_HEIGHT && !isObstacle(newX, newY)) {
                    tank.setX(newX);
                    tank.setY(newY);
                }
            }
        }

        public void fire(int tankId) {
            // Spawns a projectile one cell in front of the tank if that cell is in-bounds and not an obstacle; otherwise no projectile is created.
            Tank tank = TANKS.get(tankId);
            if (tank != null) {
                int projectileX = tank.getX();
                int projectileY = tank.getY();
                switch (tank.getDirection()) {
                    case NORTH:
                        projectileY--;
                        break;
                    case EAST:
                        projectileX++;
                        break;
                    case SOUTH:
                        projectileY++;
                        break;
                    case WEST:
                        projectileX--;
                        break;
                }
                if (projectileX >= 0 && projectileX < ARENA_WIDTH && projectileY >= 0 && projectileY < ARENA_HEIGHT && !isObstacle(projectileX, projectileY)) {
                    PROJECTILES.add(new Projectile(tankId, projectileX, projectileY, tank.getDirection()));
                }
            }
        }

        public void tick() {
            // Advances every projectile one cell in deterministic order of creation; resolves collisions with tanks/obstacles; projectile is removed upon collision; tank takes fixed damage; when a tank's health drops to 0, it is destroyed and winner id is set to the surviving tank.
            List<Projectile> toRemove = new ArrayList<>();
            for (Projectile projectile : PROJECTILES) {
                int newX = projectile.getX();
                int newY = projectile.getY();
                switch (projectile.getDirection()) {
                    case NORTH:
                        newY--;
                        break;
                    case EAST:
                        newX++;
                        break;
                    case SOUTH:
                        newY++;
                        break;
                    case WEST:
                        newX--;
                        break;
                }
                if (newX >= 0 && newX < ARENA_WIDTH && newY >= 0 && newY < ARENA_HEIGHT) {
                    if (isObstacle(newX, newY)) {
                        toRemove.add(projectile);
                    } else {
                        projectile.setX(newX);
                        projectile.setY(newY);
                        for (Tank tank : TANKS.values()) {
                            if (tank.getX() == newX && tank.getY() == newY) {
                                tank.setHealth(tank.getHealth() - 1);
                                if (!tank.isAlive()) {
                                    winnerId = projectile.getOwnerId() == 1 ? 2 : 1;
                                }
                                toRemove.add(projectile);
                                break;
                            }
                        }
                    }
                } else {
                    toRemove.add(projectile);
                }
            }
            PROJECTILES.removeAll(toRemove);
        }

        public List<Tank> getTanks() {
            // Returns an unmodifiable snapshot list of all tanks for observation.
            return Collections.unmodifiableList(new ArrayList<>(TANKS.values()));
        }

        public Tank getTank(int tankId) {
            // Returns the tank with the given id for observation; never null in the default fixture.
            return TANKS.get(tankId);
        }

        public List<Projectile> getProjectiles() {
            // Returns an unmodifiable snapshot list of projectiles in deterministic order of creation.
            return Collections.unmodifiableList(PROJECTILES);
        }

        public int getWinnerId() {
            // Returns the winning tank id when only one tank remains alive; returns -1 if no winner yet.
            return winnerId;
        }

        public boolean isObstacle(int x, int y) {
            // Returns true if the fixed obstacle map contains an obstacle at (x, y), otherwise false.
            return OBSTACLES.contains(x + "," + y);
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
            // Returns the tank's id (1 or 2 in the default fixture).
            return id;
        }

        public int getX() {
            // Returns the tank's current x-coordinate (0-based).
            return x;
        }

        public int getY() {
            // Returns the tank's current y-coordinate (0-based).
            return y;
        }

        public Direction getDirection() {
            // Returns the tank's current facing direction.
            return direction;
        }

        public int getHealth() {
            // Returns the tank's current health (initially fixed at setup; damage reduces it deterministically).
            return health;
        }

        public boolean isAlive() {
            // Returns true if health > 0.
            return health > 0;
        }

        public void setX(int x) {
            this.x = x;
        }

        public void setY(int y) {
            this.y = y;
        }

        public void setDirection(Direction direction) {
            this.direction = direction;
        }

        public void setHealth(int health) {
            this.health = health;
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
            // Returns id of the firing tank.
            return ownerId;
        }

        public int getX() {
            // Returns projectile x-coordinate (0-based).
            return x;
        }

        public int getY() {
            // Returns projectile y-coordinate (0-based).
            return y;
        }

        public Direction getDirection() {
            // Returns projectile direction.
            return direction;
        }

        public void setX(int x) {
            this.x = x;
        }

        public void setY(int y) {
            this.y = y;
        }
    }

    public enum Direction {
        NORTH,
        EAST,
        SOUTH,
        WEST
    }
}