import java.util.*;
import java.util.stream.Collectors;

public class Main {

    public static void main(String[] args) {
        new Arena(); // Constructs a fresh Arena and returns immediately without I/O or external effects.
    }

    public static class Arena {
        private static final int ARENA_WIDTH = 7;
        private static final int ARENA_HEIGHT = 7;
        private static final Set<Point> OBSTACLES = Set.of(
                new Point(1, 2),
                new Point(3, 3),
                new Point(0, 5)
        );
        private List<Tank> tanks;
        private List<Projectile> projectiles;
        private int winnerId;

        public Arena() {
            reset();
        }

        public void reset() {
            resetWithSeed(0); // Using a fixed seed for reproducibility in the default fixture.
        }

        public void resetWithSeed(long seed) {
            // Using seed for reproducibility, though not utilized in the default fixture.
            // Placeholder for future extensions.
            tanks = Arrays.asList(
                    new Tank(1, new Point(1, 1), Direction.EAST, 2),
                    new Tank(2, new Point(5, 1), Direction.WEST, 2)
            );
            projectiles = new ArrayList<>();
            winnerId = -1;
        }

        public void turnLeft(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank != null) {
                tank.setDirection(tank.getDirection().left());
            }
        }

        public void turnRight(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank != null) {
                tank.setDirection(tank.getDirection().right());
            }
        }

        public void moveForward(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank == null) {
                return;
            }
            Point newPosition = tank.getDirection().moveForwardFrom(tank.getPosition());

            if (isValidPosition(newPosition)) {
                tank.setPosition(newPosition);
            }
            // If the position is invalid, it means there is an obstacle or boundary, so we do not move.
        }

        public void fire(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank == null) {
                return;
            }
            Point newPosition = tank.getDirection().moveForwardFrom(tank.getPosition());

            if (isValidPosition(newPosition) && !OBSTACLES.contains(newPosition)) {
                Projectile projectile = new Projectile(tank.getId(), newPosition, tank.getDirection());
                projectiles.add(projectile);
            }
            // If the position is invalid or there is an obstacle, we do not create a projectile.
        }

        public void tick() {
            List<Projectile> remainingProjectiles = new ArrayList<>();

            for (Projectile projectile : projectiles) {
                Point newPosition = projectile.getDirection().moveForwardFrom(projectile.getPosition());

                if (!isValidPosition(newPosition)) {
                    continue; // If the position is out of bounds, destroy the projectile.
                }

                if (OBSTACLES.contains(newPosition)) {
                    continue; // If the position contains an obstacle, destroy the projectile.
                }

                Tank targetTank = getTankAtPosition(newPosition);

                if (targetTank != null) {
                    // If the position contains an enemy tank, destroy the projectile and deduct health.
                    targetTank.setHealth(targetTank.getHealth() - 1);
                    if (targetTank.getHealth() <= 0) {
                        targetTank.destroyed(); // Mark the tank as destroyed.
                        if (tanks.size() == 1) {
                            winnerId = tanks.get(0).getId(); // Declare the winner.
                        }
                    }
                } else {
                    // If the position does not contain anything, move the projectile.
                    projectile.setPosition(newPosition);
                    remainingProjectiles.add(projectile);
                }
            }

            projectiles = remainingProjectiles;
        }

        public List<Tank> getTanks() {
            return Collections.unmodifiableList(tanks);
        }

        public Tank getTank(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank == null) {
                throw new IllegalArgumentException("Tank with ID " + tankId + " does not exist.");
            }
            return tank;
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

        private boolean isValidPosition(Point point) {
            return point.getX() >= 0 && point.getX() < ARENA_WIDTH &&
                   point.getY() >= 0 && point.getY() < ARENA_HEIGHT;
        }

        private Tank getTankById(int tankId) {
            for (Tank tank : tanks) {
                if (tank.getId() == tankId) {
                    return tank;
                }
            }
            return null;
        }

        private Tank getTankAtPosition(Point point) {
            for (Tank tank : tanks) {
                if (tank.getPosition().equals(point)) {
                    return tank;
                }
            }
            return null;
        }
    }

    public static class Tank {
        private final int id;
        private Point position;
        private Direction direction;
        private int health;
        private boolean destroyed;

        public Tank(int id, Point position, Direction direction, int health) {
            this.id = id;
            this.position = position;
            this.direction = direction;
            this.health = health;
            this.destroyed = false;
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
            return !destroyed;
        }

        public void setDirection(Direction direction) {
            this.direction = direction;
        }

        public void setPosition(Point position) {
            this.position = position;
        }

        public void setHealth(int health) {
            this.health = health;
            if (health <= 0) {
                this.destroyed = true;
            }
        }

        public void destroyed() {
            this.destroyed = true;
            this.health = 0;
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
        NORTH(0, -1),
        EAST(1, 0),
        SOUTH(0, 1),
        WEST(-1, 0);

        private final int dx;
        private final int dy;

        Direction(int dx, int dy) {
            this.dx = dx;
            this.dy = dy;
        }

        public Direction left() {
            switch (this) {
                case NORTH:
                    return WEST;
                case EAST:
                    return NORTH;
                case SOUTH:
                    return EAST;
                case WEST:
                    return SOUTH;
                default:
                    throw new IllegalArgumentException("Invalid direction.");
            }
        }

        public Direction right() {
            switch (this) {
                case NORTH:
                    return EAST;
                case EAST:
                    return SOUTH;
                case SOUTH:
                    return WEST;
                case WEST:
                    return NORTH;
                default:
                    throw new IllegalArgumentException("Invalid direction.");
            }
        }

        public Point moveForwardFrom(Point point) {
            return new Point(point.getX() + dx, point.getY() + dy);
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
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;
            Point point = (Point) o;
            return x == point.x && y == point.y;
        }

        @Override
        public int hashCode() {
            return Objects.hash(x, y);
        }
    }
}