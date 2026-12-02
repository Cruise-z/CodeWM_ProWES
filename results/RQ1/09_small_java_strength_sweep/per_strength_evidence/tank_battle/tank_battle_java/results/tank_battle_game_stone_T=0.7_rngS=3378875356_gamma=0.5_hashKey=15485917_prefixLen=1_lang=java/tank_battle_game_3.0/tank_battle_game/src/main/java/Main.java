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
        
        private int winnerId;
        private final List<Tank> tanks;
        private final List<Projectile> projectiles;
        private final Map<Integer, Tank> tankMap;

        public Arena() {
            this.tanks = new ArrayList<>();
            this.projectiles = new ArrayList<>();
            this.tankMap = new EnumMap<>(Integer.class);
            reset();
        }

        public void reset() {
            winnerId = -1;
            tanks.clear();
            projectiles.clear();

            // Initialize two tanks
            tanks.add(new Tank(1, new Point(1, 1), Direction.EAST, 2));
            tanks.add(new Tank(2, new Point(5, 1), Direction.WEST, 2));

            // Populate the tankMap for quick access
            for (Tank tank : tanks) {
                tankMap.put(tank.getId(), tank);
            }
        }

        public void resetWithSeed(long seed) {
            // This implementation does not use seed for simplicity as per the task description
            reset();
        }

        public void turnLeft(int tankId) {
            Tank tank = tankMap.get(tankId);
            if (tank != null) {
                Direction newDirection = switch (tank.getDirection()) {
                    case NORTH -> Direction.WEST;
                    case WEST -> Direction.SOUTH;
                    case SOUTH -> Direction.EAST;
                    case EAST -> Direction.NORTH;
                };
                tank.setDirection(newDirection);
            }
        }

        public void turnRight(int tankId) {
            Tank tank = tankMap.get(tankId);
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
            Tank tank = tankMap.get(tankId);
            if (tank == null) {
                return;
            }

            Point newPosition = calculateNewPosition(tank.getX(), tank.getY(), tank.getDirection());
            if (!isInBounds(newPosition) || isObstacle(newPosition.x, newPosition.y)) {
                return;
            }

            tank.setPosition(newPosition.x, newPosition.y);
        }

        public void fire(int tankId) {
            Tank tank = tankMap.get(tankId);
            if (tank == null) {
                return;
            }

            Point projectilePosition = calculateNewPosition(tank.getX(), tank.getY(), tank.getDirection());
            if (isInBounds(projectilePosition) && !isObstacle(projectilePosition.x, projectilePosition.y)) {
                Projectile projectile = new Projectile(tank.getId(), projectilePosition.x, projectilePosition.y, tank.getDirection());
                projectiles.add(projectile);
            }
        }

        public void tick() {
            List<Projectile> toRemove = new ArrayList<>();
            for (Projectile projectile : projectiles) {
                Point newPosition = calculateNewPosition(projectile.getX(), projectile.getY(), projectile.getDirection());
                if (!isInBounds(newPosition) || isObstacle(newPosition.x, newPosition.y)) {
                    toRemove.add(projectile);
                    continue;
                }

                Tank hitTank = getTankAt(newPosition.x, newPosition.y);
                if (hitTank != null) {
                    hitTank.takeDamage(1);
                    if (!hitTank.isAlive()) {
                        winnerId = projectile.getOwnerId();
                    }
                    toRemove.add(projectile);
                } else {
                    projectile.setPosition(newPosition.x, newPosition.y);
                }
            }

            projectiles.removeAll(toRemove);
        }

        public List<Tank> getTanks() {
            return Collections.unmodifiableList(tanks);
        }

        public Tank getTank(int tankId) {
            return tankMap.get(tankId);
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

        private Point calculateNewPosition(int x, int y, Direction direction) {
            return switch (direction) {
                case NORTH -> new Point(x, y - 1);
                case EAST -> new Point(x + 1, y);
                case SOUTH -> new Point(x, y + 1);
                case WEST -> new Point(x - 1, y);
            };
        }

        private boolean isInBounds(Point point) {
            return isInBounds(point.x, point.y);
        }

        private boolean isInBounds(int x, int y) {
            return x >= 0 && x < WIDTH && y >= 0 && y < HEIGHT;
        }

        private Tank getTankAt(int x, int y) {
            for (Tank tank : tanks) {
                if (tank.getX() == x && tank.getY() == y) {
                    return tank;
                }
            }
            return null;
        }

        private static class Point {
            final int x;
            final int y;

            Point(int x, int y) {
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
                int result = Integer.hashCode(x);
                result = 31 * result + Integer.hashCode(y);
                return result;
            }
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

            public void setPosition(int x, int y) {
                this.x = x;
                this.y = y;
            }

            public void setDirection(Direction direction) {
                this.direction = direction;
            }

            public void takeDamage(int damage) {
                this.health -= damage;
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
        }

        public static class Projectile {
            private final int ownerId;
            private int x;
            private int y;
            private final Direction direction;

            public Projectile(int ownerId, int x, int y, Direction direction) {
                this.ownerId = ownerId;
                this.x = x;
                this.y = y;
                this.direction = direction;
            }

            public void setPosition(int x, int y) {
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

        public enum Direction {
            NORTH, EAST, SOUTH, WEST
        }
    }
}