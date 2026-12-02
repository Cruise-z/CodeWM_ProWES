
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
        private static final int WIDTH = 7;
        private static final int HEIGHT = 7;
        private static final Set<Point> OBSTACLES = Set.of(
            new Point(1, 2),
            new Point(3, 3),
            new Point(0, 5)
        );
        private static final Map<Integer, Tank> TANKS = new EnumMap<>(Direction.class);
        private static final List<Projectile> PROJECTILES = new ArrayList<>();
        private static int winnerId = -1;

        static {
            reset();
        }

        public Arena() {
            // Constructor intentionally left empty as reset is called in static block
        }

        public void reset() {
            TANKS.clear();
            PROJECTILES.clear();
            winnerId = -1;

            TANKS.put(1, new Tank(1, new Point(1, 1), Direction.EAST, 2));
            TANKS.put(2, new Tank(2, new Point(5, 1), Direction.WEST, 2));
        }

        public void resetWithSeed(long seed) {
            // For simplicity, seed is ignored as deterministic reset is the same
            reset();
        }

        public void turnLeft(int tankId) {
            Tank tank = TANKS.get(tankId);
            if (tank != null) {
                tank.setDirection(tank.getDirection().rotateLeft());
            }
        }

        public void turnRight(int tankId) {
            Tank tank = TANKS.get(tankId);
            if (tank != null) {
                tank.setDirection(tank.getDirection().rotateRight());
            }
        }

        public void moveForward(int tankId) {
            Tank tank = TANKS.get(tankId);
            if (tank != null) {
                Point newPosition = getNextPosition(tank.getX(), tank.getY(), tank.getDirection());
                if (!isObstacle(newPosition) && isValidPosition(newPosition)) {
                    tank.setPosition(newPosition);
                }
            }
        }

        public void fire(int tankId) {
            Tank tank = TANKS.get(tankId);
            if (tank != null) {
                Point projectilePosition = getNextPosition(tank.getX(), tank.getY(), tank.getDirection());
                if (!isObstacle(projectilePosition) && isValidPosition(projectilePosition)) {
                    PROJECTILES.add(new Projectile(tankId, projectilePosition, tank.getDirection()));
                }
            }
        }

        public void tick() {
            for (Projectile projectile : new ArrayList<>(PROJECTILES)) {
                Point newPosition = getNextPosition(projectile.getX(), projectile.getY(), projectile.getDirection());
                if (isObstacle(newPosition) || !isValidPosition(newPosition)) {
                    PROJECTILES.remove(projectile);
                    continue;
                }
                for (Tank tank : TANKS.values()) {
                    if (tank.isAlive() && tank.getId() != projectile.getOwnerId() && tank.getX() == newPosition.getX() && tank.getY() == newPosition.getY()) {
                        PROJECTILES.remove(projectile);
                        tank.takeDamage();
                        if (!tank.isAlive()) {
                            winnerId = getOpponentId(tank.getId());
                        }
                        return;
                    }
                }
                projectile.setPosition(newPosition);
            }
        }

        private Point getNextPosition(int x, int y, Direction direction) {
            switch (direction) {
                case NORTH:
                    return new Point(x, y - 1);
                case EAST:
                    return new Point(x + 1, y);
                case SOUTH:
                    return new Point(x, y + 1);
                default: // WEST
                    return new Point(x - 1, y);
            }
        }

        private int getOpponentId(int tankId) {
            for (int id : TANKS.keySet()) {
                if (id != tankId) {
                    return id;
                }
            }
            return -1; // This should never happen in the default fixture
        }

        private boolean isValidPosition(Point point) {
            return point.getX() >= 0 && point.getX() < WIDTH && point.getY() >= 0 && point.getY() < HEIGHT;
        }

        private boolean isObstacle(Point point) {
            return OBSTACLES.contains(point);
        }

        public List<Tank> getTanks() {
            return new ArrayList<>(Collections.unmodifiableCollection(TANKS.values()));
        }

        public Tank getTank(int tankId) {
            return TANKS.getOrDefault(tankId, null);
        }

        public List<Projectile> getProjectiles() {
            return Collections.unmodifiableList(PROJECTILES);
        }

        public int getWinnerId() {
            return winnerId;
        }

        public boolean isObstacle(int x, int y) {
            return isObstacle(new Point(x, y));
        }
    }

    public enum Direction {
        NORTH {
            @Override
            public Direction rotateLeft() {
                return WEST;
            }

            @Override
            public Direction rotateRight() {
                return EAST;
            }
        },
        EAST {
            @Override
            public Direction rotateLeft() {
                return NORTH;
            }

            @Override
            public Direction rotateRight() {
                return SOUTH;
            }
        },
        SOUTH {
            @Override
            public Direction rotateLeft() {
                return EAST;
            }

            @Override
            public Direction rotateRight() {
                return WEST;
            }
        },
        WEST {
            @Override
            public Direction rotateLeft() {
                return SOUTH;
            }

            @Override
            public Direction rotateRight() {
                return NORTH;
            }
        };

        public abstract Direction rotateLeft();
        public abstract Direction rotateRight();
    }

    public static class Tank {
        private final int id;
        private Point position;
        private Direction direction;
        private int health;
        private boolean alive;

        public Tank(int id, Point position, Direction direction, int health) {
            this.id = id;
            this.position = position;
            this.direction = direction;
            this.health = health;
            this.alive = true;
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
            return alive;
        }

        public void setPosition(Point newPosition) {
            this.position = newPosition;
        }

        public void setDirection(Direction newDirection) {
            this.direction = newDirection;
        }

        public void takeDamage() {
            health -= 1;
            if (health <= 0) {
                alive = false;
            }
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

        public void setPosition(Point newPosition) {
            this.position = newPosition;
        }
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
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (!(obj instanceof Point)) return false;
            Point point = (Point) obj;
            return x == point.x && y == point.y;
        }

        @Override
        public int hashCode() {
            int result = x;
            result = 31 * result + y;
            return result;
        }
    }
}