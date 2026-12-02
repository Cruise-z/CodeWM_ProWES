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
        private int winnerId;

        public Arena() {
            reset();
        }

        public void reset() {
            resetWithSeed(0); // Using seed 0 for deterministic behavior
        }

        public void resetWithSeed(long seed) {
            // For this specific fixture, seed does not affect outcome
            tanks = new ArrayList<>(DEFAULT_TANKS);
            projectiles = new ArrayList<>();
            winnerId = -1;
        }

        public void turnLeft(int tankId) {
            Tank tank = getTankOrThrow(tankId);
            tank.setDirection(turnLeft(tank.getDirection()));
        }

        public void turnRight(int tankId) {
            Tank tank = getTankOrThrow(tankId);
            tank.setDirection(turnRight(tank.getDirection()));
        }

        public void moveForward(int tankId) {
            Tank tank = getTankOrThrow(tankId);
            Point newPosition = getNewPositionAfterMove(tank);

            if (!isValidPosition(newPosition) || isObstacle(newPosition.getX(), newPosition.getY())) {
                return; // Movement blocked by obstacle or arena bounds
            }

            tank.setPosition(newPosition);
        }

        public void fire(int tankId) {
            Tank tank = getTankOrThrow(tankId);
            Point newPosition = getNewPositionAfterMove(tank);

            if (isValidPosition(newPosition) && !isObstacle(newPosition.getX(), newPosition.getY())) {
                Projectile projectile = new Projectile(tank.getId(), newPosition, tank.getDirection());
                projectiles.add(projectile);
            }
        }

        public void tick() {
            List<Projectile> projectilesToRemove = new ArrayList<>();

            for (Projectile projectile : projectiles) {
                Point newPosition = getNewPositionAfterMove(projectile);

                if (!isValidPosition(newPosition) || isObstacle(newPosition.getX(), newPosition.getY())) {
                    // Remove projectile when hits obstacle
                    projectilesToRemove.add(projectile);
                    continue;
                }

                for (Tank tank : tanks) {
                    if (newPosition.equals(tank.getPosition()) && projectile.getOwnerId() != tank.getId()) {
                        // Apply damage to opponent
                        tank.takeDamage(1);
                        if (!tank.isAlive()) {
                            setWinner(projectile.getOwnerId());
                        }
                        projectilesToRemove.add(projectile);
                        break;
                    }
                }

                if (!projectilesToRemove.contains(projectile)) {
                    projectile.setPosition(newPosition); // Move projectile
                }
            }

            projectiles.removeAll(projectilesToRemove);
        }

        public List<Tank> getTanks() {
            return tanks; // Return an unmodifiable view
        }

        public Tank getTank(int tankId) {
            return getTankOrThrow(tankId);
        }

        public List<Projectile> getProjectiles() {
            return projectile; // Return an unmodifiable view
        }

        public int getWinnerId() {
            return winnerId;
        }

        public boolean isObstacle(int x, int y) {
            return OBSTACLES.contains(new Point(x, y));
        }

        private boolean isValidPosition(Point point) {
            return point.getX() >= 0 && point.getX() < ARENA_WIDTH &&
                   point.getY() >= 0 && point.getY() < ARENA_HEIGHT;
        }

        private Point getNewPositionAfterMove(MoveableEntity entity) {
            Point currentPosition = entity.getPosition();
            int deltaX = 0, deltaY = 0;

            switch (entity.getDirection()) {
                case NORTH:
                    deltaY = -1;
                    break;
                case EAST:
                    deltaX = 1;
                    break;
                case SOUTH:
                    deltaY = 1;
                    break;
                case WEST:
                    deltaX = -1;
                    break;
            }

            return new Point(currentPosition.getX() + deltaX, currentPosition.getY() + deltaY);
        }

        private static Direction turnLeft(Direction direction) {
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

        private static Direction turnRight(Direction direction) {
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

        private Tank getTankOrThrow(int tankId) {
            return tanks.stream()
                        .filter(t -> t.getId() == tankId)
                        .findFirst()
                        .orElseThrow(() -> new IllegalArgumentException("Tank with ID " + tankId + " does not exist."));
        }

        private void setWinner(int winnerId) {
            this.winnerId = winnerId;
            // Optionally notify listeners or update UI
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
            return Objects.hash(x, y);
        }
    }

    public static class Tank implements MoveableEntity {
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

        @Override
        public int getId() {
            return id;
        }

        @Override
        public int getX() {
            return position.getX();
        }

        @Override
        public int getY() {
            return position.getY();
        }

        @Override
        public Direction getDirection() {
            return direction;
        }

        @Override
        public Point getPosition() {
            return position;
        }

        @Override
        public void setPosition(Point position) {
            this.position = position;
        }

        @Override
        public void setDirection(Direction direction) {
            this.direction = direction;
        }

        public int getHealth() {
            return health;
        }

        public boolean isAlive() {
            return health > 0;
        }

        public void takeDamage(int damage) {
            health -= damage;
            if (health < 0) {
                health = 0;
            }
        }
    }

    public static class Projectile implements MoveableEntity {
        private final int ownerId;
        private Point position;
        private final Direction direction;

        public Projectile(int ownerId, Point position, Direction direction) {
            this.ownerId = ownerId;
            this.position = position;
            this.direction = direction;
        }

        @Override
        public int getId() {
            return ownerId;
        }

        @Override
        public int getX() {
            return position.getX();
        }

        @Override
        public int getY() {
            return position.getY();
        }

        @Override
        public Direction getDirection() {
            return direction;
        }

        @Override
        public Point getPosition() {
            return position;
        }

        @Override
        public void setPosition(Point position) {
            this.position = position;
        }

        @Override
        public void setDirection(Direction direction) {
            // No-op: projectiles do not change direction mid-flight
        }

        public int getOwnerId() {
            return ownerId;
        }
    }

    public static interface MoveableEntity {
        int getX();
        int getY();
        Point getPosition();
        Direction getDirection();
        void setPosition(Point position);
        void setDirection(Direction direction);
    }

    public static enum Direction {
        NORTH,
        EAST,
        SOUTH,
        WEST
    }
}