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
                tank.setDirection(tank.getDirection().rotateLeft());
            }
        }

        public void turnRight(int tankId) {
            Tank tank = getTank(tankId);
            if (tank != null) {
                tank.setDirection(tank.getDirection().rotateRight());
            }
        }

        public void moveForward(int tankId) {
            Tank tank = getTank(tankId);
            if (tank != null) {
                Point newPosition = tank.calculateNextPosition();
                if (!isObstacle(newPosition.getX(), newPosition.getY()) && isValidPosition(newPosition.getX(), newPosition.getY())) {
                    tank.setPosition(newPosition);
                }
            }
        }

        public void fire(int tankId) {
            Tank tank = getTank(tankId);
            if (tank != null) {
                Point firePosition = tank.calculateNextPosition();
                if (!isObstacle(firePosition.getX(), firePosition.getY()) && isValidPosition(firePosition.getX(), firePosition.getY())) {
                    projectiles.add(new Projectile(tank.getId(), firePosition, tank.getDirection(), this));
                }
            }
        }

        public void tick() {
            List<Projectile> projectilesToRemove = new ArrayList<>();
            for (Projectile projectile : projectiles) {
                Point newPosition = projectile.calculateNextPosition();
                if (!isValidPosition(newPosition.getX(), newPosition.getY()) || isObstacle(newPosition.getX(), newPosition.getY())) {
                    // Hit an obstacle or went out of bounds.
                    projectilesToRemove.add(projectile);
                } else {
                    Tank hitTank = getTankAtPosition(newPosition.getX(), newPosition.getY());
                    if (hitTank != null) {
                        hitTank.takeDamage();
                        if (!hitTank.isAlive()) {
                            setWinnerId(hitTank.getId() == 1 ? 2 : 1);
                        }
                        projectilesToRemove.add(projectile);
                    } else {
                        projectile.setPosition(newPosition);
                    }
                }
            }
            projectiles.removeAll(projectilesToRemove);

            if (tanks.size() == 1) {
                setWinnerId(tanks.get(0).getId());
            }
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
            return OBSTACLES.contains(new Point(x, y));
        }

        private boolean isValidPosition(int x, int y) {
            return x >= 0 && x < ARENA_WIDTH && y >= 0 && y < ARENA_HEIGHT;
        }

        private Tank getTankAtPosition(int x, int y) {
            for (Tank tank : tanks) {
                if (tank.getX() == x && tank.getY() == y) {
                    return tank;
                }
            }
            return null;
        }

        private void setWinnerId(int winnerId) {
            this.winnerId = winnerId;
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
        private final Arena arena;

        public Tank(int id, Point position, Direction direction, int health, Arena arena) {
            this.id = id;
            this.position = position;
            this.direction = direction;
            this.health = health;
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

        public void setDirection(Direction direction) {
            this.direction = direction;
        }

        public int getHealth() {
            return health;
        }

        public boolean isAlive() {
            return health > 0;
        }

        public Point calculateNextPosition() {
            int newX = getX();
            int newY = getY();
            switch (direction) {
                case NORTH:
                    newY--;
                    break;
                case EAST:
                    newX++;
                    break;
                case SOUTH:
                    newY++;
                    break;
                case WEST:
                    newX--;
                    break;
            }
            return new Point(newX, newY);
        }

        public void setPosition(Point position) {
            this.position = position;
        }

        public void takeDamage() {
            if (isAlive()) {
                health--;
            }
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

        public Point calculateNextPosition() {
            int newX = getX();
            int newY = getY();
            switch (direction) {
                case NORTH:
                    newY--;
                    break;
                case EAST:
                    newX++;
                    break;
                case SOUTH:
                    newY++;
                    break;
                case WEST:
                    newX--;
                    break;
            }
            return new Point(newX, newY);
        }

        public void setPosition(Point position) {
            this.position = position;
        }
    }

    public static enum Direction {
        NORTH,
        EAST,
        SOUTH,
        WEST;

        public Direction rotateLeft() {
            switch (this) {
                case NORTH:
                    return WEST;
                case EAST:
                    return NORTH;
                case SOUTH:
                    return EAST;
                case WEST:
                    return SOUTH;
            }
            throw new IllegalArgumentException("Invalid direction");
        }

        public Direction rotateRight() {
            switch (this) {
                case NORTH:
                    return EAST;
                case EAST:
                    return SOUTH;
                case SOUTH:
                    return WEST;
                case WEST:
                    return NORTH;
            }
            throw new IllegalArgumentException("Invalid direction");
        }
    }
}