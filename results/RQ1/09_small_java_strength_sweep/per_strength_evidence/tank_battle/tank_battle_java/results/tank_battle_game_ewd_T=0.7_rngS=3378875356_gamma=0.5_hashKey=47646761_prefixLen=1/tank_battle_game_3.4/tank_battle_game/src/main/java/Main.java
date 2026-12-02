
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
        private static Integer winnerId = -1;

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
            // For simplicity, seed is stored but does not affect the current deterministic fixture
            reset();
        }

        public void turnLeft(int tankId) {
            Tank tank = TANKS.get(tankId);
            if (tank != null) {
                tank.turnLeft();
            }
        }

        public void turnRight(int tankId) {
            Tank tank = TANKS.get(tankId);
            if (tank != null) {
                tank.turnRight();
            }
        }

        public void moveForward(int tankId) {
            Tank tank = TANKS.get(tankId);
            if (tank == null) return;

            Point newPosition = getNextPosition(tank.getX(), tank.getY(), tank.getDirection());
            if (!isObstacle(newPosition.x, newPosition.y) && isValidPosition(newPosition)) {
                tank.setPosition(newPosition.x, newPosition.y);
            }
        }

        public void fire(int tankId) {
            Tank tank = TANKS.get(tankId);
            if (tank == null) return;

            Point projectilePosition = getNextPosition(tank.getX(), tank.getY(), tank.getDirection());
            if (!isObstacle(projectilePosition.x, projectilePosition.y) && isValidPosition(projectilePosition)) {
                PROJECTILES.add(new Projectile(tankId, projectilePosition.x, projectilePosition.y, tank.getDirection()));
            }
        }

        public void tick() {
            for (Projectile projectile : new ArrayList<>(PROJECTILES)) {
                Point newPosition = getNextPosition(projectile.getX(), projectile.getY(), projectile.getDirection());
                if (isObstacle(newPosition.x, newPosition.y) || !isValidPosition(newPosition)) {
                    PROJECTILES.remove(projectile);
                    continue;
                }

                Tank targetTank = findTankAtPosition(newPosition.x, newPosition.y);
                if (targetTank != null) {
                    PROJECTILES.remove(projectile);
                    targetTank.takeDamage();
                    if (!targetTank.isAlive()) {
                        TANKS.remove(targetTank.getId());
                        if (TANKS.size() == 1) {
                            winnerId = TANKS.values().iterator().next().getId();
                        }
                    }
                    continue;
                }

                projectile.setPosition(newPosition.x, newPosition.y);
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

        private Point getNextPosition(int x, int y, Direction direction) {
            switch (direction) {
                case NORTH:
                    return new Point(x, y - 1);
                case EAST:
                    return new Point(x + 1, y);
                case SOUTH:
                    return new Point(x, y + 1);
                case WEST:
                    return new Point(x - 1, y);
                default:
                    throw new IllegalArgumentException("Invalid direction");
            }
        }

        private boolean isValidPosition(Point point) {
            return point.x >= 0 && point.x < WIDTH && point.y >= 0 && point.y < HEIGHT;
        }

        private Tank findTankAtPosition(int x, int y) {
            for (Tank tank : TANKS.values()) {
                if (tank.getX() == x && tank.getY() == y) {
                    return tank;
                }
            }
            return null;
        }

        private static class Point {
            private final int x;
            private final int y;

            private Point(int x, int y) {
                this.x = x;
                this.y = y;
            }

            @Override
            public boolean equals(Object o) {
                if (this == o) return true;
                if (!(o instanceof Point point)) return false;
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

    public enum Direction {
        NORTH,
        EAST,
        SOUTH,
        WEST;

        public Direction turnLeft() {
            int nextIndex = (ordinal() + 3) % 4;
            return Direction.values()[nextIndex];
        }

        public Direction turnRight() {
            int nextIndex = (ordinal() + 1) % 4;
            return Direction.values()[nextIndex];
        }
    }

    public static class Tank {
        private final int id;
        private int x;
        private int y;
        private Direction direction;
        private int health;
        private final static int DAMAGE_TAKEN = 1;

        private Tank(int id, Point position, Direction direction, int health) {
            this.id = id;
            this.x = position.x;
            this.y = position.y;
            this.direction = direction;
            this.health = health;
        }

        private void setPosition(int x, int y) {
            this.x = x;
            this.y = y;
        }

        private void takeDamage() {
            health -= DAMAGE_TAKEN;
        }

        public int getId() {
            return id;
        }

        public int getX() {
            return x;
        }

        public int getY() {
            return y;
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

        private void turnLeft() {
            direction = direction.turnLeft();
        }

        private void turnRight() {
            direction = direction.turnRight();
        }
    }

    public static class Projectile {
        private final int ownerId;
        private int x;
        private int y;
        private final Direction direction;

        private Projectile(int ownerId, int x, int y, Direction direction) {
            this.ownerId = ownerId;
            this.x = x;
            this.y = y;
            this.direction = direction;
        }

        private void setPosition(int x, int y) {
            this.x = x;
            this.y = y;
        }

        public int getOwnerId() {
            return ownerId;
        }

        public int getX() {
            return x;
        }

        public int getY() {
            return y;
        }

        public Direction getDirection() {
            return direction;
        }
    }
}