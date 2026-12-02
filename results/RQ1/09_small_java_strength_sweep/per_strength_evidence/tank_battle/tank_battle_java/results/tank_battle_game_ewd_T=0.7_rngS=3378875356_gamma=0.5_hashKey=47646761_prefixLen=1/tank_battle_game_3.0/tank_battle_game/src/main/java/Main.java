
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
        private static int winnerId = -1;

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
            // For simplicity, seed is ignored as deterministic reset is the same
            reset();
        }

        public void turnLeft(int tankId) {
            Tank tank = TANKS.get(tankId);
            if (tank != null) {
                tank.setDirection(tank.getDirection().counterClockwise());
            }
        }

        public void turnRight(int tankId) {
            Tank tank = TANKS.get(tankId);
            if (tank != null) {
                tank.setDirection(tank.getDirection().clockwise());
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
            for (int i = 0; i < PROJECTILES.size(); i++) {
                Projectile projectile = PROJECTILES.get(i);
                Point newPosition = getNextPosition(projectile.getX(), projectile.getY(), projectile.getDirection());
                if (isObstacle(newPosition.x, newPosition.y) || !isValidPosition(newPosition)) {
                    PROJECTILES.remove(i);
                    i--;
                } else {
                    projectile.setPosition(newPosition.x, newPosition.y);
                    Tank hitTank = TANKS.values().stream()
                            .filter(t -> t.getX() == newPosition.x && t.getY() == newPosition.y && t.getId() != projectile.getOwnerId())
                            .findFirst()
                            .orElse(null);
                    if (hitTank != null) {
                        hitTank.takeDamage();
                        if (!hitTank.isAlive()) {
                            winnerId = projectile.getOwnerId();
                        }
                        PROJECTILES.remove(i);
                        i--;
                    }
                }
            }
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

        public List<Tank> getTanks() {
            return Collections.unmodifiableList(new ArrayList<>(TANKS.values()));
        }

        public Tank getTank(int tankId) {
            return TANKS.getOrDefault(tankId, null);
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
    }

    public enum Direction {
        NORTH,
        EAST,
        SOUTH,
        WEST;

        public Direction clockwise() {
            int index = (ordinal() + 1) % values().length;
            return values()[index];
        }

        public Direction counterClockwise() {
            int index = (ordinal() + values().length - 1) % values().length;
            return values()[index];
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

        private void takeDamage() {
            health -= 1;
        }

        private void setPosition(int x, int y) {
            this.position = new Point(x, y);
        }

        private void setDirection(Direction direction) {
            this.direction = direction;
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
    }

    public static class Projectile {
        private final int ownerId;
        private Point position;
        private final Direction direction;

        public Projectile(int ownerId, int x, int y, Direction direction) {
            this.ownerId = ownerId;
            this.position = new Point(x, y);
            this.direction = direction;
        }

        private void setPosition(int x, int y) {
            this.position = new Point(x, y);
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
    }

    private static class Point {
        private final int x;
        private final int y;

        Point(int x, int y) {
            this.x = x;
            this.y = y;
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (!(obj instanceof Point point)) return false;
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