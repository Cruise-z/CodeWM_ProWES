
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
            // Constructor intentionally empty as state initialized in static block
        }

        public void reset() {
            resetImpl(-1);
        }

        public void resetWithSeed(long seed) {
            // Seed not used for randomness; same behavior as reset
            resetImpl(seed);
        }

        private void resetImpl(long ignored) {
            TANKS.clear();
            PROJECTILES.clear();
            winnerId = -1;

            TANKS.put(1, new Tank(1, new Point(1, 1), Direction.EAST, 2));
            TANKS.put(2, new Tank(2, new Point(5, 1), Direction.WEST, 2));
        }

        public void turnLeft(int tankId) {
            rotateTank(tankId, true);
        }

        public void turnRight(int tankId) {
            rotateTank(tankId, false);
        }

        private void rotateTank(int tankId, boolean left) {
            Tank tank = TANKS.get(tankId);
            if (tank != null) {
                int directionIndex = Direction.valueOf(tank.getDirection().name()).ordinal();
                directionIndex = left ? (directionIndex - 1 + 4) % 4 : (directionIndex + 1) % 4;
                tank.setDirection(Direction.values()[directionIndex]);
            }
        }

        public void moveForward(int tankId) {
            Tank tank = TANKS.get(tankId);
            if (tank == null) return;

            int newX = tank.getX();
            int newY = tank.getY();

            switch (tank.getDirection()) {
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

            if (newX >= 0 && newX < WIDTH && newY >= 0 && newY < HEIGHT && !OBSTACLES.contains(new Point(newX, newY))) {
                tank.setPosition(new Point(newX, newY));
            }
        }

        public void fire(int tankId) {
            Tank tank = TANKS.get(tankId);
            if (tank == null) return;

            int projectileX = tank.getX();
            int projectileY = tank.getY();

            switch (tank.getDirection()) {
                case NORTH:
                    projectileY--;
                    break;
                case EAST:
                    projectileX++;
                    break;
                case SOUTH:
                    projectileY++;
                    break;
                case WEST:
                    projectileX--;
                    break;
            }

            if (projectileX >= 0 && projectileX < WIDTH && projectileY >= 0 && projectileY < HEIGHT && !OBSTACLES.contains(new Point(projectileX, projectileY))) {
                PROJECTILES.add(new Projectile(tankId, new Point(projectileX, projectileY), tank.getDirection()));
            }
        }

        public void tick() {
            for (int i = PROJECTILES.size() - 1; i >= 0; i--) {
                Projectile projectile = PROJECTILES.get(i);
                int newX = projectile.getX();
                int newY = projectile.getY();

                switch (projectile.getDirection()) {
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

                if (newX < 0 || newX >= WIDTH || newY < 0 || newY >= HEIGHT || OBSTACLES.contains(new Point(newX, newY))) {
                    PROJECTILES.remove(i);
                    continue;
                }

                projectile.setPosition(new Point(newX, newY));

                for (Tank tank : TANKS.values()) {
                    if (tank.isAlive() && tank.getX() == newX && tank.getY() == newY) {
                        PROJECTILES.remove(i);
                        tank.setHealth(tank.getHealth() - 1);
                        if (!tank.isAlive()) {
                            TANKS.values().stream().filter(Tank::isAlive).findFirst()
                                    .ifPresent(winningTank -> winnerId = winningTank.getId());
                        }
                        break;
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
    }

    public enum Direction {
        NORTH, EAST, SOUTH, WEST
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

        private void setPosition(Point newPosition) {
            this.position = newPosition;
        }

        public Direction getDirection() {
            return direction;
        }

        private void setDirection(Direction direction) {
            this.direction = direction;
        }

        public int getHealth() {
            return health;
        }

        private void setHealth(int health) {
            this.health = health;
        }

        public boolean isAlive() {
            return health > 0;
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

        private void setPosition(Point newPosition) {
            this.position = newPosition;
        }

        public Direction getDirection() {
            return direction;
        }
    }

    private static class Point {
        private final int x;
        private final int y;

        public Point(int x, int y) {
            this.x = x;
            this.y = y;
        }

        @Override
        public boolean equals(Object obj) {
            if (!(obj instanceof Point)) return false;
            Point other = (Point) obj;
            return x == other.x && y == other.y;
        }

        @Override
        public int hashCode() {
            int result = x;
            result = 31 * result + y;
            return result;
        }

        public int getX() {
            return x;
        }

        public int getY() {
            return y;
        }
    }
}