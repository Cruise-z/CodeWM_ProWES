import java.util.*;
import java.util.stream.Collectors;

public class Main {

    public static void main(String[] args) {
        new Arena(); // Constructs a fresh Arena and returns immediately without I/O or external effects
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
            resetWithSeed(0); // Using seed 0 for non-reproducible default reset
        }

        public void resetWithSeed(long seed) {
            // For simplicity, seed is not used in the default fixture setup
            winnerId = -1;
            tanks = Arrays.asList(
                    new Tank(1, 1, 1, Direction.EAST, 2),
                    new Tank(2, 5, 1, Direction.WEST, 2)
            );
            projectiles = new ArrayList<>();
        }

        public void turnLeft(int tankId) {
            Tank tank = getTank(tankId);
            if (tank != null) {
                tank.setDirection(turnLeftHelper(tank.getDirection()));
            }
        }

        public void turnRight(int tankId) {
            Tank tank = getTank(tankId);
            if (tank != null) {
                tank.setDirection(turnRightHelper(tank.getDirection()));
            }
        }

        public void moveForward(int tankId) {
            Tank tank = getTank(tankId);
            if (tank == null) return;

            Point newPosition = nextPosition(tank.getPosition(), tank.getDirection());
            if (!isWithinBounds(newPosition) || isObstacle(newPosition.getX(), newPosition.getY())) {
                return; // Do not move if out of bounds or blocked by an obstacle
            }
            tank.setPosition(newPosition.getX(), newPosition.getY());
        }

        public void fire(int tankId) {
            Tank tank = getTank(tankId);
            if (tank == null) return;

            Point newPosition = nextPosition(tank.getPosition(), tank.getDirection());
            if (isWithinBounds(newPosition) && !isObstacle(newPosition.getX(), newPosition.getY())) {
                projectiles.add(new Projectile(tank.getId(), newPosition.getX(), newPosition.getY(), tank.getDirection()));
            }
        }

        public void tick() {
            List<Projectile> remainingProjectiles = new ArrayList<>();
            for (Projectile projectile : projectiles) {
                Point newPosition = nextPosition(projectile.getPosition(), projectile.getDirection());
                if (isWithinBounds(newPosition) && !isObstacle(newPosition.getX(), newPosition.getY())) {
                    Tank hitTank = tanks.stream()
                            .filter(t -> t.getX() == newPosition.getX() && t.getY() == newPosition.getY())
                            .findFirst()
                            .orElse(null);

                    if (hitTank != null) {
                        hitTank.setHealth(hitTank.getHealth() - 1);
                        if (hitTank.getHealth() <= 0) {
                            hitTank.destroy();
                            if (tanks.size() == 1) {
                                winnerId = tanks.get(0).getId();
                            }
                        }
                    } else {
                        projectile.setPosition(newPosition.getX(), newPosition.getY());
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
            return tanks.stream()
                    .filter(t -> t.getId() == tankId)
                    .findFirst()
                    .orElse(null);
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

        private Point nextPosition(Point current, Direction direction) {
            return switch (direction) {
                case NORTH -> new Point(current.getX(), current.getY() - 1);
                case EAST -> new Point(current.getX() + 1, current.getY());
                case SOUTH -> new Point(current.getX(), current.getY() + 1);
                case WEST -> new Point(current.getX() - 1, current.getY());
            };
        }

        private boolean isWithinBounds(Point point) {
            return point.getX() >= 0 && point.getX() < ARENA_WIDTH &&
                   point.getY() >= 0 && point.getY() < ARENA_HEIGHT;
        }

        private Direction turnLeftHelper(Direction direction) {
            return switch (direction) {
                case NORTH -> Direction.WEST;
                case EAST -> Direction.NORTH;
                case SOUTH -> Direction.EAST;
                case WEST -> Direction.SOUTH;
            };
        }

        private Direction turnRightHelper(Direction direction) {
            return switch (direction) {
                case NORTH -> Direction.EAST;
                case EAST -> Direction.SOUTH;
                case SOUTH -> Direction.WEST;
                case WEST -> Direction.NORTH;
            };
        }

        public record Tank(int id, int x, int y, Direction direction, int health) {
            public Tank(int id, int x, int y, Direction direction, int health) {
                this.id = id;
                this.x = x;
                this.y = y;
                this.direction = direction;
                this.health = health;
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

            public void destroy() {
                setHealth(0);
            }

            public void setHealth(int health) {
                this.health = health;
            }

            public void setPosition(int x, int y) {
                this.x = x;
                this.y = y;
            }

            public void setDirection(Direction direction) {
                this.direction = direction;
            }
        }

        public record Projectile(int ownerId, int x, int y, Direction direction) {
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

            public Direction getDirection() {
                return direction;
            }

            public void setPosition(int x, int y) {
                this.x = x;
                this.y = y;
            }
        }

        public record Point(int x, int y) {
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

    public enum Direction {
        NORTH, EAST, SOUTH, WEST
    }
}