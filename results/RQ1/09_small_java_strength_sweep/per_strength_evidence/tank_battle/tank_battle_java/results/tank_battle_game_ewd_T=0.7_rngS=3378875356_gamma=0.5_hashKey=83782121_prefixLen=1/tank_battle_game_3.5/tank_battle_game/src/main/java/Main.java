import java.util.*;
import java.util.stream.Collectors;

class Main {

    public static void main(String[] args) {
        new Arena(); // Constructs a fresh Arena and returns immediately without I/O or external effects
    }

    public static class Arena {
        private static final int ARENA_WIDTH = 7;
        private static final int ARENA_HEIGHT = 7;
        private static final Set<Point> OBSTACLES = Collections.unmodifiableSet(new HashSet<>(Arrays.asList(
            new Point(1, 2),
            new Point(3, 3),
            new Point(0, 5)
        )));

        private List<Tank> tanks;
        private List<Projectile> projectiles;
        private Integer winnerId;

        public Arena() {
            reset();
        }

        public void reset() {
            resetWithSeed(0); // Fixed seed for reproducibility
        }

        public void resetWithSeed(long seed) {
            // Using seed if needed for future enhancements but not currently used
            tanks = Arrays.asList(
                new Tank(1, 1, 1, 2, Direction.EAST),
                new Tank(2, 5, 1, 2, Direction.WEST)
            );
            projectiles = new ArrayList<>();
            winnerId = -1;
        }

        public void turnLeft(int tankId) {
            Tank tank = getTank(tankId);
            if (tank != null) {
                tank.setDirection(tank.getDirection().left());
            }
        }

        public void turnRight(int tankId) {
            Tank tank = getTank(tankId);
            if (tank != null) {
                tank.setDirection(tank.getDirection().right());
            }
        }

        public void moveForward(int tankId) {
            Tank tank = getTank(tankId);
            if (tank != null) {
                Point newPosition = nextPosition(tank.getX(), tank.getY(), tank.getDirection());
                if (!OBSTACLES.contains(newPosition) && isValidPosition(newPosition.x, newPosition.y)) {
                    tank.setPosition(newPosition.x, newPosition.y);
                }
            }
        }

        public void fire(int tankId) {
            Tank tank = getTank(tankId);
            if (tank != null) {
                Point firePosition = nextPosition(tank.getX(), tank.getY(), tank.getDirection());
                if (isValidPosition(firePosition.x, firePosition.y) && !OBSTACLES.contains(firePosition)) {
                    projectiles.add(new Projectile(tank.getId(), firePosition.x, firePosition.y, tank.getDirection()));
                }
            }
        }

        public void tick() {
            List<Projectile> remainingProjectiles = new ArrayList<>();
            for (Projectile projectile : projectiles) {
                Point newPosition = nextPosition(projectile.getX(), projectile.getY(), projectile.getDirection());
                if (isValidPosition(newPosition.x, newPosition.y) && !OBSTACLES.contains(newPosition)) {
                    Tank hitTank = getTankAtPosition(newPosition.x, newPosition.y);
                    if (hitTank != null) {
                        hitTank.setHealth(hitTank.getHealth() - 1);
                        if (!hitTank.isAlive()) {
                            tanks.remove(hitTank);
                            if (tanks.size() == 1) {
                                winnerId = tanks.get(0).getId();
                            }
                        }
                    } else {
                        projectile.setPosition(newPosition.x, newPosition.y);
                        remainingProjectiles.add(projectile);
                    }
                }
            }
            projectiles = remainingProjectiles;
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

        private Point nextPosition(int x, int y, Direction direction) {
            switch (direction) {
                case NORTH:
                    return new Point(x, y - 1);
                case EAST:
                    return new Point(x + 1, y);
                case SOUTH:
                    return new Point(x, y + 1);
                case WEST:
                    return new Point(x - 1, y);
            }
            throw new IllegalArgumentException("Invalid direction: " + direction);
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

        public static class Point {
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
                return x == point.x && y == point.y;
            }

            @Override
            public int hashCode() {
                return Objects.hash(x, y);
            }
        }
    }

    public static class Tank {
        private final int id;
        private final Direction[] directions = Direction.values();
        private final Point[] positions;
        private final Point[] directionsArray;

        private Point currentPosition;
        private Direction currentDirection;
        private int health;

        public Tank(int id, int startX, int startY, int health, Direction startDirection) {
            this.id = id;
            this.currentPosition = new Point(startX, startY);
            this.currentDirection = startDirection;
            this.health = health;
            positions = new Point[ARENA_WIDTH * ARENA_HEIGHT];
            Arrays.fill(positions, null);
            positions[startX * ARENA_HEIGHT + startY] = new Point(startX, startY);
            directionsArray = new Point[Direction.values().length];
            Arrays.fill(directionsArray, null);
            updateDirectionIndex();
        }

        public int getId() {
            return id;
        }

        public int getX() {
            return currentPosition.x;
        }

        public int getY() {
            return currentPosition.y;
        }

        public Direction getDirection() {
            return currentDirection;
        }

        public int getHealth() {
            return health;
        }

        public boolean isAlive() {
            return health > 0;
        }

        public void setPosition(int x, int y) {
            currentPosition.x = x;
            currentPosition.y = y;
            updateDirectionIndex();
        }

        public void setDirection(Direction direction) {
            currentDirection = direction;
            updateDirectionIndex();
        }

        public void setHealth(int health) {
            this.health = health;
        }

        private void updateDirectionIndex() {
            positions[currentPosition.x * ARENA_HEIGHT + currentPosition.y] = currentPosition;
            Arrays.fill(directionsArray, null);
            for (Direction dir : Direction.values()) {
                Point newPosition = nextPosition(getX(), getY(), dir);
                if (isValidPosition(newPosition.x, newPosition.y)) {
                    directionsArray[dir.ordinal()] = newPosition;
                }
            }
        }

        private Point nextPosition(int x, int y, Direction direction) {
            return Arena.nextPosition(x, y, direction);
        }

        private boolean isValidPosition(int x, int y) {
            return Arena.isValidPosition(x, y);
        }
    }

    public static class Projectile {
        private final int ownerId;
        private Point currentPosition;
        private final Direction direction;

        public Projectile(int ownerId, int startX, int startY, Direction startDirection) {
            this.ownerId = ownerId;
            this.currentPosition = new Point(startX, startY);
            this.direction = startDirection;
        }

        public int getOwnerId() {
            return ownerId;
        }

        public int getX() {
            return currentPosition.x;
        }

        public int getY() {
            return currentPosition.y;
        }

        public Direction getDirection() {
            return direction;
        }

        public void setPosition(int x, int y) {
            currentPosition.x = x;
            currentPosition.y = y;
        }
    }

    public static enum Direction {
        NORTH,
        EAST,
        SOUTH,
        WEST;

        public Direction left() {
            return Direction.values()[(ordinal() + 3) % values().length];
        }

        public Direction right() {
            return Direction.values()[(ordinal() + 1) % values().length];
        }
    }
}