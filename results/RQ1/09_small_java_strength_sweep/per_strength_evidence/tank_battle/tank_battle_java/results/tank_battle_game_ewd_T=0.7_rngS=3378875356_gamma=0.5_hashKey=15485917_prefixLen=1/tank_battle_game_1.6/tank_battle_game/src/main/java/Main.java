import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public class Main {

    public static void main(String[] args) {
        // Constructs a fresh Arena and returns immediately without I/O or external effects.
        new Arena();
    }

    public static class Arena {
        private static final int WIDTH = 7;
        private static final int HEIGHT = 7;
        private static final Map<Integer, Point> OBSTACLE_MAP = Map.of(
            1, new Point(1, 2),
            2, new Point(3, 3),
            3, new Point(0, 5)
        );
        private static final int INITIAL_TANK_HEALTH = 2;

        private List<Tank> tanks;
        private List<Projectile> projectiles;
        private int winnerId;
        private long seed;

        public Arena() {
            reset();
        }

        public void reset() {
            tanks = new ArrayList<>();
            tanks.add(new Tank(1, new Point(1, 1), Direction.EAST, INITIAL_TANK_HEALTH));
            tanks.add(new Tank(2, new Point(5, 1), Direction.WEST, INITIAL_TANK_HEALTH));
            projectiles = new ArrayList<>();
            winnerId = -1;
        }

        public void resetWithSeed(long seed) {
            reset();
            this.seed = seed;
        }

        public void turnLeft(int tankId) {
            Tank tank = getTank(tankId);
            if (tank != null) {
                tank.setDirection(Direction.LEFT_TURN_MAP.get(tank.getDirection()));
            }
        }

        public void turnRight(int tankId) {
            Tank tank = getTank(tankId);
            if (tank != null) {
                tank.setDirection(Direction.RIGHT_TURN_MAP.get(tank.getDirection()));
            }
        }

        public void moveForward(int tankId) {
            Tank tank = getTank(tankId);
            if (tank != null) {
                Point newPosition = getNextPosition(tank);
                if (!isObstacle(newPosition.x, newPosition.y) && isValidPosition(newPosition)) {
                    tank.setPosition(newPosition);
                }
            }
        }

        private Point getNextPosition(Tank tank) {
            Point current = tank.getPosition();
            switch (tank.getDirection()) {
                case NORTH:
                    return new Point(current.x, current.y - 1);
                case EAST:
                    return new Point(current.x + 1, current.y);
                case SOUTH:
                    return new Point(current.x, current.y + 1);
                case WEST:
                    return new Point(current.x - 1, current.y);
                default:
                    throw new IllegalArgumentException("Unknown direction");
            }
        }

        private boolean isValidPosition(Point position) {
            return position.x >= 0 && position.x < WIDTH && position.y >= 0 && position.y < HEIGHT;
        }

        public void fire(int tankId) {
            Tank tank = getTank(tankId);
            if (tank != null) {
                Point projectilePosition = getNextPosition(tank);
                if (!isObstacle(projectilePosition.x, projectilePosition.y) && isValidPosition(projectilePosition)) {
                    projectiles.add(new Projectile(tank.getId(), projectilePosition, tank.getDirection()));
                }
            }
        }

        public void tick() {
            List<Projectile> toRemove = new ArrayList<>();
            for (Projectile projectile : projectiles) {
                Point newPosition = getNextPosition(projectile);
                if (!isObstacle(newPosition.x, newPosition.y) && isValidPosition(newPosition)) {
                    projectile.setPosition(newPosition);
                    Tank hitTank = getTankAt(newPosition);
                    if (hitTank != null) {
                        hitTank.takeDamage(1);
                        if (!hitTank.isAlive()) {
                            winnerId = 3 - hitTank.getId(); // Winner is the other tank
                        }
                        toRemove.add(projectile);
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
            return OBSTACLE_MAP.containsValue(new Point(x, y));
        }

        private Tank getTankAt(Point position) {
            for (Tank tank : tanks) {
                if (tank.getX() == position.x && tank.getY() == position.y) {
                    return tank;
                }
            }
            return null;
        }

        private static class Point {
            private int x;
            private int y;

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

            public void setX(int x) {
                this.x = x;
            }

            public void setY(int y) {
                this.y = y;
            }

            @Override
            public boolean equals(Object o) {
                if (this == o) return true;
                if (!(o instanceof Point)) return false;
                Point point = (Point) o;
                return x == point.x && y == point.y;
            }

            @Override
            public int hashCode() {
                int result = x;
                result = 31 * result + y;
                return result;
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

            public void setDirection(Direction direction) {
                this.direction = direction;
            }

            public int getHealth() {
                return health;
            }

            public void takeDamage(int damage) {
                this.health -= damage;
            }

            public boolean isAlive() {
                return health > 0;
            }

            private void setPosition(Point position) {
                this.position = position;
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

            private void setPosition(Point position) {
                this.position = position;
            }
        }

        public enum Direction {
            NORTH, EAST, SOUTH, WEST;

            private static final Map<Direction, Direction> LEFT_TURN_MAP = Map.of(
                NORTH, WEST,
                EAST, NORTH,
                SOUTH, EAST,
                WEST, SOUTH
            );

            private static final Map<Direction, Direction> RIGHT_TURN_MAP = Map.of(
                NORTH, EAST,
                EAST, SOUTH,
                SOUTH, WEST,
                WEST, NORTH
            );
        }
    }
}