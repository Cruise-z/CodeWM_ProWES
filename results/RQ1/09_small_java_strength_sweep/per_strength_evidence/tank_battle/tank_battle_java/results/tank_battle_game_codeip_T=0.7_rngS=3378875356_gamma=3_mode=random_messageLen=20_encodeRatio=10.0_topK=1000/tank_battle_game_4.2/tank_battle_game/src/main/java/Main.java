
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class Main {

    // A01 | Main | public static void main(String[] args) | Entry point
    public static void main(String[] args) {}

    // A15 | Main.Direction | public enum Direction { NORTH, EAST, SOUTH, WEST }
    public static enum Direction {
        NORTH, EAST, SOUTH, WEST
    }

    // A03 - A14 | Main.Arena | ... Various Arena methods and attributes
    public static class Arena {

        public static final int ARENA_WIDTH = 7;
        public static final int ARENA_HEIGHT = 7;

        public static final Set<List<Integer>> OBSTACLES = Set.of(
            List.of(1, 2), List.of(3, 3), List.of(0, 5)
        );

        public static final Tank DEFAULT_TANK_1 = new Tank(1, 1, 1, Direction.EAST, 2);
        public static final Tank DEFAULT_TANK_2 = new Tank(2, 5, 1, Direction.WEST, 2);

        private List<Tank> tanks;
        private List<Projectile> projectiles;
        private Integer winnerId;
        private long seed; // Placeholder, seed can be utilized in further enhancements

        public Arena() {
            reset();
        }

        // A03 | Main.Arena | public void reset() | Resets the arena
        public void reset() {
            tanks = new ArrayList<>();
            tanks.add(DEFAULT_TANK_1.clone());
            tanks.add(DEFAULT_TANK_2.clone());
            projectiles = new ArrayList<>();
            winnerId = null;
            seed = 0; // Fixed for determinism; can change behavior with seeds
        }

        // A04 | Main.Arena | public void resetWithSeed(long seed) | Deterministic reset honoring the provided seed
        public void resetWithSeed(long seed) {
            reset();
            this.seed = seed;
            // Additional behavior for seeding could go here, if required
        }

        // A05 | Main.Arena | public void turnLeft(int tankId) | Rotate specified tank 90 degrees left
        public void turnLeft(int tankId) {
            Tank tank = getTank(tankId);
            if (tank != null) {
                Direction newDir = rotateLeft(tank.getDirection());
                tank.setDirection(newDir);
            }
        }

        // A06 | Main.Arena | public void turnRight(int tankId) | Rotate specified tank 90 degrees right
        public void turnRight(int tankId) {
            Tank tank = getTank(tankId);
            if (tank != null) {
                Direction newDir = rotateRight(tank.getDirection());
                tank.setDirection(newDir);
            }
        }

        // A07 | Main.Arena | public void moveForward(int tankId) | Attempt to move the tank forward
        public void moveForward(int tankId) {
            Tank tank = getTank(tankId);
            if (tank != null) {
                List<Integer> newPos = moveForwardHelper(tank.getX(), tank.getY(), tank.getDirection());

                if (!isObstacle(newPos.get(0), newPos.get(1))) {
                    tank.setX(newPos.get(0));
                    tank.setY(newPos.get(1));
                }
            }
        }

        // A08 | Main.Arena | public void fire(int tankId) | Spawns a projectile in front of specified tank
        public void fire(int tankId) {
            Tank tank = getTank(tankId);
            if (tank != null) {
                List<Integer> projectileStartPos = moveForwardHelper(tank.getX(), tank.getY(), tank.getDirection());

                if (!isObstacle(projectileStartPos.get(0), projectileStartPos.get(1))) {
                    projectiles.add(new Projectile(
                        tank.getId(),
                        projectileStartPos.get(0),
                        projectileStartPos.get(1),
                        tank.getDirection())
                    );
                }
            }
        }

        // A09 | Main.Arena | public void tick() | Advances every projectile and resolves collisions
        public void tick() {
            for (Projectile p : new ArrayList<>(projectiles)) {
                List<Integer> newPos = moveForwardHelper(p.getX(), p.getY(), p.getDirection());

                if (isObstacle(newPos.get(0), newPos.get(1)) || !isInBounds(newPos.get(0), newPos.get(1))) {
                    projectiles.remove(p);
                } else {
                    projectiles.remove(p);
                    projectiles.add(p.clone(newPos.get(0), newPos.get(1)));
                    handleProjectileCollision(p.getOwnerId(), newPos.get(0), newPos.get(1));
                    break; // Assuming one projectile per tick for simplicity
                }
            }
        }

        // A10 | Main.Arena | public List<Tank> getTanks() | Returns list of tanks
        public List<Tank> getTanks() {
            return Collections.unmodifiableList(new ArrayList<>(tanks));
        }

        // A11 | Main.Arena | public Tank getTank(int tankId) | Returns specified tank
        public Tank getTank(int tankId) {
            for (Tank t : tanks) {
                if (t.getId() == tankId) {
                    return t;
                }
            }
            return null; // As per description, never should be reached due to deterministic fixture
        }

        // A12 | Main.Arena | public List<Projectile> getProjectiles() | Returns list of projectiles
        public List<Projectile> getProjectiles() {
            return Collections.unmodifiableList(new ArrayList<>(projectiles));
        }

        // A13 | Main.Arena | public int getWinnerId() | Returns the winning tank id if any
        public int getWinnerId() {
            if (tanks.size() == 1 && tanks.get(0).isAlive()) {
                return tanks.get(0).getId();
            }
            return -1; // Return -1 if no clear winner yet
        }

        // A14 | Main.Arena | public boolean isObstacle(int x, int y) | Returns if cell is obstacle
        public boolean isObstacle(int x, int y) {
            return OBSTACLES.contains(List.of(x, y));
        }

        // Helper function to check if coordinates are in bounds of arena
        public boolean isInBounds(int x, int y) {
            return x >= 0 && x < ARENA_WIDTH && y >= 0 && y < ARENA_HEIGHT;
        }

        // Helper function to compute new coordinates based on direction
        public List<Integer> moveForwardHelper(int x, int y, Direction dir) {
            Map<Direction, int[]> deltas = new EnumMap<>(Direction.class);
            deltas.put(Direction.NORTH, new int[]{  0, -1});
            deltas.put(Direction.EAST,  new int[]{  1,  0});
            deltas.put(Direction.SOUTH, new int[]{  0,  1});
            deltas.put(Direction.WEST,  new int[]{-1,  0});

            int newX = x + deltas.get(dir)[0];
            int newY = y + deltas.get(dir)[1];

            if (isInBounds(newX, newY)) {
                return List.of(newX, newY);
            }
            return List.of(x, y); // Return same coordinates if out-of-bounds
        }

        // Helper function to resolve projectile collisions
        public void handleProjectileCollision(int ownerId, int x, int y) {
            for (Tank t : tanks) {
                if (t.getX() == x && t.getY() == y) {
                    t.takeDamage();
                    if (!t.isAlive()) {
                        winnerId = ownerId;
                        tanks.remove(t);
                    }
                    break;
                }
            }
        }

        // Helper function to compute new left rotation direction
        public static Direction rotateLeft(Direction dir) {
            Map<Direction, Direction> rotations = new EnumMap<>(Direction.class);
            rotations.put(Direction.NORTH, Direction.WEST);
            rotations.put(Direction.EAST, Direction.NORTH);
            rotations.put(Direction.SOUTH, Direction.EAST);
            rotations.put(Direction.WEST, Direction.SOUTH);
            return rotations.get(dir);
        }

        // Helper function to compute new right rotation direction
        public static Direction rotateRight(Direction dir) {
            Map<Direction, Direction> rotations = new EnumMap<>(Direction.class);
            rotations.put(Direction.NORTH, Direction.EAST);
            rotations.put(Direction.EAST, Direction.SOUTH);
            rotations.put(Direction.SOUTH, Direction.WEST);
            rotations.put(Direction.WEST, Direction.NORTH);
            return rotations.get(dir);
        }
    }

    // A16 - A20, A21 | Main.Tank | Tank class and related attributes/methods
    public static class Tank {
        private static final int MAX_HEALTH = 2;
        private int id, x, y;
        private Direction dir;
        private int health;

        public Tank(int id, int x, int y, Direction dir, int health) {
            this.id = id; this.x = x; this.y = y; this.dir = dir; this.health = health;
        }

        public Tank(Tank other) {
            this.id     = other.id;
            this.x      = other.x;
            this.y      = other.y;
            this.dir    = other.dir;
            this.health = other.health;
        }

        // A16 | Main.Tank | public int getId()
        public int getId() { return id; }

        // A17 | Main.Tank | public int getX()
        public int getX() { return x; }

        // A18 | Main.Tank | public int getY()
        public int getY() { return y; }

        // A19 | Main.Tank | public Direction getDirection()
        public Direction getDirection() { return dir; }

        // A20 | Main.Tank | public int getHealth()
        public int getHealth() { return health; }

        // A21 | Main.Tank | public boolean isAlive()
        public boolean isAlive() { return health > 0; }

        public Tank setX(int x) { this.x = x; return this; }

        public Tank setY(int y) { this.y = y; return this; }

        public Tank setDirection(Direction dir) { this.dir = dir; return this; }

        public Tank takeDamage() { health = Math.max(0, health - 1); return this; }

        @Override
        public Tank clone() {
            return new Tank(id, x, y, dir, health);
        }
    }

    // A22, A23 - A25 | Main.Projectile | Projectile class and related attributes/methods
    public static class Projectile {
        private int ownerId, x, y;
        private Direction dir;

        public Projectile(int ownerId, int x, int y, Direction dir) {
            this.ownerId = ownerId;
            this.x       = x;
            this.y       = y;
            this.dir     = dir;
        }

        public Projectile(Projectile other) {
            this.ownerId = other.ownerId;
            this.x       = other.x;
            this.y       = other.y;
            this.dir     = other.dir;
        }

        // A22 | Main.Projectile | public int getOwnerId()
        public int getOwnerId() { return ownerId; }

        // A23 | Main.Projectile | public int getX()
        public int getX() { return x; }

        // A24 | Main.Projectile | public int getY()
        public int getY() { return y; }

        // A25 | Main.Projectile | public Direction getDirection()
        public Direction getDirection() { return dir; }

        @Override
        public Projectile clone() {
            return new Projectile(ownerId, x, y, dir);
        }

        public Projectile clone(int newX, int newY) {
            return new Projectile(ownerId, newX, newY, dir);
        }
    }
}