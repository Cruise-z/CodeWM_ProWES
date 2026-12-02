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
        private static final Map<Integer, Point> OBSTACLE_POSITIONS = Map.of(
            0, new Point(1, 2),
            1, new Point(3, 3),
            2, new Point(0, 5)
        );
        
        private int winnerId;
        private final List<Tank> tanks;
        private final List<Projectile> projectiles;

        public Arena() {
            tanks = new ArrayList<>();
            projectiles = new ArrayList<>();
            reset();
        }

        public void reset() {
            winnerId = -1;
            tanks.clear();
            projectiles.clear();
            tanks.add(new Tank(1, new Point(1, 1), Direction.EAST));
            tanks.add(new Tank(2, new Point(5, 1), Direction.WEST));
        }

        public void resetWithSeed(long seed) {
            // This implementation does not actually use seed for anything since the default fixture is deterministic.
            // It's included to match the API contract.
            reset();
        }

        public void turnLeft(int tankId) {
            Tank tank = getTank(tankId);
            if (tank != null) {
                Direction newDirection = tank.getDirection().turnLeft();
                tank.setDirection(newDirection);
            }
        }

        public void turnRight(int tankId) {
            Tank tank = getTank(tankId);
            if (tank != null) {
                Direction newDirection = tank.getDirection().turnRight();
                tank.setDirection(newDirection);
            }
        }

        public void moveForward(int tankId) {
            Tank tank = getTank(tankId);
            if (tank != null) {
                Point newPos = calculateNextPosition(tank.getX(), tank.getY(), tank.getDirection());
                if (!isWithinBounds(newPos) || isObstacle(newPos.x, newPos.y)) {
                    return;
                }
                tank.setPosition(newPos.x, newPos.y);
            }
        }

        public void fire(int tankId) {
            Tank tank = getTank(tankId);
            if (tank != null) {
                Point projectilePos = calculateNextPosition(tank.getX(), tank.getY(), tank.getDirection());
                if (isWithinBounds(projectilePos) && !isObstacle(projectilePos.x, projectilePos.y)) {
                    projectiles.add(new Projectile(tank.getId(), projectilePos, tank.getDirection()));
                }
            }
        }

        public void tick() {
            // Move all projectiles and handle collisions
            projectiles.removeIf(projectile -> {
                Point newPos = calculateNextPosition(projectile.getX(), projectile.getY(), projectile.getDirection());
                if (!isWithinBounds(newPos)) {
                    return true;
                }
                if (isObstacle(newPos.x, newPos.y)) {
                    return true;
                }
                for (Tank tank : tanks) {
                    if (tank.getId() != projectile.getOwnerId()) {
                        if (tank.getX() == newPos.x && tank.getY() == newPos.y) {
                            // Collision detected
                            tank.takeDamage();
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
                }
                projectile.setPosition(newPos.x, newPos.y);
                return false;
            });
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
            return OBSTACLE_POSITIONS.containsValue(new Point(x, y));
        }

        private boolean isWithinBounds(Point pos) {
            return pos.x >= 0 && pos.x < WIDTH && pos.y >= 0 && pos.y < HEIGHT;
        }

        private Point calculateNextPosition(int startX, int startY, Direction direction) {
            switch (direction) {
                case NORTH:
                    return new Point(startX, startY - 1);
                case SOUTH:
                    return new Point(startX, startY + 1);
                case EAST:
                    return new Point(startX + 1, startY);
                case WEST:
                    return new Point(startX - 1, startY);
                default:
                    throw new IllegalArgumentException("Unknown direction");
            }
        }

        private static class Point {
            int x;
            int y;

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
            private int health;
            private Direction direction;

            Tank(int id, Point pos, Direction direction) {
                this.id = id;
                this.x = pos.x;
                this.y = pos.y;
                this.health = 2;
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

            public void setPosition(int newX, int newY) {
                this.x = newX;
                this.y = newY;
            }

            public Main.Direction getDirection() {
                return direction;
            }

            public void setDirection(Main.Direction newDirection) {
                this.direction = newDirection;
            }

            public int getHealth() {
                return health;
            }

            public boolean isAlive() {
                return health > 0;
            }

            public void takeDamage() {
                health -= 1;
            }
        }

        public static class Projectile {
            private final int ownerId;
            private int x;
            private int y;
            private final Direction direction;

            Projectile(int ownerId, Point pos, Direction direction) {
                this.ownerId = ownerId;
                this.x = pos.x;
                this.y = pos.y;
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

            public void setPosition(int newX, int newY) {
                this.x = newX;
                this.y = newY;
            }

            public Main.Direction getDirection() {
                return direction;
            }
        }

        public enum Direction {
            NORTH,
            EAST,
            SOUTH,
            WEST;

            public Main.Direction turnLeft() {
                switch (this) {
                    case NORTH:
                        return WEST;
                    case WEST:
                        return SOUTH;
                    case SOUTH:
                        return EAST;
                    case EAST:
                    default:
                        return NORTH;
                }
            }

            public Main.Direction turnRight() {
                switch (this) {
                    case NORTH:
                        return EAST;
                    case EAST:
                        return SOUTH;
                    case SOUTH:
                        return WEST;
                    case WEST:
                    default:
                        return NORTH;
                }
            }
        }
    }
}