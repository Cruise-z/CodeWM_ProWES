import java.util.*;
import java.util.stream.Collectors;

public class Main {

    public static void main(String[] args) {
        new Arena(); // Constructs a fresh Arena and returns immediately without I/O or external effects.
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
        private int winnerId;

        public Arena() {
            reset();
        }

        public void reset() {
            tanks = List.of(
                    new Tank(1, new Point(1, 1), Direction.EAST, 2),
                    new Tank(2, new Point(5, 1), Direction.WEST, 2)
            );
            projectiles = new ArrayList<>();
            winnerId = -1;
        }

        public void resetWithSeed(long seed) {
            // For this fixture, behaves the same as reset() but stores the seed for reproducibility.
            // Currently, seed usage is omitted as no randomness is involved in the provided design.
            reset();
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
                Point newPosition = nextPosition(tank.getPosition(), tank.getDirection());
                if (!isObstacle(newPosition.getX(), newPosition.getY()) && isValidPosition(newPosition.getX(), newPosition.getY())) {
                    tank.setPosition(newPosition);
                }
            }
        }

        public void fire(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank != null) {
                Point newPosition = nextPosition(tank.getPosition(), tank.getDirection());
                if (!isObstacle(newPosition.getX(), newPosition.getY()) && isValidPosition(newPosition.getX(), newPosition.getY())) {
                    Projectiles.add(new Projectile(tank.getId(), newPosition, tank.getDirection()));
                }
            }
        }

        public void tick() {
            List<Projectile> projectilesToRemove = new ArrayList<>();
            for (Projectile projectile : projectiles) {
                Point newPosition = nextPosition(projectile.getPosition(), projectile.getDirection());
                if (!isValidPosition(newPosition.getX(), newPosition.getY()) || isObstacle(newPosition.getX(), newPosition.getY())) {
                    // Hit an obstacle or went out of bounds
                    projectilesToRemove.add(projectile);
                } else {
                    Tank targetTank = getTankAtPosition(newPosition.getX(), newPosition.getY());
                    if (targetTank != null) {
                        targetTank.setHealth(targetTank.getHealth() - 1);
                        if (!targetTank.isAlive()) {
                            tanks.remove(targetTank);
                            if (tanks.size() == 1) {
                                winnerId = tanks.get(0).getId();
                            }
                        }
                        projectilesToRemove.add(projectile);
                    } else {
                        projectile.setPosition(newPosition);
                    }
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

        private Point nextPosition(Point current, Direction direction) {
            switch (direction) {
                case NORTH:
                    return new Point(current.getX(), current.getY() - 1);
                case EAST:
                    return new Point(current.getX() + 1, current.getY());
                case SOUTH:
                    return new Point(current.getX(), current.getY() + 1);
                case WEST:
                    return new Point(current.getX() - 1, current.getY());
            }
            throw new IllegalArgumentException("Invalid direction: " + direction);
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
            }
            throw new IllegalArgumentException("Invalid direction: " + direction);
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
            }
            throw new IllegalArgumentException("Invalid direction: " + direction);
        }

        private static class Point {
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
                return Objects.hash(x, y);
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

            public int getHealth() {
                return health;
            }

            public boolean isAlive() {
                return health > 0;
            }

            public void setPosition(Point position) {
                this.position = position;
            }

            public void setHealth(int health) {
                this.health = health;
            }

            public void setDirection(Direction direction) {
                this.direction = direction;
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

        public enum Direction {
            NORTH,
            EAST,
            SOUTH,
            WEST
        }
    }
}