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
                Point newPosition = getNewProjectilesAfterTick(projectile);

                if (!isValidPosition(newPosition) || isObstacle(newPosition.getX(), newPosition.getY())) {
                    // Hit an obstacle
                    continue;
                }

                if (checkForCollision(projectile.getOwnerId(), newPosition)) {
                    continue;
                }

                // Valid movement, add projectile to next frame
                newProjectiles.add(new Projectile(projectile.getOwnerId(), newPosition, projectile.getDirection()));
            }

            projectiles = newProjectiles;
            determineWinner();
        }

        private Point getNewProjectilesAfterTick(Projectile projectile) {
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

        private boolean checkForCollision(Projectile projectile) {
            return checkForCollision(projectile.getOwnerId(), projectile.getPosition());
        }

        private boolean checkForCollision(int ownerId, Point newPosition) {
            for (Tank tank : tanks) {
                if (tank.getId() != ownerId && newPosition.equals(tank.getPosition()) && tank.isAlive()) {
                    // Hit a tank
                    tank.takeDamage();
                    if (!tank.isAlive()) {
                        winnerId = tanks.stream()
                                .filter(t -> t.getId() != ownerId && t.isAlive())
                                .map(Tank::getId)
                                .findFirst();

                    }
                    return true;
                }
            }
            return false;
        }

        private void determineWinner() {
            List<Tank> aliveTanks = tanks.stream()
                    .filter(Tank::isAlive)
                    .collect(Collectors.toList());

            if (aliveTanks.size() == 1) {
                Tank winnerTank = aliveTanks.get(0);
                this.winnerId = Optional.of(winnerTank.getId());
            }
        }

        public List<Tank> getTanks() {
            return tanks;
        }

        public Tank getTank(int tankId) {
            return getTankOrThrow(tankId);
        }

        private Tank getTankOrThrow(int tankId) {
           return tanks.stream()
                    .filter(tank -> tank.getId() == tankId)
                    .findFirst()
                    .orElseThrow(() -> new IllegalArgumentException("Tank with ID: " + tankId + " does not exist."));
        }

        public List<Projectile> getProjectiles() {
            return Collections.unmodifiableList(new ArrayList<>(projectiles));
        }

        public int getWinnerId() {
            return winnerId.orElse(-1);
        }

        public boolean isObstacle(int x, int y) {
            return OBSTACLES.contains(new Point(x, y));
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
                Point that = (Point) o;
                return x == that.x && y == that.y;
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

            public void setDirection(Direction direction) {
                this.direction = direction;
            }

            public void takeDamage() {
                health = Math.max(health - 1, 0); // Reduce health but not below 0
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
        }

        public enum Direction {
            NORTH, EAST, SOUTH, WEST
        }
    }
}