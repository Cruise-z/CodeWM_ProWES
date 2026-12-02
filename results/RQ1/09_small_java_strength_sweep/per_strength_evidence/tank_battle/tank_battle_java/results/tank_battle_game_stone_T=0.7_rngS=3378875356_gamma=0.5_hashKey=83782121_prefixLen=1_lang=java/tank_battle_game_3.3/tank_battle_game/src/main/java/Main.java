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
            resetWithSeed(0); // Using a fixed seed for reproducibility in the default fixture.
        }

        public void resetWithSeed(long seed) {
            // Using seed for reproducibility, though not utilized in the current deterministic fixture.
            tanks = Arrays.asList(
                    new Tank(1, new Point(1, 1), Direction.EAST, 2),
                    new Tank(2, new Point(5, 1), Direction.WEST, 2)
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
                Point newPosition = calculateNextPosition(tank.getPosition(), tank.getDirection());
                if (!isObstacle(newPosition.getX(), newPosition.getY()) && isValidPosition(newPosition.getX(), newPosition.getY())) {
                    tank.setPosition(newPosition);
                }
            }
        }

        public void fire(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank != null) {
                Point newPosition = calculateNextPosition(tank.getPosition(), tank.getDirection());
                if (!isObstacle(newPosition.getX(), newPosition.getY()) && isValidPosition(newPosition.getX(), newPosition.getY())) {
                    projectiles.add(new Projectile(tank.getId(), newPosition, tank.getDirection()));
                }
            }
        }

        public void tick() {
            List<Projectile> activeProjectiles = new ArrayList<>(projectiles);
            projectiles.clear();
            for (Projectile projectile : activeProjectiles) {
                Point newPosition = calculateNextPosition(projectile.getPosition(), projectile.getDirection());
                if (isValidPosition(newPosition.getX(), newPosition.getY())) {
                    if (isObstacle(newPosition.getX(), newPosition.getY())) {
                        continue; // Projectile is removed upon collision with obstacle.
                    }
                    Tank targetTank = getTankAtPosition(newPosition.getX(), newPosition.getY());
                    if (targetTank != null) {
                        targetTank.setHealth(targetTank.getHealth() - 1);
                        if (targetTank.getHealth() <= 0) {
                            targetTank.setAlive(false);
                            updateWinner();
                        }
                        continue; // Projectile is removed upon collision with tank.
                    }
                    projectile.setPosition(newPosition);
                    projectiles.add(projectile);
                }
            }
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

        private Point calculateNextPosition(Point current, Direction direction) {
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
                    .filter(t -> t.getX() == x && t.getY() == y && t.isAlive())
                    .findFirst()
                    .orElse(null);
        }

        private void updateWinner() {
            List<Tank> aliveTanks = tanks.stream()
                    .filter(Tank::isAlive)
                    .collect(Collectors.toList());
            if (aliveTanks.size() == 1) {
                winnerId = aliveTanks.get(0).getId();
            }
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
            private boolean alive;

            public Tank(int id, Point position, Direction direction, int health) {
                this.id = id;
                this.position = position;
                this.direction = direction;
                this.health = health;
                this.alive = true;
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
                return alive;
            }

            public void setPosition(Point position) {
                this.position = position;
            }

            public void setDirection(Direction direction) {
                this.direction = direction;
            }

            public void setHealth(int health) {
                this.health = health;
            }

            public void setAlive(boolean alive) {
                this.alive = alive;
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
            NORTH, EAST, SOUTH, WEST
        }
    }
}