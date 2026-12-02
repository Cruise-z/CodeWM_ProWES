import java.util.*;
import java.util.stream.Collectors;

class Main {

    public static void main(String[] args) {
        new Arena(); // Constructs a fresh Arena and returns immediately without I/O or external effects
    }

    public static class Arena {
        private static final int ARENA_WIDTH = 7;
        private static final int ARENA_HEIGHT = 7;
        private static final Set<Point> OBSTACLES = Collections.unmodifiableSet(new HashSet<>(Arrays.asList(
            new Point(1, 2),
            new Point(3, 3),
            new Point(0, 5)
        )));

        private List<Tank> tanks;
        private List<Projectile> projectiles;
        private Integer winnerId = null;

        public Arena() {
            reset();
        }

        public void reset() {
            tanks = Arrays.asList(
                    new Tank(1, 1, 1, Direction.EAST),
                    new Tank(2, 5, 1, Direction.WEST)
            );
            projectiles = new ArrayList<>();
            winnerId = null;
        }

        public void resetWithSeed(long seed) {
            // For this fixture, it behaves the same as reset()
            // Storing the seed would be necessary if randomness is involved in the future.
            reset();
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
            Point newPosition = nextPositionIfValid(tank.getPosition(), tank.getDirection());
            if (newPosition != null) {
                tank.setPosition(newPosition.getX(), newPosition.getY());
            }
        }

        public void fire(int tankId) {
            Tank tank = getTankOrThrow(tankId);
            Point firingPosition = nextPositionIfValid(tank.getPosition(), tank.getDirection());
            if (firingPosition != null && !OBSTACLES.contains(firingPosition)) {
                projectiles.add(new Projectile(tank.getId(), firingPosition.getX(), firingPosition.getY(), tank.getDirection()));
            }
        }

        public void tick() {
            List<Projectile> remainingProjectiles = new ArrayList<>();
            for (Projectile projectile : projectiles) {
                Point newPosition = nextPositionIfValid(projectile.getPosition(), projectile.getDirection());
                if (newPosition == null) {
                    continue; // Out of bounds, projectile is removed
                }
                if (OBSTACLES.contains(newPosition)) {
                    continue; // Hit an obstacle, projectile is removed
                }
                Tank targetTank = getTankAt(newPosition.getX(), newPosition.getY());
                if (targetTank != null) {
                    targetTank.takeDamage();
                    if (!targetTank.isAlive()) {
                        winnerId = targetTank.getOtherTankId();
                    }
                    continue; // Hit a tank, projectile is removed
                }
                remainingProjectiles.add(new Projectile(projectile.getOwnerId(), newPosition.getX(), newPosition.getY(), projectile.getDirection()));
            }
            projectiles = remainingProjectiles;
        }

        public List<Tank> getTanks() {
            return tanks.stream().map(Tank::new).collect(Collectors.toList()); // Return an unmodifiable snapshot list of all tanks
        }

        public Tank getTank(int tankId) {
            return getTankOrThrow(tankId); // Never null in the default fixture
        }

        public List<Projectile> getProjectiles() {
            return projectiles.stream().map(Projectile::new).collect(Collectors.toList()); // Return an unmodifiable snapshot list of projectiles in deterministic order of creation
        }

        public int getWinnerId() {
            return winnerId == null ? -1 : winnerId; // Returns the winning tank id when only one tank remains alive; returns -1 if no winner yet
        }

        public boolean isObstacle(int x, int y) {
            return OBSTACLES.contains(new Point(x, y)); // Returns true if the fixed obstacle map contains an obstacle at (x, y), otherwise false
        }

        private Point nextPositionIfValid(Point current, Direction direction) {
            Point newPosition = switch (direction) {
                case NORTH -> new Point(current.getX(), current.getY() - 1);
                case EAST -> new Point(current.getX() + 1, current.getY());
                case SOUTH -> new Point(current.getX(), current.getY() + 1);
                case WEST -> new Point(current.getX() - 1, current.getY());
            };
            if (newPosition.getX() < 0 || newPosition.getX() >= ARENA_WIDTH || newPosition.getY() < 0 || newPosition.getY() >= ARENA_HEIGHT) {
                return null; // Out of bounds
            }
            return newPosition;
        }

        private static Direction turnLeft(Direction direction) {
            return switch (direction) {
                case NORTH -> Direction.WEST;
                case EAST -> Direction.NORTH;
                case SOUTH -> Direction.EAST;
                case WEST -> Direction.SOUTH;
            };
        }

        private static Direction turnRight(Direction direction) {
            return switch (direction) {
                case NORTH -> Direction.EAST;
                case EAST -> Direction.SOUTH;
                case SOUTH -> Direction.WEST;
                case WEST -> Direction.NORTH;
            };
        }

        private Tank getTankOrThrow(int tankId) {
            return tanks.stream()
                    .filter(t -> t.getId() == tankId)
                    .findFirst()
                    .orElseThrow(() -> new IllegalArgumentException("Tank with ID " + tankId + " does not exist"));
        }

        private Tank getTankAt(int x, int y) {
            return tanks.stream()
                    .filter(t -> t.getX() == x && t.getY() == y)
                    .findFirst()
                    .orElse(null);
        }

        public record Tank(int id, int x, int y, Direction direction) {
            private static final int INITIAL_HEALTH = 2;
            private static final List<Integer> VALID_IDS = List.of(1, 2);

            private final int health = INITIAL_HEALTH;

            // No argument constructor needed for creating snapshots
            public Tank {}

            // Copy constructor to create a snapshot without modifying the original
            public Tank(Tank other) {
                this(other.id, other.x, other.y, other.direction);
            }

            public int getOtherTankId() {
                return (this.getId() == 1) ? 2 : 1;
            }

            public int getX() {
                return x;
            }

            public int getY() {
                return y;
            }

            public int getDirection() {
                return direction.ordinal();
            }

            public int getHealth() {
                return health;
            }

            public boolean isAlive() {
                return health > 0;
            }

            public void setPosition(int x, int y) {
                this.x = x;
                this.y = y;
            }

            public void setDirection(Direction direction) {
                this.direction = direction;
            }

            public void takeDamage() {
                // For simplicity, health can drop below zero
                // Alternatively, you can use max(health - 1, 0) to prevent negative health values
                this.health -= 1;
            }
        }

        public record Projectile(int ownerId, int x, int y, Direction direction) {
            // Copy constructor to create a snapshot without modifying the original
            public Projectile(Projectile other) {
                this(other.ownerId, other.x, other.y, other.direction);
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

            public int getDirection() {
                return direction.ordinal();
            }
        }

        public record Direction(int directionOrdinal) {
            // Enum constants mapped to integers for use in the record
            public static final Direction NORTH = new Direction(0);
            public static final Direction EAST = new Direction(1);
            public static final Direction SOUTH = new Direction(2);
            public static final Direction WEST = new Direction(3);

            // No argument constructor needed for creating snapshots
            public Direction {}
        }

        public record Point(int x, int y) {
        }
    }
}