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
        private static final Map<Integer, Point> OBSTACLES = Map.of(
                1, new Point(1, 2),
                2, new Point(3, 3),
                3, new Point(0, 5)
        );
        private List<Tank> tanks;
        private List<Projectile> projectiles;
        private int winnerId;
        private long seed; // Seed for deterministic reset; currently unused but stored for potential future use

        public Arena() {
            reset();
        }

        public void reset() {
            resetWithSeed(0L);
        }

        public void resetWithSeed(long seed) {
            this.seed = seed;
            winnerId = -1;
            tanks = new ArrayList<>();
            tanks.add(new Tank(1, new Point(1, 1), Direction.EAST, 2));
            tanks.add(new Tank(2, new Point(5, 1), Direction.WEST, 2));
            projectiles = new ArrayList<>();
        }

        public void turnLeft(int tankId) {
            Tank tank = findTankById(tankId);
            if (tank != null) {
                tank.setDirection(Direction.values()[(tank.getDirection().ordinal() + 3) % 4]);
            }
        }

        public void turnRight(int tankId) {
            Tank tank = findTankById(tankId);
            if (tank != null) {
                tank.setDirection(Direction.values()[(tank.getDirection().ordinal() + 1) % 4]);
            }
        }

        public void moveForward(int tankId) {
            Tank tank = findTankById(tankId);
            if (tank == null) return;

            Point nextPosition = calculateNextPosition(tank.getX(), tank.getY(), tank.getDirection());
            if (isValidPosition(nextPosition)) {
                tank.setPosition(nextPosition);
            }
        }

        public void fire(int tankId) {
            Tank tank = findTankById(tankId);
            if (tank == null) return;

            Point nextPosition = calculateNextPosition(tank.getX(), tank.getY(), tank.getDirection());
            if (isValidPosition(nextPosition)) {
                projectiles.add(new Projectile(tankId, nextPosition, tank.getDirection()));
            }
        }

        public void tick() {
            for (int i = 0; i < projectiles.size(); i++) {
                Projectile projectile = projectiles.get(i);
                Point nextPosition = calculateNextPosition(projectile.getX(), projectile.getY(), projectile.getDirection());

                if (isObstacle(nextPosition.getX(), nextPosition.getY())) {
                    projectiles.remove(i);
                    i--;
                    continue;
                }

                Tank targetTank = findTankAtPosition(nextPosition);
                if (targetTank != null) {
                    targetTank.takeDamage();
                    if (!targetTank.isAlive()) {
                        winnerId = projectile.getOwnerId() == 1 ? 2 : 1;
                    }
                    projectiles.remove(i);
                    i--;
                    continue;
                }

                if (isValidPosition(nextPosition)) {
                    projectile.setPosition(nextPosition);
                } else {
                    projectiles.remove(i);
                    i--;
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
            return OBSTACLES.containsValue(new Point(x, y));
        }

        private Tank findTankById(int tankId) {
            for (Tank tank : tanks) {
                if (tank.getId() == tankId) {
                    return tank;
                }
            }
            return null;
        }

        private Tank findTankAtPosition(Point position) {
            for (Tank tank : tanks) {
                if (tank.getX() == position.getX() && tank.getY() == position.getY()) {
                    return tank;
                }
            }
            return null;
        }

        private Point calculateNextPosition(int x, int y, Direction direction) {
            switch (direction) {
                case NORTH:
                    return new Point(x, y - 1);
                case EAST:
                    return new Point(x + 1, y);
                case SOUTH:
                    return new Point(x, y + 1);
                case WEST:
                    return new Point(x - 1, y);
                default:
                    throw new IllegalStateException("Invalid direction");
            }
        }

        private boolean isValidPosition(Point point) {
            return point.getX() >= 0 && point.getX() < ARENA_WIDTH &&
                   point.getY() >= 0 && point.getY() < ARENA_HEIGHT &&
                   !isObstacle(point.getX(), point.getY());
        }
    }

    public static class Tank {
        private final int id;
        private Point position;
        private Direction direction;
        private int health;

        public Tank(int id, Point position, Direction direction, int health) {
            this.id = id;
            this.position = position;
            this.direction = direction;
            this.health = health;
        }

        public int getId() {
            return id;
        }

        public int getX() {
            return position.getX();
        }

        public int getY() {
            return position.getY();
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

        public void setPosition(Point position) {
            this.position = position;
        }

        public void takeDamage() {
            health -= 1;
        }
    }

    public static class Projectile {
        private final int ownerId;
        private Point position;
        private final Direction direction;

        public Projectile(int ownerId, Point position, Direction direction) {
            this.ownerId = ownerId;
            this.position = position;
            this.direction = direction;
        }

        public int getOwnerId() {
            return ownerId;
        }

        public int getX() {
            return position.getX();
        }

        public int getY() {
            return position.getY();
        }

        public Direction getDirection() {
            return direction;
        }

        public void setPosition(Point position) {
            this.position = position;
        }
    }

    public static enum Direction {
        NORTH, EAST, SOUTH, WEST
    }

    private static class Point {
        private final int x;
        private final int y;

        public Point(int x, int y) {
            this.x = x;
            this.y = y;
        }

        public int getX() {
            return x;
        }

        public int getY() {
            return y;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof Point)) return false;
            Point point = (Point) o;
            return x == point.x && y == point.y;
        }

        @Override
        public int hashCode() {
            return 31 * x + y;
        }
    }
}