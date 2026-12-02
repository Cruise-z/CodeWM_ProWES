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
        private static final int[] TANK1_DEFAULT_POSITION = {1, 1};
        private static final int[] TANK2_DEFAULT_POSITION = {5, 1};
        private static final Direction TANK1_DEFAULT_DIRECTION = Direction.EAST;
        private static final Direction TANK2_DEFAULT_DIRECTION = Direction.WEST;
        private static final int TANK_INITIAL_HEALTH = 2;
        private static final int PROJECTILE_DAMAGE = 1;
        private static final Map<Integer, int[]> OBSTACLE_POSITIONS = Map.of(
            1, new int[]{1, 2},
            2, new int[]{3, 3},
            3, new int[]{0, 5}
        );
        
        private List<Tank> tanks;
        private List<Projectile> projectiles;
        private int winnerId;

        public Arena() {
            reset();
        }

        public void reset() {
            tanks = new ArrayList<>();
            tanks.add(new Tank(1, TANK1_DEFAULT_POSITION[0], TANK1_DEFAULT_POSITION[1], TANK1_DEFAULT_DIRECTION, TANK_INITIAL_HEALTH));
            tanks.add(new Tank(2, TANK2_DEFAULT_POSITION[0], TANK2_DEFAULT_POSITION[1], TANK2_DEFAULT_DIRECTION, TANK_INITIAL_HEALTH));
            projectiles = new ArrayList<>();
            winnerId = -1;
        }

        public void resetWithSeed(long seed) {
            // Seed is not used in this fixed fixture, but stored for future use.
            reset();
        }

        public void turnLeft(int tankId) {
            Tank tank = getTank(tankId);
            tank.setDirection(turnDirectionLeft(tank.getDirection()));
        }

        public void turnRight(int tankId) {
            Tank tank = getTank(tankId);
            tank.setDirection(turnDirectionRight(tank.getDirection()));
        }

        public void moveForward(int tankId) {
            Tank tank = getTank(tankId);
            int[] newPosition = calculateNewPosition(tank.getX(), tank.getY(), tank.getDirection());
            if (!isObstacle(newPosition[0], newPosition[1]) && isValidPosition(newPosition[0], newPosition[1])) {
                tank.setPosition(newPosition[0], newPosition[1]);
            }
        }

        public void fire(int tankId) {
            Tank tank = getTank(tankId);
            int[] newPosition = calculateNewPosition(tank.getX(), tank.getY(), tank.getDirection());
            if (!isObstacle(newPosition[0], newPosition[1]) && isValidPosition(newPosition[0], newPosition[1])) {
                projectiles.add(new Projectile(tank.getId(), newPosition[0], newPosition[1], tank.getDirection()));
            }
        }

        public void tick() {
            List<Projectile> projectilesToRemove = new ArrayList<>();
            for (Projectile projectile : projectiles) {
                int[] newPosition = calculateNewPosition(projectile.getX(), projectile.getY(), projectile.getDirection());
                if (isObstacle(newPosition[0], newPosition[1]) || !isValidPosition(newPosition[0], newPosition[1])) {
                    projectilesToRemove.add(projectile);
                } else {
                    projectile.setPosition(newPosition[0], newPosition[1]);
                    for (Tank tank : tanks) {
                        if (tank.isAlive() && tank.getX() == newPosition[0] && tank.getY() == newPosition[1]) {
                            projectilesToRemove.add(projectile);
                            tank.takeDamage(PROJECTILE_DAMAGE);
                            if (!tank.isAlive()) {
                                setWinner();
                            }
                            break;
                        }
                    }
                }
            }
            projectiles.removeAll(projectilesToRemove);
        }

        public List<Tank> getTanks() {
            return Collections.unmodifiableList(tanks);
        }

        public Tank getTank(int tankId) {
            for (Tank tank : tanks) {
                if (tank.getId() == tankId) {
                    return tank;
                }
            }
            throw new IllegalArgumentException("Tank with id " + tankId + " not found.");
        }

        public List<Projectile> getProjectiles() {
            return Collections.unmodifiableList(projectiles);
        }

        public int getWinnerId() {
            return winnerId;
        }

        public boolean isObstacle(int x, int y) {
            return OBSTACLE_POSITIONS.values().stream()
                    .anyMatch(pos -> pos[0] == x && pos[1] == y);
        }

        private Direction turnDirectionLeft(Direction current) {
            switch (current) {
                case NORTH:
                    return Direction.WEST;
                case EAST:
                    return Direction.NORTH;
                case SOUTH:
                    return Direction.EAST;
                case WEST:
                    return Direction.SOUTH;
                default:
                    throw new IllegalStateException("Unknown direction: " + current);
            }
        }

        private Direction turnDirectionRight(Direction current) {
            switch (current) {
                case NORTH:
                    return Direction.EAST;
                case EAST:
                    return Direction.SOUTH;
                case SOUTH:
                    return Direction.WEST;
                case WEST:
                    return Direction.NORTH;
                default:
                    throw new IllegalStateException("Unknown direction: " + current);
            }
        }

        private int[] calculateNewPosition(int x, int y, Direction direction) {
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
                    throw new IllegalStateException("Unknown direction: " + direction);
            }
        }

        private boolean isValidPosition(int x, int y) {
            return x >= 0 && x < ARENA_WIDTH && y >= 0 && y < ARENA_HEIGHT;
        }

        private void setWinner() {
            if (tanks.stream().filter(Tank::isAlive).count() == 1) {
                winnerId = tanks.stream()
                        .filter(Tank::isAlive)
                        .findFirst()
                        .map(Tank::getId)
                        .orElse(-1);
            }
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