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
        private Integer winnerId;

        public Arena() {
            reset();
        }

        public void reset() {
            resetWithSeed(0); // Using a fixed seed for reproducibility in the default fixture.
        }

        public void resetWithSeed(long seed) {
            // Using seed for reproducibility, though not utilized in the current deterministic fixture.
            // Resetting tanks to default positions.
            tanks = Arrays.asList(
                    new Tank(1, new Point(1, 1), Direction.EAST, 2, this),
                    new Tank(2, new Point(5, 1), Direction.WEST, 2, this)
            );
            projectiles = new ArrayList<>();
            winnerId = null;
        }

        public void turnLeft(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank != null) {
                tank.setDirection(turnLeftHelper(tank.getDirection()));
            }
        }

        public void turnRight(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank != null) {
                tank.setDirection(turnRightHelper(tank.getDirection()));
            }
        }

        public void moveForward(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank != null) {
                Point newPosition = nextPositionAfterMove(tank.getPosition(), tank.getDirection());
                if (!OBSTACLES.contains(newPosition) && isValidPoint(newPosition)) {
                    tank.setPosition(newPosition);
                }
            }
        }

        public void fire(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank != null) {
                Point newPosition = nextPositionAfterMove(tank.getPosition(), tank.getDirection());
                if (!OBSTACLES.contains(newPosition) && isValidPoint(newPosition)) {
                    projectiles.add(new Projectile(tank.getId(), newPosition, tank.getDirection(), this));
                }
            }
        }

        public void tick() {
            List<Projectile> projectilesToRemove = new ArrayList<>();
            for (Projectile projectile : projectiles) {
                Point newPosition = nextPositionAfterMove(projectile.getPosition(), projectile.getDirection());
                if (isValidPoint(newPosition) && !OBSTACLES.contains(newPosition)) {
                    projectile.setPosition(newPosition);

                    // Check for projectile colliding with tanks
                    for (Tank tank : tanks) {
                        if (newPosition.equals(tank.getPosition()) && projectile.getOwnerId() != tank.getId()) {
                            projectilesToRemove.add(projectile);
                            int newHealth = tank.getHealth() - 1;
                            if (newHealth <= 0) {
                                tank.setDestroyed();
                                if (tanks.size() == 1) {
                                    winnerId = tanks.get(0).getId();
                                }
                            } else {
                                tank.setHealth(newHealth);
                            }
                            break;
                        }
                    }
                } else {
                    // If out of bounds, remove the projectile
                    projectilesToRemove.add(projectile);
                }
            }
            projectiles.removeAll(projectilesToRemove);
        }

        public List<Tank> getTanks() {
            return tanks.stream().filter(Tank::isAlive).collect(Collectors.toList());
        }

        public Tank getTank(int tankId) {
            return getTankById(tankId);
        }

        public List<Projectile> getProjectiles() {
            return new ArrayList<>(projectiles);
        }

        public int getWinnerId() {
            if (winnerId != null) {
                return winnerId;
            }
            return -1;
        }

        public boolean isObstacle(int x, int y) {
            return OBSTACLES.contains(new Point(x, y));
        }

        private boolean isValidPoint(Point point) {
            return point.getX() >= 0 && point.getX() < ARENA_WIDTH &&
                    point.getY() >= 0 && point.getY() < ARENA_HEIGHT;
        }

        private Point nextPositionAfterMove(Point current, Direction direction) {
            switch (direction) {
                case NORTH:
                    return new Point(current.getX(), current.getY() - 1);
                case EAST:
                    return new Point(current.getX() + 1, current.getY());
                case SOUTH:
                    return new Point(current.getX(), current.getY() + 1);
                case WEST:
                    return new Point(current.getX() - 1, current.getY());
            }
            throw new IllegalArgumentException("Invalid direction: " + direction);
        }

        private Direction turnLeftHelper(Direction direction) {
            switch (direction) {
                case NORTH:
                    return Direction.WEST;
                case EAST:
                    return Direction.NORTH;
                case SOUTH:
                    return Direction.EAST;
                case WEST:
                    return Direction.SOUTH;
            }
            throw new IllegalArgumentException("Invalid direction: " + direction);
        }

        private Direction turnRightHelper(Direction direction) {
            switch (direction) {
                case NORTH:
                    return Direction.EAST;
                case EAST:
                    return Direction.SOUTH;
                case SOUTH:
                    return Direction.WEST;
                case WEST:
                    return Direction.NORTH;
            }
            throw new IllegalArgumentException("Invalid direction: " + direction);
        }

        private Tank getTankById(int tankId) {
            for (Tank tank : tanks) {
                if (tank.getId() == tankId) {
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
        private final Arena arena;

        public Tank(int id, Point position, Direction direction, int health, Arena arena) {
            this.id = id;
            this.position = position;
            this.direction = direction;
            this.health = health;
            this.arena = arena;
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
            return health > 0 && !destroyed;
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

        public void setDestroyed() {
            this.destroyed = true;
            this.health = 0;
        }
    }

    public static class Projectile {
        private final int ownerId;
        private Point position;
        private final Direction direction;
        private final Arena arena;

        public Projectile(int ownerId, Point position, Direction direction, Arena arena) {
            this.ownerId = ownerId;
            this.position = position;
            this.direction = direction;
            this.arena = arena;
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

    public enum Direction {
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