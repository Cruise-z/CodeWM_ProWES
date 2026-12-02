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
            // For simplicity, seed is ignored as no randomness is used.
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
                tank.turnLeft();
            }
        }

        public void turnRight(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank != null) {
                tank.turnRight();
            }
        }

        public void moveForward(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank != null) {
                Point newPosition = calculateNewPosition(tank.getPosition(), tank.getDirection());
                if (!OBSTACLES.contains(newPosition) && isValidPosition(newPosition)) {
                    tank.setPosition(newPosition);
                }
            }
        }

        public void fire(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank != null) {
                Point newPosition = calculateNewPosition(tank.getPosition(), tank.getDirection());
                if (!OBSTACLES.contains(newPosition) && isValidPosition(newPosition)) {
                    projectiles.add(new Projectile(tank.getId(), newPosition, tank.getDirection()));
                }
            }
        }

        public void tick() {
            List<Projectile> activeProjectiles = new ArrayList<>(projectiles);
            projectiles.clear();
            for (Projectile projectile : activeProjectiles) {
                Point newPosition = calculateNewPosition(projectile.getPosition(), projectile.getDirection());
                if (isValidPosition(newPosition) && !OBSTACLES.contains(newPosition)) {
                    projectile.setPosition(newPosition);

                    Tank targetTank = tanks.stream()
                        .filter(tank -> tank.getId() != projectile.getOwnerId())
                        .filter(tank -> tank.getPosition().equals(newPosition))
                        .findFirst()
                        .orElse(null);

                    if (targetTank != null) {
                        targetTank.takeDamage();
                        if (!targetTank.isAlive()) {
                            tanks.remove(targetTank);
                            if (tanks.size() == 1) {
                                winnerId = tanks.get(0).getId();
                            }
                        }
                    } else {
                        projectiles.add(projectile);
                    }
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

        private boolean isValidPosition(Point position) {
            return position.getX() >= 0 && position.getX() < ARENA_WIDTH &&
                   position.getY() >= 0 && position.getY() < ARENA_HEIGHT;
        }

        private Point calculateNewPosition(Point currentPosition, Direction direction) {
            switch (direction) {
                case NORTH:
                    return new Point(currentPosition.getX(), currentPosition.getY() - 1);
                case EAST:
                    return new Point(currentPosition.getX() + 1, currentPosition.getY());
                case SOUTH:
                    return new Point(currentPosition.getX(), currentPosition.getY() + 1);
                case WEST:
                    return new Point(currentPosition.getX() - 1, currentPosition.getY());
                default:
                    throw new IllegalArgumentException("Invalid direction");
            }
        }

        private Tank getTankById(int tankId) {
            return tanks.stream()
                        .filter(tank -> tank.getId() == tankId)
                        .findFirst()
                        .orElse(null);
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

        public void turnLeft() {
            direction = direction.rotateLeft();
        }

        public void turnRight() {
            direction = direction.rotateRight();
        }

        public void setPosition(Point position) {
            this.position = position;
        }

        public void takeDamage() {
            health--;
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

    public static enum Direction {
        NORTH, EAST, SOUTH, WEST;

        public Direction rotateLeft() {
            return switch (this) {
                case NORTH -> WEST;
                case EAST -> NORTH;
                case SOUTH -> EAST;
                case WEST -> SOUTH;
            };
        }

        public Direction rotateRight() {
            return switch (this) {
                case NORTH -> EAST;
                case EAST -> SOUTH;
                case SOUTH -> WEST;
                case WEST -> NORTH;
            };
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
}