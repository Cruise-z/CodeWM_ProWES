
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
            // For this implementation, we do not use seed since the fixture is deterministic
            reset();
        }

        public void turnLeft(int tankId) {
            Tank tank = tanksById.get(tankId);
            if (tank != null) {
                Direction newDirection = switch (tank.getDirection()) {
                    case NORTH -> Direction.WEST;
                    case EAST -> Direction.NORTH;
                    case SOUTH -> Direction.EAST;
                    case WEST -> Direction.SOUTH;
                };
                tank.setDirection(newDirection);
            }
        }

        public void turnRight(int tankId) {
            Tank tank = tanksById.get(tankId);
            if (tank != null) {
                Direction newDirection = switch (tank.getDirection()) {
                    case NORTH -> Direction.EAST;
                    case EAST -> Direction.SOUTH;
                    case SOUTH -> Direction.WEST;
                    case WEST -> Direction.NORTH;
                };
                tank.setDirection(newDirection);
            }
        }

        public void moveForward(int tankId) {
            Tank tank = tanksById.get(tankId);
            if (tank != null) {
                Point newPosition = getNextPosition(tank.getX(), tank.getY(), tank.getDirection());
                if (!isObstacle(newPosition.x, newPosition.y) && isInBounds(newPosition)) {
                    tank.setX(newPosition.x);
                    tank.setY(newPosition.y);
                }
            }
        }

        public void fire(int tankId) {
            Tank tank = tanksById.get(tankId);
            if (tank != null) {
                Point projectileStart = getNextPosition(tank.getX(), tank.getY(), tank.getDirection());
                if (!isObstacle(projectileStart.x, projectileStart.y) && isInBounds(projectileStart)) {
                    projectiles.add(new Projectile(tankId, projectileStart, tank.getDirection()));
                }
            }
        }

        public void tick() {
            List<Projectile> toRemove = new ArrayList<>();
            for (Projectile projectile : projectiles) {
                Point newPosition = getNextPosition(projectile.getX(), projectile.getY(), projectile.getDirection());
                if (isInBounds(newPosition)) {
                    if (isObstacle(newPosition.x, newPosition.y)) {
                        toRemove.add(projectile);
                    } else {
                        for (Tank tank : tanks) {
                            if (tank.getId() != projectile.getOwnerId() && tank.getX() == newPosition.x && tank.getY() == newPosition.y) {
                                tank.setHealth(tank.getHealth() - 1);
                                if (tank.getHealth() <= 0) {
                                    winnerId = projectile.getOwnerId();
                                }
                                toRemove.add(projectile);
                                break;
                            }
                        }
                        if (!toRemove.contains(projectile)) {
                            projectile.setX(newPosition.x);
                            projectile.setY(newPosition.y);
                        }
                    }
                } else {
                    toRemove.add(projectile);
                }
            }
            projectiles.removeAll(toRemove);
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
            return switch (direction) {
                case NORTH -> new Point(x, y - 1);
                case EAST -> new Point(x + 1, y);
                case SOUTH -> new Point(x, y + 1);
                case WEST -> new Point(x - 1, y);
            };
        }

        private boolean isInBounds(Point p) {
            return p.x >= 0 && p.x < ARENA_WIDTH && p.y >= 0 && p.y < ARENA_HEIGHT;
        }

        public static class Tank {
            private final int id;
            private int x;
            private int y;
            private Direction direction;
            private int health;

            public Tank(int id, Point position, Direction direction, int health) {
                this.id = id;
                this.x = position.x;
                this.y = position.y;
                this.direction = direction;
                this.health = health;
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

            public void setX(int x) {
                this.x = x;
            }

            public void setY(int y) {
                this.y = y;
            }

            public void setDirection(Direction direction) {
                this.direction = direction;
            }

            public void setHealth(int health) {
                this.health = health;
            }
        }

        public static class Projectile {
            private final int ownerId;
            private int x;
            private int y;
            private Direction direction;

            public Projectile(int ownerId, Point position, Direction direction) {
                this.ownerId = ownerId;
                this.x = position.x;
                this.y = position.y;
                this.direction = direction;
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

            public void setX(int x) {
                this.x = x;
            }

            public void setY(int y) {
                this.y = y;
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
}