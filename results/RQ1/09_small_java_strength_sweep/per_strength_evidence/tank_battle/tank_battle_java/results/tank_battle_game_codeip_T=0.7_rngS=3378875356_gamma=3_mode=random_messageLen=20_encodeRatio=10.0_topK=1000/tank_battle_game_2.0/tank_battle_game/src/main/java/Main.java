
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class Main {

    public static void main(String[] args) {
        // Constructs a fresh Arena and returns immediately without I/O or external effects.
        new Arena();
    }

    public static class Arena {

        private static final int ARENA_WIDTH = 7;
        private static final int ARENA_HEIGHT = 7;
        private static final Set<Point> OBSTACLES = Set.of(new Point(1, 2), new Point(3, 3), new Point(0, 5));
        private static final Map<Integer, Tank> TANKS = new EnumMap<>(Map.of(
            1, new Tank(1, new Point(1, 1), Direction.EAST),
            2, new Tank(2, new Point(5, 1), Direction.WEST)
        ));
        private static final List<Projectile> PROJECTILES = new ArrayList<>();
        private int winnerId = -1;

        public Arena() {
            reset();
        }

        public void reset() {
            resetWithSeed(0L);
        }

        public void resetWithSeed(long seed) {
            // For simplicity, seed is ignored in this implementation since the fixture is deterministic.
            // Resetting the arena to the initial deterministic fixture.
            for (Tank tank : TANKS.values()) {
                tank.reset();
            }
            PROJECTILES.clear();
            winnerId = -1;
        }

        public void turnLeft(int tankId) {
            Tank tank = getTank(tankId);
            if (tank != null) {
                tank.turnLeft();
            }
        }

        public void turnRight(int tankId) {
            Tank tank = getTank(tankId);
            if (tank != null) {
                tank.turnRight();
            }
        }

        public void moveForward(int tankId) {
            Tank tank = getTank(tankId);
            if (tank != null) {
                Point newPosition = getNextPosition(tank.getPosition(), tank.getDirection());
                if (!isObstacle(newPosition.getX(), newPosition.getY()) && isInBounds(newPosition)) {
                    tank.setPosition(newPosition);
                }
            }
        }

        public void fire(int tankId) {
            Tank tank = getTank(tankId);
            if (tank != null) {
                Point projectilePosition = getNextPosition(tank.getPosition(), tank.getDirection());
                if (!isObstacle(projectilePosition.getX(), projectilePosition.getY()) && isInBounds(projectilePosition)) {
                    PROJECTILES.add(new Projectile(tankId, projectilePosition, tank.getDirection()));
                }
            }
        }

        public void tick() {
            for (Projectile projectile : new ArrayList<>(PROJECTILES)) {
                Point newPosition = getNextPosition(projectile.getPosition(), projectile.getDirection());
                if (isObstacle(newPosition.getX(), newPosition.getY()) || !isInBounds(newPosition)) {
                    PROJECTILES.remove(projectile);
                } else {
                    projectile.setPosition(newPosition);
                    Tank targetTank = getTankAt(newPosition);
                    if (targetTank != null) {
                        targetTank.takeDamage();
                        PROJECTILES.remove(projectile);
                        if (!targetTank.isAlive()) {
                            winnerId = getOtherTankId(targetTank.getId());
                            break;
                        }
                    }
                }
            }
        }

        public List<Tank> getTanks() {
            return new ArrayList<>(TANKS.values());
        }

        public Tank getTank(int tankId) {
            return TANKS.get(tankId);
        }

        public List<Projectile> getProjectiles() {
            return Collections.unmodifiableList(PROJECTILES);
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
                    throw new IllegalArgumentException("Invalid direction");
            }
        }

        private boolean isInBounds(Point position) {
            return position.getX() >= 0 && position.getX() < ARENA_WIDTH &&
                   position.getY() >= 0 && position.getY() < ARENA_HEIGHT;
        }

        private Tank getTankAt(Point position) {
            for (Tank tank : TANKS.values()) {
                if (tank.getPosition().equals(position)) {
                    return tank;
                }
            }
            return null;
        }

        private int getOtherTankId(int tankId) {
            return tankId == 1 ? 2 : 1;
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

        public void turnLeft() {
            direction = Direction.values()[(direction.ordinal() + 3) % Direction.values().length];
        }

        public void turnRight() {
            direction = Direction.values()[(direction.ordinal() + 1) % Direction.values().length];
        }

        public void setPosition(Point position) {
            this.position = position;
        }

        public void takeDamage() {
            health--;
        }

        public void reset() {
            position = new Point(id == 1 ? 1 : 5, 1);
            direction = id == 1 ? Direction.EAST : Direction.WEST;
            health = 2;
        }
    }

    public static class Projectile {
        private final int ownerId;
        private Point position;
        private Direction direction;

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
            Point other = (Point) obj;
            return x == other.x && y == other.y;
        }

        @Override
        public int hashCode() {
            return 31 * x + y;
        }
    }
}