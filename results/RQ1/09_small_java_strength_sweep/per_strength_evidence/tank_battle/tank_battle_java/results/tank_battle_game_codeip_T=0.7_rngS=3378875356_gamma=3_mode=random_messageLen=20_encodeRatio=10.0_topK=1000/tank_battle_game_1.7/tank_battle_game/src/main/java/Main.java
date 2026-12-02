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
            // For simplicity, seed is ignored in this implementation as the fixture is deterministic.
            TANKS.get(1).setPosition(new Point(1, 1)).setDirection(Direction.EAST).setHealth(2);
            TANKS.get(2).setPosition(new Point(5, 1)).setDirection(Direction.WEST).setHealth(2);
            PROJECTILES.clear();
            winnerId = -1;
        }

        public void turnLeft(int tankId) {
            Tank tank = TANKS.get(tankId);
            if (tank != null) {
                tank.setDirection(tank.getDirection().turnLeft());
            }
        }

        public void turnRight(int tankId) {
            Tank tank = TANKS.get(tankId);
            if (tank != null) {
                tank.setDirection(tank.getDirection().turnRight());
            }
        }

        public void moveForward(int tankId) {
            Tank tank = TANKS.get(tankId);
            if (tank != null) {
                Point newPosition = calculateNewPosition(tank.getPosition(), tank.getDirection());
                if (!isObstacle(newPosition.getX(), newPosition.getY()) && inBounds(newPosition)) {
                    tank.setPosition(newPosition);
                }
            }
        }

        public void fire(int tankId) {
            Tank tank = TANKS.get(tankId);
            if (tank != null) {
                Point projectilePosition = calculateNewPosition(tank.getPosition(), tank.getDirection());
                if (!isObstacle(projectilePosition.getX(), projectilePosition.getY()) && inBounds(projectilePosition)) {
                    PROJECTILES.add(new Projectile(tankId, projectilePosition, tank.getDirection()));
                }
            }
        }

        public void tick() {
            for (Projectile projectile : new ArrayList<>(PROJECTILES)) {
                Point newPosition = calculateNewPosition(projectile.getPosition(), projectile.getDirection());
                if (!inBounds(newPosition) || isObstacle(newPosition.getX(), newPosition.getY())) {
                    PROJECTILES.remove(projectile);
                } else {
                    projectile.setPosition(newPosition);
                    for (Tank tank : TANKS.values()) {
                        if (tank.getPosition().equals(newPosition)) {
                            PROJECTILES.remove(projectile);
                            tank.setHealth(tank.getHealth() - 1);
                            if (tank.getHealth() <= 0) {
                                TANKS.remove(tank.getId());
                                if (TANKS.size() == 1) {
                                    winnerId = TANKS.values().iterator().next().getId();
                                }
                            }
                            break;
                        }
                    }
                }
            }
        }

        public List<Tank> getTanks() {
            return Collections.unmodifiableList(new ArrayList<>(TANKS.values()));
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

        private Point calculateNewPosition(Point current, Direction direction) {
            switch (direction) {
                case NORTH:
                    return new Point(current.getX(), current.getY() - 1);
                case EAST:
                    return new Point(current.getX() + 1, current.getY());
                case SOUTH:
                    return new Point(current.getX(), current.getY() + 1);
                case WEST:
                    return new Point(current.getX() - 1, current.getY());
                default:
                    throw new IllegalArgumentException("Invalid direction");
            }
        }

        private boolean inBounds(Point position) {
            return position.getX() >= 0 && position.getX() < ARENA_WIDTH &&
                   position.getY() >= 0 && position.getY() < ARENA_HEIGHT;
        }

        private static class Point {
            private final int x;
            private final int y;

            Point(int x, int y) {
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

        public static class Tank {
            private final int id;
            private Point position;
            private Direction direction;
            private int health;

            Tank(int id, Point position, Direction direction) {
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

            Tank setPosition(Point position) {
                this.position = position;
                return this;
            }

            Tank setDirection(Direction direction) {
                this.direction = direction;
                return this;
            }

            Tank setHealth(int health) {
                this.health = health;
                return this;
            }
        }

        public static class Projectile {
            private final int ownerId;
            private Point position;
            private final Direction direction;

            Projectile(int ownerId, Point position, Direction direction) {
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

            Projectile setPosition(Point position) {
                this.position = position;
                return this;
            }
        }

        public enum Direction {
            NORTH, EAST, SOUTH, WEST;

            public Direction turnLeft() {
                return switch (this) {
                    case NORTH -> WEST;
                    case EAST -> NORTH;
                    case SOUTH -> EAST;
                    case WEST -> SOUTH;
                };
            }

            public Direction turnRight() {
                return switch (this) {
                    case NORTH -> EAST;
                    case EAST -> SOUTH;
                    case SOUTH -> WEST;
                    case WEST -> NORTH;
                };
            }
        }
    }
}