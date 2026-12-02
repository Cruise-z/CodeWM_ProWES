import java.util.*;
import java.util.stream.Collectors;

public class Main {

    public static void main(String[] args) {
        new Arena();
    }

    public static class Arena {
        private static final int ARENA_WIDTH = 7;
        private static final int ARENA_HEIGHT = 7;
        private static final Set<Point> OBSTACLES = Set.of(
            new Point(1, 2),
            new Point(3, 3),
            new Point(0, 5)
        );
        private List<Tank> tanks;
        private List<Projectile> projectiles;
        private int winnerId = -1;

        public Arena() {
            reset();
        }

        public void reset() {
            resetWithSeed(0);
        }

        public void resetWithSeed(long seed) {
            // For simplicity, seed is unused in this deterministic fixture.
            tanks = Arrays.asList(
                new Tank(1, 1, 1, 2, 2, Direction.EAST),
                new Tank(2, 5, 1, 5, 2, Direction.WEST)
            );
            projectiles = new ArrayList<>();
            winnerId = -1;
        }

        public void turnLeft(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank != null) {
                tank.setDirection(turnLeft(tank.getDirection()));
            }
        }

        public void turnRight(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank != null) {
                tank.setDirection(turnRight(tank.getDirection()));
            }
        }

        public void moveForward(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank != null) {
                Point newPosition = calculateNextPosition(tank);
                if (!OBSTACLES.contains(newPosition) && isValidPosition(newPosition)) {
                    tank.setPosition(newPosition.x, newPosition.y);
                }
            }
        }

        public void fire(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank != null) {
                Point newPosition = calculateNextPosition(tank);
                if (isValidPosition(newPosition) && !OBSTACLES.contains(newPosition)) {
                    projectiles.add(new Projectile(tank.getId(), newPosition.x, newPosition.y, tank.getDirection()));
                }
            }
        }

        public void tick() {
            List<Projectile> remainingProjectiles = new ArrayList<>();
            for (Projectile projectile : projectiles) {
                Point newPosition = projectile.move();
                if (isValidPosition(newPosition) && !OBSTACLES.contains(newPosition)) {
                    Tank hitTank = getTankAtPosition(newPosition);
                    if (hitTank != null) {
                        hitTank.takeDamage();
                        if (!hitTank.isAlive()) {
                            winnerId = projectile.getOwnerId() == 1 ? 2 : 1;
                        }
                    } else {
                        projectile.setPosition(newPosition.x, newPosition.y);
                        remainingProjectiles.add(projectile);
                    }
                }
            }
            projectiles = remainingProjectiles;
        }

        public List<Tank> getTanks() {
            return Collections.unmodifiableList(tanks);
        }

        public Tank getTank(int tankId) {
            return getTankById(tankId);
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

        private Tank getTankById(int tankId) {
            for (Tank tank : tanks) {
                if (tank.getId() == tankId) {
                    return tank;
                }
            }
            return null;
        }

        private Tank getTankAtPosition(Point position) {
            for (Tank tank : tanks) {
                if (tank.getX() == position.x && tank.getY() == position.y && tank.isAlive()) {
                    return tank;
                }
            }
            return null;
        }

        private Point calculateNextPosition(Tank tank) {
            Point currentPosition = new Point(tank.getX(), tank.getY());
            return currentPosition.step(tank.getDirection());
        }

        private boolean isValidPosition(Point position) {
            return position.x >= 0 && position.x < ARENA_WIDTH && position.y >= 0 && position.y < ARENA_HEIGHT;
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
                    throw new IllegalArgumentException("Invalid direction: " + direction);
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
                    throw new IllegalArgumentException("Invalid direction: " + direction);
            }
        }

        private static class Point {
            final int x;
            final int y;

            Point(int x, int y) {
                this.x = x;
                this.y = y;
            }

            Point step(Direction direction) {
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
                        throw new IllegalArgumentException("Invalid direction: " + direction);
                }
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
                return Objects.hash(x, y);
            }
        }

        public static class Tank {
            private final int id;
            private final int startX;
            private final int startY;
            private final int startHealth;
            private final Direction startDirection;
            private Point position;
            private Direction direction;
            private int health;

            Tank(int id, int startX, int startY, int startHealth, int startDirectionIndex, Direction startDirection) {
                this.id = id;
                this.startX = startX;
                this.startY = startY;
                this.startHealth = startHealth;
                this.startDirectionIndex = startDirectionIndex;
                this.startDirection = startDirection;
                this.position = new Point(startX, startY);
                this.direction = startDirection;
                this.health = startHealth;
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

            void setPosition(int x, int y) {
                this.position = new Point(x, y);
            }

            void setDirection(Direction direction) {
                this.direction = direction;
            }

            void takeDamage() {
                this.health -= 1;
            }
        }

        public static class Projectile {
            private final int ownerId;
            private Point position;
            private final Direction direction;

            Projectile(int ownerId, int startX, int startY, Direction startDirection) {
                this.ownerId = ownerId;
                this.position = new Point(startX, startY);
                this.direction = startDirection;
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

            Point move() {
                return position.step(direction);
            }

            void setPosition(int x, int y) {
                this.position = new Point(x, y);
            }
        }

        public enum Direction {
            NORTH, EAST, SOUTH, WEST
        }
    }
}