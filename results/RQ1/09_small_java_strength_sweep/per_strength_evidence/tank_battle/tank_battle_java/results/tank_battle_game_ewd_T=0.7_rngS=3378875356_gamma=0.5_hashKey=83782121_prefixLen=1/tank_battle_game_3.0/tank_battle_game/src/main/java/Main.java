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
                Point newPosition = nextPosition(tank.getX(), tank.getY(), tank.getDirection());
                if (!isObstacle(newPosition.x, newPosition.y) && isValidPosition(newPosition.x, newPosition.y)) {
                    tank.setPosition(newPosition.x, newPosition.y);
                }
            }
        }

        public void fire(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank != null) {
                Point newPosition = nextPosition(tank.getX(), tank.getY(), tank.getDirection());
                if (isValidPosition(newPosition.x, newPosition.y) && !isObstacle(newPosition.x, newPosition.y)) {
                    projectiles.add(new Projectile(tank.getId(), newPosition.x, newPosition.y, tank.getDirection()));
                }
            }
        }

        public void tick() {
            List<Projectile> projectilesToRemove = new ArrayList<>();
            for (Projectile projectile : projectiles) {
                Point newPosition = nextPosition(projectile.getX(), projectile.getY(), projectile.getDirection());
                if (isValidPosition(newPosition.x, newPosition.y)) {
                    Tank targetTank = getTankAtPosition(newPosition.x, newPosition.y);
                    if (targetTank != null) {
                        targetTank.takeDamage();
                        if (!targetTank.isAlive()) {
                            setWinner(targetTank.getOpponentId());
                        }
                        projectilesToRemove.add(projectile);
                    } else if (isObstacle(newPosition.x, newPosition.y)) {
                        projectilesToRemove.add(projectile);
                    } else {
                        projectile.setPosition(newPosition.x, newPosition.y);
                    }
                } else {
                    projectilesToRemove.add(projectile);
                }
            }
            projectiles.removeAll(projectilesToRemove);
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

        private boolean isValidPosition(int x, int y) {
            return x >= 0 && x < ARENA_WIDTH && y >= 0 && y < ARENA_HEIGHT;
        }

        private Point nextPosition(int x, int y, Direction direction) {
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

        private Tank getTankById(int tankId) {
            return tanks.stream()
                .filter(t -> t.getId() == tankId)
                .findFirst()
                .orElse(null);
        }

        private Tank getTankAtPosition(int x, int y) {
            return tanks.stream()
                .filter(t -> t.getX() == x && t.getY() == y)
                .findFirst()
                .orElse(null);
        }

        private void setWinner(int tankId) {
            if (winnerId == -1) {
                winnerId = tankId;
            }
        }

        public static class Point {
            public final int x;
            public final int y;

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
                return Objects.hash(x, y);
            }
        }

        public static class Tank {
            private final int id;
            private final int startX;
            private final int startY;
            private final int maxHealth;
            private int health;
            private int x;
            private int y;
            private Direction direction;

            public Tank(int id, int startX, int startY, int startHealth, int maxHealth, Direction startDirection) {
                this.id = id;
                this.startX = startX;
                this.startY = startY;
                this.maxHealth = maxHealth;
                this.health = startHealth;
                this.x = startX;
                this.y = startY;
                this.direction = startDirection;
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

            public int getOpponentId() {
                return (id == 1) ? 2 : 1;
            }

            public void setPosition(int x, int y) {
                this.x = x;
                this.y = y;
            }

            public void setDirection(Direction direction) {
                this.direction = direction;
            }

            public void takeDamage() {
                health = Math.max(0, health - 1);
            }
        }

        public static class Projectile {
            private final int ownerId;
            private int x;
            private int y;
            private final Direction direction;

            public Projectile(int ownerId, int startX, int startY, Direction startDirection) {
                this.ownerId = ownerId;
                this.x = startX;
                this.y = startY;
                this.direction = startDirection;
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

            public void setPosition(int x, int y) {
                this.x = x;
                this.y = y;
            }
        }

        public enum Direction {
            NORTH, EAST, SOUTH, WEST
        }
    }
}