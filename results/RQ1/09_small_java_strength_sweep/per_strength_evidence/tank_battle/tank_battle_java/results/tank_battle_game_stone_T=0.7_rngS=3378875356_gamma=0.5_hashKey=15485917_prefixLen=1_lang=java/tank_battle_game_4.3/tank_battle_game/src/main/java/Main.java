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
            for (Tank tank : tanks) {
                tankMap.put(tank.getId(), tank);
            }
        }

        public void resetWithSeed(long seed) {
            // This implementation does not introduce randomness beyond what's necessary for the default fixture.
            // It behaves the same as reset() for the given requirements.
            reset();
        }

        public void turnLeft(int tankId) {
            Tank tank = tankMap.get(tankId);
            if (tank != null) {
                switch (tank.getDirection()) {
                    case NORTH:
                        tank.setDirection(Direction.WEST);
                        break;
                    case SOUTH:
                        tank.setDirection(Direction.EAST);
                        break;
                    case EAST:
                        tank.setDirection(Direction.NORTH);
                        break;
                    case WEST:
                        tank.setDirection(Direction.SOUTH);
                        break;
                }
            }
        }

        public void turnRight(int tankId) {
            Tank tank = tankMap.get(tankId);
            if (tank != null) {
                switch (tank.getDirection()) {
                    case NORTH:
                        tank.setDirection(Direction.EAST);
                        break;
                    case SOUTH:
                        tank.setDirection(Direction.WEST);
                        break;
                    case EAST:
                        tank.setDirection(Direction.SOUTH);
                        break;
                    case WEST:
                        tank.setDirection(Direction.NORTH);
                        break;
                }
            }
        }

        public void moveForward(int tankId) {
            Tank tank = tankMap.get(tankId);
            if (tank != null) {
                Point newPos = getNextPosition(tank.getX(), tank.getY(), tank.getDirection());
                if (!isOutOfBound(newPos.getX(), newPos.getY()) && !isObstacle(newPos.getX(), newPos.getY())) {
                    tank.setPosition(newPos.getX(), newPos.getY());
                }
            }
        }

        public void fire(int tankId) {
            Tank tank = tankMap.get(tankId);
            if (tank != null) {
                Point pos = getNextPosition(tank.getX(), tank.getY(), tank.getDirection());
                if (!isOutOfBound(pos.getX(), pos.getY()) && !isObstacle(pos.getX(), pos.getY())) {
                    projectiles.add(new Projectile(tank.getId(), pos.getX(), pos.getY(), tank.getDirection()));
                }
            }
        }

        public void tick() {
            // Move all projectiles
            projectiles.removeIf(projectile -> {
                Point newPos = getNextPosition(projectile.getX(), projectile.getY(), projectile.getDirection());
                if (isOutOfBound(newPos.getX(), newPos.getY())) {
                    return true;
                }
                if (isObstacle(newPos.getX(), newPos.getY())) {
                    return true;
                }
                // Check for collision with tanks
                for (Tank tank : tanks) {
                    if (tank.getId() != projectile.getOwnerId() && tank.isAlive() &&
                            tank.getX() == newPos.getX() && tank.getY() == newPos.getY()) {
                        tank.takeDamage(1);
                        if (!tank.isAlive()) {
                            if (tank.getId() == 1) {
                                winnerId = 2;
                            } else {
                                winnerId = 1;
                            }
                        }
                        return true;
                    }
                }
                projectile.setPosition(newPos.getX(), newPos.getY());
                return false;
            });
        }

        public List<Tank> getTanks() {
            return Collections.unmodifiableList(tanks);
        }

        public Tank getTank(int tankId) {
            return tankMap.getOrDefault(tankId, null);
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

        private boolean isOutOfBound(int x, int y) {
            return x < 0 || y < 0 || x >= WIDTH || y >= HEIGHT;
        }

        private Point getNextPosition(int currentX, int currentY, Direction direction) {
            switch (direction) {
                case NORTH:
                    return new Point(currentX, currentY - 1);
                case SOUTH:
                    return new Point(currentX, currentY + 1);
                case EAST:
                    return new Point(currentX + 1, currentY);
                case WEST:
                    return new Point(currentX - 1, currentY);
                default:
                    return new Point(currentX, currentY);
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

        public static class Tank {
            private final int id;
            private int x;
            private int y;
            private int health;
            private Direction direction;

            public Tank(int id, Point point, Direction direction, int health) {
                this.id = id;
                this.x = point.getX();
                this.y = point.getY();
                this.health = health;
                this.direction = direction;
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

            public void setPosition(int x, int y) {
                this.x = x;
                this.y = y;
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
                health -= damage;
                if (health < 0) {
                    health = 0;
                }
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

            public int getOwnerId() {
                return ownerId;
            }

            public int getX() {
                return x;
            }

            public int getY() {
                return y;
            }

            public void setPosition(int x, int y) {
                this.x = x;
                this.y = y;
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