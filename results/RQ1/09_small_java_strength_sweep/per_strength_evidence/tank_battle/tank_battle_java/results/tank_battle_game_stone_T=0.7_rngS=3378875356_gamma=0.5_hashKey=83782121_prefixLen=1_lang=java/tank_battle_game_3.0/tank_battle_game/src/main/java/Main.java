import java.util.*;
import java.util.stream.Collectors;

public class Main {

    public static void main(String[] args) {
        new Arena();
    }

    public static class Arena {
        private static final int ARENA_WIDTH = 7;
        private static final int ARENA_HEIGHT = 7;
        private static final Set<Point> OBSTACLES = new HashSet<>(Arrays.asList(
                new Point(1, 2),
                new Point(3, 3),
                new Point(0, 5)
        ));

        private List<Tank> tanks;
        private List<Projectile> projectiles;
        private Integer winnerId;
        private long seed; // Placeholder for future use

        public Arena() {
            reset();
        }

        public void reset() {
            tanks = Arrays.asList(
                    new Tank(1, new Point(1, 1), Direction.EAST, 2),
                    new Tank(2, new Point(5, 1), Direction.WEST, 2)
            );
            projectiles = new ArrayList<>();
            winnerId = null;
            seed = 0; // Reset seed to default value
        }

        public void resetWithSeed(long seed) {
            reset();
            this.seed = seed; // Store the seed for reproducibility
        }

        public void turnLeft(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank != null) {
                tank.setDirection(tank.getDirection().rotateLeft());
            }
        }

        public void turnRight(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank != null) {
                tank.setDirection(tank.getDirection().rotateRight());
            }
        }

        public void moveForward(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank != null) {
                Point newPosition = tank.getPosition().moveInDirection(tank.getDirection(), 1);
                if (isValidPosition(newPosition) && !isObstacle(newPosition.getX(), newPosition.getY())) {
                    tank.setPosition(newPosition);
                }
            }
        }

        public void fire(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank != null) {
                Point newProjectilePosition = tank.getPosition().moveInDirection(tank.getDirection(), 1);
                if (isValidPosition(newProjectilePosition) && !isObstacle(newProjectilePosition.getX(), newProjectilePosition.getY())) {
                    projectiles.add(new Projectile(tank.getId(), newProjectilePosition, tank.getDirection()));
                }
            }
        }

        public void tick() {
            List<Projectile> activeProjectiles = new ArrayList<>(projectiles);
            projectiles.clear();

            for (Projectile projectile : activeProjectiles) {
                Point newPosition = projectile.getPosition().moveInDirection(projectile.getDirection(), 1);
                if (isValidPosition(newPosition) && !isObstacle(newPosition.getX(), newPosition.getY())) {
                    boolean projectileRemoved = false;
                    for (Tank tank : tanks) {
                        if (tank.getId() != projectile.getOwnerId() && newPosition.equals(tank.getPosition()) && tank.isAlive()) {
                            projectileRemoved = true;
                            tank.takeDamage(1);
                            if (!tank.isAlive()) {
                                winnerId = projectile.getOwnerId();
                                tanks.remove(tank);
                            }
                            break;
                        }
                    }
                    if (!projectileRemoved) {
                        projectiles.add(new Projectile(projectile.getOwnerId(), newPosition, projectile.getDirection()));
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
            return winnerId != null ? winnerId : -1;
        }

        public boolean isObstacle(int x, int y) {
            return OBSTACLES.contains(new Point(x, y));
        }

        private boolean isValidPosition(Point point) {
            return point.getX() >= 0 && point.getX() < ARENA_WIDTH && point.getY() >= 0 && point.getY() < ARENA_HEIGHT;
        }

        private Tank getTankById(int tankId) {
            return tanks.stream()
                    .filter(tank -> tank.getId() == tankId)
                    .findFirst()
                    .orElse(null);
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

            public Point moveInDirection(Direction direction, int steps) {
                switch (direction) {
                    case NORTH:
                        return new Point(x, y - steps);
                    case EAST:
                        return new Point(x + steps, y);
                    case SOUTH:
                        return new Point(x, y + steps);
                    case WEST:
                        return new Point(x - steps, y);
                    default:
                        throw new IllegalArgumentException("Invalid direction");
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

            public void setDirection(Direction direction) {
                this.direction = direction;
            }

            public void setPosition(Point position) {
                this.position = position;
            }

            public void takeDamage(int damage) {
                this.health -= damage;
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

            public Point getPosition() {
                return position;
            }

            public void setPosition(Point position) {
                this.position = position;
            }
        }

        public enum Direction {
            NORTH, EAST, SOUTH, WEST;

            public Direction rotateLeft() {
                switch (this) {
                    case NORTH: return WEST;
                    case EAST: return NORTH;
                    case SOUTH: return EAST;
                    case WEST: return SOUTH;
                    default: throw new IllegalArgumentException("Invalid direction");
                }
            }

            public Direction rotateRight() {
                switch (this) {
                    case NORTH: return EAST;
                    case EAST: return SOUTH;
                    case SOUTH: return WEST;
                    case WEST: return NORTH;
                    default: throw new IllegalArgumentException("Invalid direction");
                }
            }
        }
    }
}