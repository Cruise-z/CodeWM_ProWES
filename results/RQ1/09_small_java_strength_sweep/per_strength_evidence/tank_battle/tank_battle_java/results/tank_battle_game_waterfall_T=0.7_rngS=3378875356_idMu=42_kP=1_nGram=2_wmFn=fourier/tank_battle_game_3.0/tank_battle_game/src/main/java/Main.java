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
        private long seed; // Seed for deterministic reset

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
                tank.turnLeft();
            }
        }

        public void turnRight(int tankId) {
            Tank tank = findTankById(tankId);
            if (tank != null) {
                tank.turnRight();
            }
        }

        public void moveForward(int tankId) {
            Tank tank = findTankById(tankId);
            if (tank != null && canMove(tank)) {
                Point newPosition = getNextPosition(tank);
                tank.setPosition(newPosition);
            }
        }

        public void fire(int tankId) {
            Tank tank = findTankById(tankId);
            if (tank != null) {
                Point nextPosition = getNextPosition(tank);
                if (isValidPosition(nextPosition) && !isObstacle(nextPosition)) {
                    projectiles.add(new Projectile(tankId, nextPosition, tank.getDirection()));
                }
            }
        }

        public void tick() {
            for (Projectile projectile : new ArrayList<>(projectiles)) {
                Point newPosition = getNextPosition(projectile);
                if (isValidPosition(newPosition) && !isObstacle(newPosition)) {
                    projectile.setPosition(newPosition);
                    for (Tank tank : tanks) {
                        if (tank.getPosition().equals(newPosition)) {
                            tank.takeDamage(1);
                            if (!tank.isAlive()) {
                                winnerId = projectile.getOwnerId();
                                tanks.remove(tank);
                            }
                            projectiles.remove(projectile);
                            break;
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
            return isObstacle(new Point(x, y));
        }

        private boolean isObstacle(Point point) {
            return OBSTACLES.containsValue(point);
        }

        private Tank findTankById(int tankId) {
            for (Tank tank : tanks) {
                if (tank.getId() == tankId) {
                    return tank;
                }
            }
            return null;
        }

        private Point getNextPosition(Movable movable) {
            Point currentPosition = movable.getPosition();
            Direction direction = movable.getDirection();
            switch (direction) {
                case NORTH:
                    return new Point(currentPosition.getX(), currentPosition.getY() - 1);
                case EAST:
                    return new Point(currentPosition.getX() + 1, currentPosition.getY());
                case SOUTH:
                    return new Point(currentPosition.getX(), currentPosition.getY() + 1);
                case WEST:
                    return new Point(currentPosition.getX() - 1, currentPosition.getY());
                default:
                    throw new IllegalStateException("Unknown direction");
            }
        }

        private boolean isValidPosition(Point point) {
            return point.getX() >= 0 && point.getX() < ARENA_WIDTH && point.getY() >= 0 && point.getY() < ARENA_HEIGHT;
        }

        private boolean canMove(Tank tank) {
            Point nextPosition = getNextPosition(tank);
            return isValidPosition(nextPosition) && !isObstacle(nextPosition);
        }
    }

    public static class Tank implements Movable {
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

        public void turnLeft() {
            direction = direction.previous();
        }

        public void turnRight() {
            direction = direction.next();
        }

        public void takeDamage(int damage) {
            health -= damage;
        }

        public int getId() {
            return id;
        }

        public Point getPosition() {
            return position;
        }

        public void setPosition(Point position) {
            this.position = position;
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

    public static class Projectile implements Movable {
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

        public Point getPosition() {
            return position;
        }

        public void setPosition(Point position) {
            this.position = position;
        }

        public Direction getDirection() {
            return direction;
        }
    }

    public static interface Movable {
        Point getPosition();
        Direction getDirection();
        void setPosition(Point position);
    }

    public static enum Direction {
        NORTH, EAST, SOUTH, WEST;

        public Direction next() {
            return values()[(ordinal() + 1) % values().length];
        }

        public Direction previous() {
            return values()[(ordinal() - 1 + values().length) % values().length];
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
}