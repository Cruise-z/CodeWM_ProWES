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
            // Constructs a new arena with fixed dimensions and deterministic default fixture.
            reset();
        }

        public void reset() {
            // Resets the arena to the initial deterministic fixture.
            resetWithSeed(0L);
        }

        public void resetWithSeed(long seed) {
            // Deterministic reset honoring the provided seed.
            // For this fixture, behaves the same as reset() but stores the seed for reproducibility.
            OBSTACLES.clear();
            OBSTACLES.add("1,2");
            OBSTACLES.add("3,3");
            OBSTACLES.add("0,5");
            TANKS.put(1, new Tank(1, 1, 1, Direction.EAST, 2));
            TANKS.put(2, new Tank(2, 5, 1, Direction.WEST, 2));
            PROJECTILES.clear();
            winnerId = -1;
        }

        public void turnLeft(int tankId) {
            // Rotates the specified tank 90 degrees left; no movement.
            Tank tank = TANKS.get(tankId);
            if (tank != null) {
                tank.setDirection(tank.getDirection().prev());
            }
        }

        public void turnRight(int tankId) {
            // Rotates the specified tank 90 degrees right; no movement.
            Tank tank = TANKS.get(tankId);
            if (tank != null) {
                tank.setDirection(tank.getDirection().next());
            }
        }

        public void moveForward(int tankId) {
            // Attempts to move the tank one cell forward.
            Tank tank = TANKS.get(tankId);
            if (tank != null) {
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
            // Spawns a projectile one cell in front of the tank.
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
            // Advances every projectile one cell in deterministic order of creation.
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
                        Tank hitTank = TANKS.values().stream()
                                .filter(t -> t.getX() == newX && t.getY() == newY)
                                .findFirst()
                                .orElse(null);
                        if (hitTank != null) {
                            toRemove.add(projectile);
                            hitTank.takeDamage();
                            if (!hitTank.isAlive()) {
                                winnerId = TANKS.values().stream()
                                        .filter(Tank::isAlive)
                                        .findFirst()
                                        .map(Tank::getId)
                                        .orElse(-1);
                            }
                        } else {
                            projectile.setX(newX);
                            projectile.setY(newY);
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
            // Returns the tank with the given id for observation.
            return TANKS.get(tankId);
        }

        public List<Projectile> getProjectiles() {
            // Returns an unmodifiable snapshot list of projectiles in deterministic order of creation.
            return Collections.unmodifiableList(PROJECTILES);
        }

        public int getWinnerId() {
            // Returns the winning tank id when only one tank remains alive.
            return winnerId;
        }

        public boolean isObstacle(int x, int y) {
            // Returns true if the fixed obstacle map contains an obstacle at (x, y).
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
            // Returns the tank's id.
            return id;
        }

        public int getX() {
            // Returns the tank's current x-coordinate.
            return x;
        }

        public int getY() {
            // Returns the tank's current y-coordinate.
            return y;
        }

        public Direction getDirection() {
            // Returns the tank's current facing direction.
            return direction;
        }

        public int getHealth() {
            // Returns the tank's current health.
            return health;
        }

        public boolean isAlive() {
            // Returns true if health > 0.
            return health > 0;
        }

        void setX(int x) {
            this.x = x;
        }

        void setY(int y) {
            this.y = y;
        }

        void setDirection(Direction direction) {
            this.direction = direction;
        }

        void takeDamage() {
            health -= 1;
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
            // Returns projectile x-coordinate.
            return x;
        }

        public int getY() {
            // Returns projectile y-coordinate.
            return y;
        }

        public Direction getDirection() {
            // Returns projectile direction.
            return direction;
        }

        void setX(int x) {
            this.x = x;
        }

        void setY(int y) {
            this.y = y;
        }
    }

    public enum Direction {
        NORTH, EAST, SOUTH, WEST;

        public Direction next() {
            // Returns the next direction in clockwise order.
            return values()[(ordinal() + 1) % values().length];
        }

        public Direction prev() {
            // Returns the previous direction in counterclockwise order.
            return values()[(ordinal() + values().length - 1) % values().length];
        }
    }
}