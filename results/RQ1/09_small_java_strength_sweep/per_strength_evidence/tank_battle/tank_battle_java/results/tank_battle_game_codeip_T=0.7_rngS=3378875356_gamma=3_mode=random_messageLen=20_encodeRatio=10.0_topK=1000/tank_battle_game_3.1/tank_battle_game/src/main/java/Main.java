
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

        private static final int ARENA_WIDTH = 7;
        private static final int ARENA_HEIGHT = 7;
        private static final Set<Point> OBSTACLES = Set.of(new Point(1, 2), new Point(3, 3), new Point(0, 5));
        private static final Map<Integer, Tank> tanksById = new EnumMap<>(Integer.class);
        private static final List<Tank> tanks = new ArrayList<>();
        private static final List<Projectile> projectiles = new ArrayList<>();
        private static int winnerId = -1;

        public Arena() {
            reset();
        }

        public void reset() {
            tanksById.clear();
            tanks.clear();
            projectiles.clear();
            winnerId = -1;

            // Initialize tanks
            Tank tank1 = new Tank(1, new Point(1, 1), Direction.EAST, 2);
            Tank tank2 = new Tank(2, new Point(5, 1), Direction.WEST, 2);

            tanksById.put(tank1.getId(), tank1);
            tanksById.put(tank2.getId(), tank2);

            tanks.add(tank1);
            tanks.add(tank2);
        }

        public void resetWithSeed(long seed) {
            // For now, we do not use seed since the fixture is deterministic
            reset();
        }

        public void turnLeft(int tankId) {
            Tank tank = tanksById.get(tankId);
            if (tank != null) {
                Direction newDirection = Direction.values()[(tank.getDirection().ordinal() + 3) % 4];
                tank.setDirection(newDirection);
            }
        }

        public void turnRight(int tankId) {
            Tank tank = tanksById.get(tankId);
            if (tank != null) {
                Direction newDirection = Direction.values()[(tank.getDirection().ordinal() + 1) % 4];
                tank.setDirection(newDirection);
            }
        }

        public void moveForward(int tankId) {
            Tank tank = tanksById.get(tankId);
            if (tank != null) {
                Point nextPosition = getNextPosition(tank.getX(), tank.getY(), tank.getDirection());
                if (!isObstacle(nextPosition.getX(), nextPosition.getY()) && isInBounds(nextPosition)) {
                    tank.setPosition(nextPosition);
                }
            }
        }

        public void fire(int tankId) {
            Tank tank = tanksById.get(tankId);
            if (tank != null) {
                Point projectileStart = getNextPosition(tank.getX(), tank.getY(), tank.getDirection());
                if (!isObstacle(projectileStart.getX(), projectileStart.getY()) && isInBounds(projectileStart)) {
                    Projectiles.add(new Projectile(tankId, projectileStart, tank.getDirection()));
                }
            }
        }

        public void tick() {
            for (Projectile projectile : new ArrayList<>(projectiles)) {
                Point newPosition = getNextPosition(projectile.getX(), projectile.getY(), projectile.getDirection());

                if (isObstacle(newPosition.getX(), newPosition.getY()) || !isInBounds(newPosition)) {
                    projectiles.remove(projectile);
                    continue;
                }

                for (Tank tank : tanksById.values()) {
                    if (newPosition.equals(tank.getPosition()) && tank.getId() != projectile.getOwnerId()) {
                        projectiles.remove(projectile);
                        tank.takeDamage();
                        if (!tank.isAlive()) {
                            if (tanks.size() == 2) {
                                winnerId = tanks.get(0).getId() != projectile.getOwnerId() ? tanks.get(0).getId() : tanks.get(1).getId();
                                tanks.remove(tank);
                                return; // Exit early since there's only one tank left
                            }
                        }
                        break;
                    }
                }

                projectile.setPosition(newPosition);
            }
        }

        public List<Tank> getTanks() {
            return Collections.unmodifiableList(tanks);
        }

        public Tank getTank(int tankId) {
            return tanksById.get(tankId);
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

        private boolean isInBounds(Point position) {
            return position.getX() >= 0 && position.getX() < ARENA_WIDTH &&
                   position.getY() >= 0 && position.getY() < ARENA_HEIGHT;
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

            public void setPosition(Point position) {
                this.position = position;
            }

            public void setDirection(Direction direction) {
                this.direction = direction;
            }

            public void takeDamage() {
                this.health--;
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
            public boolean equals(Object obj) {
                if (this == obj) return true;
                if (obj == null || getClass() != obj.getClass()) return false;
                Point point = (Point) obj;
                return x == point.x && y == point.y;
            }

            @Override
            public int hashCode() {
                return 31 * x + y;
            }
        }

        public static enum Direction {
            NORTH, EAST, SOUTH, WEST
        }
    }
}