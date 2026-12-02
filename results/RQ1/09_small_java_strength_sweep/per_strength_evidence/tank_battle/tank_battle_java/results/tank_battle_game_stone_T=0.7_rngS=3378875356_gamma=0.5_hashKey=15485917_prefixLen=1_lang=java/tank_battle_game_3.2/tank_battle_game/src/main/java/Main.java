import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Main {

    public static void main(String[] args) {
        // Constructs a new Arena and returns immediately without I/O or external effects.
        new Arena();
    }

    public static class Arena {
        private static final int ARENA_WIDTH = 7;
        private static final int ARENA_HEIGHT = 7;
        private static final Set<Point> OBSTACLES = EnumSet.of(
                new Point(1, 2),
                new Point(3, 3),
                new Point(0, 5)
        );
        private static final int TANK_INITIAL_HEALTH = 2;

        private List<Tank> tanks;
        private List<Projectile> projectiles;
        private int winnerId;

        public Arena() {
            reset();
        }

        public void reset() {
            tanks = new ArrayList<>();
            tanks.add(new Tank(1, new Point(1, 1), Direction.EAST, TANK_INITIAL_HEALTH));
            tanks.add(new Tank(2, new Point(5, 1), Direction.WEST, TANK_INITIAL_HEALTH));
            projectiles = new ArrayList<>();
            winnerId = -1;
        }

        public void resetWithSeed(long seed) {
            // For this fixture, behaves the same as reset() but stores the seed for reproducibility.
            // Seed storage is not used in this example, as reproducibility is not required beyond default.
            reset();
        }

        public void turnLeft(int tankId) {
            Tank tank = getTank(tankId);
            if (tank != null) {
                Direction newDirection = Direction.values()[(tank.getDirection().ordinal() + 3) % 4];
                tank.setDirection(newDirection);
            }
        }

        public void turnRight(int tankId) {
            Tank tank = getTank(tankId);
            if (tank != null) {
                Direction newDirection = Direction.values()[(tank.getDirection().ordinal() + 1) % 4];
                tank.setDirection(newDirection);
            }
        }

        public void moveForward(int tankId) {
            Tank tank = getTank(tankId);
            if (tank != null) {
                Point newPosition = calculateNextPosition(tank);
                if (!isOutOfBound(newPosition) && !isObstacle(newPosition)) {
                    tank.setPosition(newPosition);
                }
            }
        }

        public void fire(int tankId) {
            Tank tank = getTank(tankId);
            if (tank != null) {
                Point projectilePosition = calculateNextPosition(tank);
                if (!isOutOfBound(projectilePosition) && !isObstacle(projectilePosition)) {
                    projectiles.add(new Projectile(tank.getId(), projectilePosition, tank.getDirection()));
                }
            }
        }

        public void tick() {
            List<Projectile> toRemove = new ArrayList<>();
            for (Projectile projectile : projectiles) {
                Point newPosition = calculateNextPosition(projectile);
                if (!isOutOfBound(newPosition) && !isObstacle(newPosition)) {
                    projectile.setPosition(newPosition);

                    for (Tank tank : tanks) {
                        if (tank.getId() != projectile.getOwnerId() && tank.getPosition().equals(newPosition)) {
                            tank.takeDamage();
                            toRemove.add(projectile);
                            if (!tank.isAlive()) {
                                determineWinner();
                            }
                            break;
                        }
                    }
                } else {
                    toRemove.add(projectile);
                }
            }
            projectiles.removeAll(toRemove);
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
            return null;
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

        private Point calculateNextPosition(Moveable moveable) {
            Direction direction = moveable.getDirection();
            Point current = moveable.getPosition();

            switch (direction) {
                case NORTH:
                    return new Point(current.x, current.y - 1);
                case EAST:
                    return new Point(current.x + 1, current.y);
                case SOUTH:
                    return new Point(current.x, current.y + 1);
                case WEST:
                    return new Point(current.x - 1, current.y);
                default:
                    throw new IllegalArgumentException("Unknown direction");
            }
        }

        private boolean isOutOfBound(Point point) {
            return point.x < 0 || point.x >= ARENA_WIDTH || point.y < 0 || point.y >= ARENA_HEIGHT;
        }

        private boolean isObstacle(Point point) {
            return OBSTACLES.contains(point);
        }

        private void determineWinner() {
            if (tanks.size() == 1) {
                winnerId = tanks.get(0).getId();
            }
        }
    }

    public static class Tank implements Moveable {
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
            return position.x;
        }

        public int getY() {
            return position.y;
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

        @Override
        public Point getPosition() {
            return position;
        }
    }

    public static class Projectile implements Moveable {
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
            return position.x;
        }

        public int getY() {
            return position.y;
        }

        public Direction getDirection() {
            return direction;
        }

        public void setPosition(Point position) {
            this.position = position;
        }

        @Override
        public Point getPosition() {
            return position;
        }
    }

    public static enum Direction {
        NORTH, EAST, SOUTH, WEST
    }

    private interface Moveable {
        Point getPosition();
    }

    private static class Point {
        final int x;
        final int y;

        Point(int x, int y) {
            this.x = x;
            this.y = y;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;

            Point point = (Point) o;

            if (x != point.x) return false;
            return y == point.y;
        }

        @Override
        public int hashCode() {
            int result = x;
            result = 31 * result + y;
            return result;
        }
    }
}