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
            // Using seed for reproducibility, though not actually needed for the fixed default fixture.
            // Resetting to initial state.
            tanks = Arrays.asList(
                    new Tank(1, new Point(1, 1), Direction.EAST, 2, this),
                    new Tank(2, new Point(5, 1), Direction.WEST, 2, this)
            );
            projectiles = new ArrayList<>();
            winnerId = -1;
        }

        public void turnLeft(int tankId) {
            Tank tank = getTank(tankId);
            if (tank != null) {
                tank.setDirection(turnLeftHelper(tank.getDirection()));
            }
        }

        public void turnRight(int tankId) {
            Tank tank = getTank(tankId);
            if (tank != null) {
                tank.setDirection(turnRightHelper(tank.getDirection()));
            }
        }

        public void moveForward(int tankId) {
            Tank tank = getTank(tankId);
            if (tank != null) {
                Point newPosition = calculateMovePosition(tank.getPosition(), tank.getDirection());
                if (!OBSTACLES.contains(newPosition) && isValidPosition(newPosition.getX(), newPosition.getY())) {
                    tank.setPosition(newPosition);
                }
            }
        }

        public void fire(int tankId) {
            Tank tank = getTank(tankId);
            if (tank != null) {
                Point newPosition = calculateMovePosition(tank.getPosition(), tank.getDirection());
                if (!OBSTACLES.contains(newPosition) && isValidPosition(newPosition.getX(), newPosition.getY())) {
                    projectiles.add(new Projectile(tank.getId(), newPosition, tank.getDirection()));
                }
            }
        }

        public void tick() {
            List<Projectile> projectilesToRemove = new ArrayList<>();
            for (Projectile projectile : projectiles) {
                Point newPosition = calculateMovePosition(projectile.getPosition(), projectile.getDirection());
                if (isValidPosition(newPosition.getX(), newPosition.getY()) && !OBSTACLES.contains(newPosition)) {
                    projectile.setPosition(newPosition);

                    // Check for projectile colliding with any tank
                    for (Tank tank : tanks) {
                        if (newPosition.equals(tank.getPosition()) && projectile.getOwnerId() != tank.getId()) {
                            projectilesToRemove.add(projectile);
                            int newHealth = tank.getHealth() - 1;
                            if (newHealth <= 0) {
                                tank.setAlive(false);
                                winnerId = projectile.getOwnerId();
                                tanks.remove(tank);
                            } else {
                                tank.setHealth(newHealth);
                            }
                            break;
                        }
                    }
                } else {
                    // If the projectile goes out of bounds, it disappears
                    projectilesToRemove.add(projectile);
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
            return null; // Should never happen with the default fixture.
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

        private boolean isValidPosition(int x, int y) {
            return x >= 0 && x < ARENA_WIDTH && y >= 0 && y < ARENA_HEIGHT;
        }

        private Point calculateMovePosition(Point current, Direction direction) {
            switch (direction) {
                case NORTH:
                    return new Point(current.getX(), current.getY() - 1);
                case EAST:
                    return new Point(current.getX() + 1, current.getY());
                case SOUTH:
                    return new Point(current.getX(), current.getY() + 1);
                case WEST:
                    return new Point(current.getX() - 1, current.getY());
                default:
                    throw new IllegalArgumentException("Invalid direction");
            }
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
                default:
                    throw new IllegalArgumentException("Invalid direction");
            }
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
                default:
                    throw new IllegalArgumentException("Invalid direction");
            }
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
            return Objects.hash(x, y);
        }
    }

    public static class Tank {
        private final int id;
        private Point position;
        private Direction direction;
        private int health;
        private boolean alive;
        private final Arena arena;

        public Tank(int id, Point position, Direction direction, int health, Arena arena) {
            this.id = id;
            this.position = position;
            this.direction = direction;
            this.health = health;
            this.alive = true;
            this.arena = arena;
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

        public void setPosition(Point position) {
            this.position = position;
        }

        public void setDirection(Direction direction) {
            this.direction = direction;
        }

        public void setHealth(int health) {
            this.health = health;
            if (this.health <= 0) {
                this.alive = false;
            }
        }

        public void setAlive(boolean alive) {
            this.alive = alive;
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
}