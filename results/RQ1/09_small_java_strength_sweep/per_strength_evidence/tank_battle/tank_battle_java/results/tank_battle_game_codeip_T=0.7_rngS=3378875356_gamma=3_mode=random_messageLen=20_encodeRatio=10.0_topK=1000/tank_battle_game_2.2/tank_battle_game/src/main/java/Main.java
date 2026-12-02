
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class Main {

    public static void main(String[] args) {}

    public static class Arena {
        private static final int ARENA_WIDTH = 7;
        private static final int ARENA_HEIGHT = 7;
        private static final Set<Point> OBSTACLES = Set.of(new Point(1, 2), new Point(3, 3), new Point(0, 5));
        private static final Map<Integer, Tank> tanks;
        private static final List<Projectile> projectiles;
        private static final Map<Direction, Direction> turnLeftMap;
        private static final Map<Direction, Direction> turnRightMap;
        private int winnerId;

        static {
            tanks = new EnumMap<>(Map.of(1, new Tank(1, new Point(1, 1), Direction.EAST),
                                         2, new Tank(2, new Point(5, 1), Direction.WEST)));

            projectiles = new ArrayList<>();
            turnLeftMap = Map.of(Direction.NORTH, Direction.WEST, Direction.EAST, Direction.NORTH,
                                 Direction.SOUTH, Direction.EAST, Direction.WEST, Direction.SOUTH);
            turnRightMap = Map.of(Direction.NORTH, Direction.EAST, Direction.EAST, Direction.SOUTH,
                                  Direction.SOUTH, Direction.WEST, Direction.WEST, Direction.NORTH);
        }

        public Arena() {
            reset();
        }

        public void reset() {
            resetWithSeed(0L);
        }

        public void resetWithSeed(long seed) {
            // This method is intended for future extension with seeded randomness
            for (Tank tank : tanks.values()) {
                tank.setPosition(new Point(tank.getId() == 1 ? 1 : 5, 1));
                tank.setDirection(tank.getId() == 1 ? Direction.EAST : Direction.WEST);
                tank.setHealth(2);
            }
            projectiles.clear();
            winnerId = -1;
        }

        public void turnLeft(int tankId) {
            Tank tank = tanks.get(tankId);
            if (tank != null) {
                tank.setDirection(turnLeftMap.get(tank.getDirection()));
            }
        }

        public void turnRight(int tankId) {
            Tank tank = tanks.get(tankId);
            if (tank != null) {
                tank.setDirection(turnRightMap.get(tank.getDirection()));
            }
        }

        public void moveForward(int tankId) {
            Tank tank = tanks.get(tankId);
            if (tank != null) {
                Point newPosition = getNextPosition(tank.getPosition(), tank.getDirection());
                if (!isObstacle(newPosition.getX(), newPosition.getY()) && isInBounds(newPosition)) {
                    tank.setPosition(newPosition);
                }
            }
        }

        public void fire(int tankId) {
            Tank tank = tanks.get(tankId);
            if (tank != null) {
                Point projectilePosition = getNextPosition(tank.getPosition(), tank.getDirection());
                if (!isObstacle(projectilePosition.getX(), projectilePosition.getY()) && isInBounds(projectilePosition)) {
                    projectiles.add(new Projectile(tankId, projectilePosition, tank.getDirection()));
                }
            }
        }

        public void tick() {
            for (Projectile projectile : new ArrayList<>(projectiles)) {
                Point newPosition = getNextPosition(projectile.getPosition(), projectile.getDirection());
                if (isObstacle(newPosition.getX(), newPosition.getY()) || !isInBounds(newPosition)) {
                    projectiles.remove(projectile);
                } else {
                    projectile.setPosition(newPosition);
                    for (Tank tank : tanks.values()) {
                        if (tank.getPosition().equals(newPosition) && tank.getId() != projectile.getOwnerId()) {
                            tank.setHealth(tank.getHealth() - 1);
                            if (tank.getHealth() <= 0) {
                                winnerId = projectile.getOwnerId();
                                return;
                            }
                            projectiles.remove(projectile);
                            break;
                        }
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
            return OBSTACLES.contains(new Point(x, y));
        }

        private Point getNextPosition(Point position, Direction direction) {
            switch (direction) {
                case NORTH:
                    return new Point(position.getX(), position.getY() - 1);
                case EAST:
                    return new Point(position.getX() + 1, position.getY());
                case SOUTH:
                    return new Point(position.getX(), position.getY() + 1);
                case WEST:
                    return new Point(position.getX() - 1, position.getY());
                default:
                    throw new IllegalStateException("Invalid direction");
            }
        }

        private boolean isInBounds(Point position) {
            return position.getX() >= 0 && position.getX() < ARENA_WIDTH &&
                   position.getY() >= 0 && position.getY() < ARENA_HEIGHT;
        }
    }

    public static class Tank {
        private final int id;
        private Point position;
        private Direction direction;
        private int health;

        public Tank(int id, Point position, Direction direction) {
            this.id = id;
            this.position = position;
            this.direction = direction;
            this.health = 2;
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

        public void setPosition(Point position) {
            this.position = position;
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

    public static class Point {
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
            if (o == null || getClass() != o.getClass()) return false;
            Point point = (Point) o;
            return x == point.x && y == point.y;
        }

        @Override
        public int hashCode() {
            return 31 * x + y;
        }
    }

    public static enum Direction {
        NORTH, EAST, SOUTH, WEST
    }
}