import java.util.*;
import java.util.stream.Collectors;

public class Main {

    public static void main(String[] args) {
        new Arena(); // Constructs a fresh Arena and discards it, adheres to protocol
    }

    public static class Arena {
        private static final int ARENA_WIDTH = 7;
        private static final int ARENA_HEIGHT = 7;
        private static final Set<Point> OBSTACLES = Set.of(
                new Point(1, 2),
                new Point(3, 3),
                new Point(0, 5)
        );
        private static final List<Tank> DEFAULT_TANKS = List.of(
                new Tank(1, new Point(1, 1), Direction.EAST, 2),
                new Tank(2, new Point(5, 1), Direction.WEST, 2)
        );

        private List<Tank> tanks;
        private List<Projectile> projectiles;
        private Optional<Integer> winnerId;

        public Arena() {
            reset();
        }

        public void reset() {
            resetWithSeed(0); // Using seed 0 for default reset
        }

        public void resetWithSeed(long seed) {
            // For now, seed usage is reserved for future extensions
            // Reset to default state
            tanks = new ArrayList<>(DEFAULT_TANKS);
            projectiles = new ArrayList<>();
            winnerId = Optional.empty();
        }

        public void turnLeft(int tankId) {
            Tank tank = getTankOrThrow(tankId);
            tank.setDirection(turnLeftHelper(tank.getDirection()));
        }

        public void turnRight(int tankId) {
            Tank tank = getTankOrThrow(tankId);
            tank.setDirection(turnRightHelper(tank.getDirection()));
        }

        private Direction turnLeftHelper(Direction direction) {
            switch (direction) {
                case NORTH: return Direction.WEST;
                case EAST: return Direction.NORTH;
                case SOUTH: return Direction.EAST;
                case WEST: return Direction.SOUTH;
                default: throw new IllegalArgumentException("Invalid Direction");
            }
        }

        private Direction turnRightHelper(Direction direction) {
            switch (direction) {
                case NORTH: return Direction.EAST;
                case EAST: return Direction.SOUTH;
                case SOUTH: return Direction.WEST;
                case WEST: return Direction.NORTH;
                default: throw new IllegalArgumentException("Invalid Direction");
            }
        }

        public void moveForward(int tankId) {
            Tank tank = getTankOrThrow(tankId);
            Point newPosition = getNewPositionAfterMove(tank);

            if (!isValidPosition(newPosition) || isObstacle(newPosition.getX(), newPosition.getY())) {
                // Movement blocked by obstacle or boundary
                return;
            }

            tank.setPosition(newPosition);
            checkForCollision(tank.getId());
        }

        private Point getNewPositionAfterMove(Tank tank) {
            Point currentPosition = tank.getPosition();
            Direction direction = tank.getDirection();
            switch (direction) {
                case NORTH: return new Point(currentPosition.getX(), currentPosition.getY() - 1);
                case EAST: return new Point(currentPosition.getX() + 1, currentPosition.getY());
                case SOUTH: return new Point(currentPosition.getX(), currentPosition.getY() + 1);
                case WEST: return new Point(currentPosition.getX() - 1, currentPosition.getY());
                default: throw new IllegalArgumentException("Invalid Direction");
            }
        }

        private boolean isValidPosition(Point point) {
            return point.getX() >= 0 && point.getX() < ARENA_WIDTH &&
                   point.getY() >= 0 && point.getY() < ARENA_HEIGHT;
        }

        public void fire(int tankId) {
            Tank tank = getTankOrThrow(tankId);
            Point fireDirection = getNewPositionAfterMove(tank);

            if (!isValidPosition(fireDirection) || isObstacle(fireDirection.getX(), fireDirection.getY())) {
                // Fire blocked by obstacle or boundary
                return;
            }

            projectiles.add(new Projectile(tank.getId(), fireDirection, tank.getDirection()));
        }

