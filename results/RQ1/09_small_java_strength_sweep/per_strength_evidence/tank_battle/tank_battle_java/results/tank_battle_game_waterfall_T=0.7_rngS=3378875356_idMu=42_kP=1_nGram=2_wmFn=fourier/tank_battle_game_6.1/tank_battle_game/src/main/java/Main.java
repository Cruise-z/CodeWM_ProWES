import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public class Main {

    public static void main(String[] args) {
        // Constructs a new Arena and returns immediately without I/O or external effects.
        new Arena();
    }

    public static class Arena {
        private static final int ARENA_WIDTH = 7;
        private static final int ARENA_HEIGHT = 7;
        private static final int DEFAULT_HEALTH = 2;
        private static final Map<String, Boolean> OBSTACLE_MAP = new EnumMap<>(Direction.class);

        static {
            OBSTACLE_MAP.put("1,2", true);
            OBSTACLE_MAP.put("3,3", true);
            OBSTACLE_MAP.put("0,5", true);
        }

        private List<Tank> tanks;
        private List<Projectile> projectiles;
        private int winnerId;
        private long seed; // Seed for deterministic randomness, if needed

        public Arena() {
            reset();
        }

        public void reset() {
            tanks = new ArrayList<>();
            tanks.add(new Tank(1, 1, 1, Direction.EAST, DEFAULT_HEALTH));
            tanks.add(new Tank(2, 5, 1, Direction.WEST, DEFAULT_HEALTH));

            projectiles = new ArrayList<>();
            winnerId = -1;
        }

        public void resetWithSeed(long seed) {
            this.seed = seed;
            reset();
        }

        public void turnLeft(int tankId) {
            Tank tank = findTankById(tankId);
            if (tank != null) {
                Direction newDirection = rotateLeft(tank.getDirection());
                tank.setDirection(newDirection);
            }
        }

        public void turnRight(int tankId) {
            Tank tank = findTankById(tankId);
            if (tank != null) {
                Direction newDirection = rotateRight(tank.getDirection());
                tank.setDirection(newDirection);
            }
        }

        public void moveForward(int tankId) {
            Tank tank = findTankById(tankId);
            if (tank != null && canMove(tank.getX(), tank.getY(), tank.getDirection())) {
                int[] newPosition = getNextPosition(tank.getX(), tank.getY(), tank.getDirection());
                tank.setPosition(newPosition[0], newPosition[1]);
            }
        }

        public void fire(int tankId) {
            Tank tank = findTankById(tankId);
            if (tank != null) {
                int[] projectilePosition = getNextPosition(tank.getX(), tank.getY(), tank.getDirection());
                if (isValidPosition(projectilePosition[0], projectilePosition[1]) && !isObstacle(projectilePosition[0], projectilePosition[1])) {
                    Projectile projectile = new Projectile(tankId, projectilePosition[0], projectilePosition[1], tank.getDirection());
                    projectiles.add(projectile);
                }
            }
        }

        public void tick() {
            for (Projectile projectile : new ArrayList<>(projectiles)) {
                int[] newPosition = getNextPosition(projectile.getX(), projectile.getY(), projectile.getDirection());
                if (isValidPosition(newPosition[0], newPosition[1])) {
                    if (isObstacle(newPosition[0], newPosition[1])) {
                        projectiles.remove(projectile);
                    } else {
                        Tank targetTank = findTankAtPosition(newPosition[0], newPosition[1]);
                        if (targetTank != null) {
                            projectiles.remove(projectile);
                            targetTank.takeDamage(1);
                            if (!targetTank.isAlive()) {
                                winnerId = targetTank.getId() == 1 ? 2 : 1;
                                tanks.remove(targetTank);
                            }
                        } else {
                            projectile.setPosition(newPosition[0], newPosition[1]);
                        }
                    }
                } else {
                    projectiles.remove(projectile);
                }
            }
        }

        public List<Tank> getTanks() {
            return Collections.unmodifiableList(tanks);
        }

        public Tank getTank(int tankId) {
            return findTankById(tankId);
        }

        public List<Projectile> getProjectiles() {
            return Collections.unmodifiableList(projectiles);
        }

        public int getWinnerId() {
            return winnerId;
        }

        public boolean isObstacle(int x, int y) {
            return OBSTACLE_MAP.containsKey(x + "," + y);
        }

        private Tank findTankById(int tankId) {
            for (Tank tank : tanks) {
                if (tank.getId() == tankId) {
                    return tank;
                }
            }
            return null;
        }

        private Tank findTankAtPosition(int x, int y) {
            for (Tank tank : tanks) {
                if (tank.getX() == x && tank.getY() == y) {
                    return tank;
                }
            }
            return null;
        }

        private Direction rotateLeft(Direction direction) {
            switch (direction) {
                case NORTH: return Direction.WEST;
                case EAST: return Direction.NORTH;
                case SOUTH: return Direction.EAST;
                case WEST: return Direction.SOUTH;
                default: throw new IllegalArgumentException("Invalid direction");
            }
        }

        private Direction rotateRight(Direction direction) {
            switch (direction) {
                case NORTH: return Direction.EAST;
                case EAST: return Direction.SOUTH;
                case SOUTH: return Direction.WEST;
                case WEST: return Direction.NORTH;
                default: throw new IllegalArgumentException("Invalid direction");
            }
        }

        private int[] getNextPosition(int x, int y, Direction direction) {
            switch (direction) {
                case NORTH: return new int[]{x, y - 1};
                case EAST: return new int[]{x + 1, y};
                case SOUTH: return new int[]{x, y + 1};
                case WEST: return new int[]{x - 1, y};
                default: throw new IllegalArgumentException("Invalid direction");
            }
        }

        private boolean isValidPosition(int x, int y) {
            return x >= 0 && x < ARENA_WIDTH && y >= 0 && y < ARENA_HEIGHT;
        }

        private boolean canMove(int x, int y, Direction direction) {
            int[] newPosition = getNextPosition(x, y, direction);
            return isValidPosition(newPosition[0], newPosition[1]) && !isObstacle(newPosition[0], newPosition[1]);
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

        public void setDirection(Direction direction) {
            this.direction = direction;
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
        private Direction direction;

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
        NORTH, EAST, SOUTH, WEST
    }
}