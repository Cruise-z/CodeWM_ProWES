import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        // Entry point; constructs a fresh Arena and returns immediately without I/O or external effects.
        new Arena();
    }

    public static class Arena {
        private static final int WIDTH = 7;
        private static final int HEIGHT = 7;
        private static final Map<Integer, Tank> tanks;
        private static final List<Projectile> projectiles;
        private static final Map<Integer, Map<Integer, Boolean>> obstacles;
        private int winnerId;

        static {
            tanks = new EnumMap<>(Direction.class);
            tanks.put(1, new Tank(1, 1, 1, Direction.EAST, 2));
            tanks.put(2, new Tank(2, 5, 1, Direction.WEST, 2));
            obstacles = new EnumMap<>(Direction.class);
            obstacles.put(1, Map.of(2, true));
            obstacles.put(3, Map.of(3, true));
            obstacles.put(0, Map.of(5, true));
            projectiles = new ArrayList<>();
        }

        public Arena() {
            reset();
        }

        public void reset() {
            resetWithSeed(0L);
        }

        public void resetWithSeed(long seed) {
            // Reset to initial state with seed for reproducibility
            tanks.get(1).reset(1, 1, Direction.EAST, 2);
            tanks.get(2).reset(5, 1, Direction.WEST, 2);
            projectiles.clear();
            winnerId = -1;
        }

        public void turnLeft(int tankId) {
            Tank tank = tanks.get(tankId);
            if (tank != null) {
                Direction newDirection = rotateLeft(tank.getDirection());
                tank.setDirection(newDirection);
            }
        }

        public void turnRight(int tankId) {
            Tank tank = tanks.get(tankId);
            if (tank != null) {
                Direction newDirection = rotateRight(tank.getDirection());
                tank.setDirection(newDirection);
            }
        }

        public void moveForward(int tankId) {
            Tank tank = tanks.get(tankId);
            if (tank != null && canMove(tank)) {
                int[] newPosition = getNextPosition(tank.getX(), tank.getY(), tank.getDirection());
                tank.setPosition(newPosition[0], newPosition[1]);
            }
        }

        public void fire(int tankId) {
            Tank tank = tanks.get(tankId);
            if (tank != null) {
                int[] projectilePosition = getNextPosition(tank.getX(), tank.getY(), tank.getDirection());
                if (isValidPosition(projectilePosition[0], projectilePosition[1]) && !isObstacle(projectilePosition[0], projectilePosition[1])) {
                    projectiles.add(new Projectile(tankId, projectilePosition[0], projectilePosition[1], tank.getDirection()));
                }
            }
        }

        public void tick() {
            List<Projectile> toRemove = new ArrayList<>();
            for (Projectile projectile : projectiles) {
                int[] newPosition = getNextPosition(projectile.getX(), projectile.getY(), projectile.getDirection());
                if (!isValidPosition(newPosition[0], newPosition[1]) || isObstacle(newPosition[0], newPosition[1])) {
                    toRemove.add(projectile);
                } else {
                    projectile.setPosition(newPosition[0], newPosition[1]);
                    for (Tank tank : tanks.values()) {
                        if (tank.isAlive() && tank.getX() == newPosition[0] && tank.getY() == newPosition[1]) {
                            tank.takeDamage(1);
                            if (!tank.isAlive()) {
                                winnerId = tank.getId() == 1 ? 2 : 1;
                            }
                            toRemove.add(projectile);
                            break;
                        }
                    }
                }
            }
            projectiles.removeAll(toRemove);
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
            Map<Integer, Boolean> row = obstacles.get(x);
            return row != null && row.get(y) != null && row.get(y);
        }

        private boolean canMove(Tank tank) {
            int[] newPosition = getNextPosition(tank.getX(), tank.getY(), tank.getDirection());
            return isValidPosition(newPosition[0], newPosition[1]) && !isObstacle(newPosition[0], newPosition[1]);
        }

        private int[] getNextPosition(int x, int y, Direction direction) {
            switch (direction) {
                case NORTH:
                    return new int[]{x, y - 1};
                case EAST:
                    return new int[]{x + 1, y};
                case SOUTH:
                    return new int[]{x, y + 1};
                case WEST:
                    return new int[]{x - 1, y};
                default:
                    throw new IllegalArgumentException("Invalid direction");
            }
        }

        private boolean isValidPosition(int x, int y) {
            return x >= 0 && x < WIDTH && y >= 0 && y < HEIGHT;
        }

        private Direction rotateLeft(Direction direction) {
            switch (direction) {
                case NORTH:
                    return Direction.WEST;
                case EAST:
                    return Direction.NORTH;
                case SOUTH:
                    return Direction.EAST;
                case WEST:
                    return Direction.SOUTH;
                default:
                    throw new IllegalArgumentException("Invalid direction");
            }
        }

        private Direction rotateRight(Direction direction) {
            switch (direction) {
                case NORTH:
                    return Direction.EAST;
                case EAST:
                    return Direction.SOUTH;
                case SOUTH:
                    return Direction.WEST;
                case WEST:
                    return Direction.NORTH;
                default:
                    throw new IllegalArgumentException("Invalid direction");
            }
        }
    }

    public static class Tank {
        private int id;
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

        public void reset(int x, int y, Direction direction, int health) {
            this.x = x;
            this.y = y;
            this.direction = direction;
            this.health = health;
        }

        public void setPosition(int x, int y) {
            this.x = x;
            this.y = y;
        }

        public void setDirection(Direction direction) {
            this.direction = direction;
        }

        public void takeDamage(int damage) {
            this.health -= damage;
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

        public void setPosition(int x, int y) {
            this.x = x;
            this.y = y;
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
    }

    public enum Direction {
        NORTH, EAST, SOUTH, WEST
    }
}