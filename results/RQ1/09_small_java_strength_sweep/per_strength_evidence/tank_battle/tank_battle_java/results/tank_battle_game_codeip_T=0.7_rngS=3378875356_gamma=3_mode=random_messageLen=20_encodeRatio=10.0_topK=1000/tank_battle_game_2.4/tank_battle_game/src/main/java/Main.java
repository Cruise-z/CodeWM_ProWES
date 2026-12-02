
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
            // For this implementation, we do not use the seed since the fixture is deterministic
            reset();
        }

        public void turnLeft(int tankId) {
            Tank tank = tanksById.get(tankId);
            if (tank != null) {
                tank.setDirection(turnLeft(tank.getDirection()));
            }
        }

        public void turnRight(int tankId) {
            Tank tank = tanksById.get(tankId);
            if (tank != null) {
                tank.setDirection(turnRight(tank.getDirection()));
            }
        }

        public void moveForward(int tankId) {
            Tank tank = tanksById.get(tankId);
            if (tank == null) {
                return;
            }

            Point newPosition = move(tank.getPosition(), tank.getDirection());
            if (!isObstacle(newPosition.getX(), newPosition.getY()) && inBounds(newPosition)) {
                tank.setPosition(newPosition);
            }
        }

        public void fire(int tankId) {
            Tank tank = tanksById.get(tankId);
            if (tank == null) {
                return;
            }

            Point projectileStart = move(tank.getPosition(), tank.getDirection());
            if (!isObstacle(projectileStart.getX(), projectileStart.getY()) && inBounds(projectileStart)) {
                projectiles.add(new Projectile(tankId, projectileStart, tank.getDirection()));
            }
        }

        public void tick() {
            for (Projectile projectile : new ArrayList<>(projectiles)) {
                Point newPosition = move(projectile.getPosition(), projectile.getDirection());

                if (isObstacle(newPosition.getX(), newPosition.getY()) || !inBounds(newPosition)) {
                    projectiles.remove(projectile);
                    continue;
                }

                for (Tank tank : tanksById.values()) {
                    if (tank.getPosition().equals(newPosition) && tank.getId() != projectile.getOwnerId()) {
                        projectiles.remove(projectile);
                        tank.takeDamage();
                        if (!tank.isAlive()) {
                            winnerId = projectile.getOwnerId();
                            tanksById.remove(tank.getId());
                            tanks.remove(tank);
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

        private Point move(Point position, Direction direction) {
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

        private Direction turnLeft(Direction direction) {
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

        private Direction turnRight(Direction direction) {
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

        private boolean inBounds(Point position) {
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
                health--;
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
            NORTH, EAST, SOUTH, WEST;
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
    }
}