        public void tick() {
            List<Projectile> newProjectiles = new ArrayList<>();

            for (Projectile projectile : projectiles) {
                Point newPosition = getNewPositionAfterMove(projectile);

                if (!isValidPosition(newPosition)) {
                    // Hit arena edge, destroy the projectile
                    continue;
                }

                if (isObstacle(newPosition.getX(), newPosition.getY())) {
                    // Hit an obstacle, destroy the projectile
                    continue;
                }

                // Check for tank collision
                if (handleCollisions(newPosition, projectile)) {
                    continue;
                }

                // If nothing destroyed, move the projectile
                projectile.setPosition(newPosition);
                newProjectiles.add(projectile);
            }

            projectiles = newProjectiles;
            determineWinner();
        }

        private Point getNewPositionAfterMove(Projectile projectile) {
            Point currentPosition = projectile.getPosition();
            Direction direction = projectile.getDirection();
            switch (direction) {
                case NORTH: return new Point(currentPosition.getX(), currentPosition.getY() - 1);
                case EAST: return new Point(currentPosition.getX() + 1, currentPosition.getY());
                case SOUTH: return new Point(currentPosition.getX(), currentPosition.getY() + 1);
                case WEST: return new Point(currentPosition.getX() - 1, currentPosition.getY());
                default: throw new IllegalArgumentException("Invalid Direction");
            }
        }

        private boolean handleCollisions(Point position, Projectile projectile) {
            for (Tank tank : tanks) {
                if (tank.getId() != projectile.getOwnerId() && isSamePoint(tank.getPosition(), position)) {
                    // Apply damage to the tank
                    tank.takeDamage(1);
                    
                    if (!tank.isAlive()) {
                        winnerId = tanks.stream()
                                .filter(t -> t.getId() != tank.getId())
                                .findFirst()
                                .map(Tank::getId);
                    }

                    return true; // Indicates collision handled
                }
            }
            return false;
        }

        private boolean isObstacle(int x, int y) {
            return OBSTACLES.contains(new Point(x, y));
        }

        public List<Tank> getTanks() {
            return Collections.unmodifiableList(new ArrayList<>(tanks));
        }

        public Tank getTank(int tankId) {
            return getTankOrThrow(tankId);
        }

        private Tank getTankOrThrow(int tankId) {
            return tanks.stream()
                    .filter(t -> t.getId() == tankId)
                    .findFirst()
                    .orElseThrow(() -> new IllegalArgumentException("Tank with ID " + tankId + " does not exist."));
        }

        public List<Projectile> getProjectiles() {
            return Collections.unmodifiableList(new ArrayList<>(projectiles));
        }

        public int getWinnerId() {
            return winnerId.orElse(-1);
        }

        private void determineWinner() {
            if (tanks.size() == 1) {
                Tank winner = tanks.get(0);
                if (winnerId.map(w -> w != winner.getId()).orElse(true)) {
                    winnerId = Optional.of(winner.getId());
                }
            } else {
                winnerId = Optional.empty();
            }
        }

        private void checkForCollision(int tankId) {
            // Placeholder for any collision logic during movement if needed
        }

        private boolean isSamePoint(Point a, Point b) {
            return a.getX() == b.getX() && a.getY() == b.getY();
        }
    }

    public static class Tank {
        private final int id;
        private Point position;
        private Direction direction;
        private int health;

        public Tank(int id, Point position, Direction direction, int health) {
            this.id = id;
            this.position = Objects.requireNonNull(position);
            this.direction = Objects.requireNonNull(direction);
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
            if (this.health < 0) {
                this.health = 0;
            }
        }
    }

    public static class Projectile {
        private final int ownerId;
        private Point position;
        private final Direction direction;

        public Projectile(int ownerId, Point position, Direction direction) {
            this.ownerId = ownerId;
            this.position = Objects.requireNonNull(position);
            this.direction = Objects.requireNonNull(direction);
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
            if (!(o instanceof Point)) return false;
            Point point = (Point) o;
            return x == point.x && y == point.y;
        }

        @Override
        public int hashCode() {
            return Objects.hash(x, y);
        }
    }

    public enum Direction {
        NORTH,
        EAST,
        SOUTH,
        WEST
    }
}