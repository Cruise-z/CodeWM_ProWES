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
        private long seed; // Stored seed for reproducibility, though unused in this simple deterministic setup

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
            if (tank != null && !isObstacle(tank.nextPosition())) {
                tank.moveForward();
            }
        }

        public void fire(int tankId) {
            Tank tank = findTankById(tankId);
            if (tank != null) {
                Point nextPosition = tank.nextPosition();
                if (!isObstacle(nextPosition) && isValidPosition(nextPosition)) {
                    projectiles.add(new Projectile(tankId, nextPosition, tank.getDirection()));
                }
            }
        }

        public void tick() {
            for (Projectile projectile : new ArrayList<>(projectiles)) {
                Point nextPosition = projectile.nextPosition();
                if (isValidPosition(nextPosition)) {
                    Tank targetTank = findTankAtPosition(nextPosition);
                    if (targetTank != null) {
                        targetTank.takeDamage(1);
                        if (!targetTank.isAlive()) {
                            winnerId = findRemainingTankId();
                        }
                        projectiles.remove(projectile);
                    } else if (isObstacle(nextPosition)) {
                        projectiles.remove(projectile);
                    } else {
                        projectile.setPosition(nextPosition);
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
                if (tank.getPosition().equals(position) && tank.isAlive()) {
                    return tank;
                }
            }
            return null;
        }

        private int findRemainingTankId() {
            for (Tank tank : tanks) {
                if (tank.isAlive()) {
                    return tank.getId();
                }
            }
            return -1;
        }

        private boolean isValidPosition(Point position) {
            return position.getX() >= 0 && position.getX() < ARENA_WIDTH &&
                   position.getY() >= 0 && position.getY() < ARENA_HEIGHT;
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

        public void turnLeft() {
            direction = direction.left();
        }

        public void turnRight() {
            direction = direction.right();
        }

        public void moveForward() {
            position = nextPosition();
        }

        public Point getPosition() {
            return position;
        }

        public Point nextPosition() {
            return direction.applyOffset(position);
        }

        public void takeDamage(int damage) {
            health -= damage;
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

        public Point getPosition() {
            return position;
        }

        public Point nextPosition() {
            return direction.applyOffset(position);
        }

        public void setPosition(Point position) {
            this.position = position;
        }
    }

    public static enum Direction {
        NORTH, EAST, SOUTH, WEST;

        public Direction left() {
            return switch (this) {
                case NORTH -> WEST;
                case EAST -> NORTH;
                case SOUTH -> EAST;
                case WEST -> SOUTH;
            };
        }

        public Direction right() {
            return switch (this) {
                case NORTH -> EAST;
                case EAST -> SOUTH;
                case SOUTH -> WEST;
                case WEST -> NORTH;
            };
        }

        public Point applyOffset(Point point) {
            return switch (this) {
                case NORTH -> new Point(point.getX(), point.getY() - 1);
                case EAST -> new Point(point.getX() + 1, point.getY());
                case SOUTH -> new Point(point.getX(), point.getY() + 1);
                case WEST -> new Point(point.getX() - 1, point.getY());
            };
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
            return 31 * x + y;
        }
    }
}