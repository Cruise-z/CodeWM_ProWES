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
            resetWithSeed(1L);
        }

        public void resetWithSeed(long seed) {
            Random rand = new Random(seed); // Using seed for reproducibility
            // Reset tanks to default positions
            tanks = DEFAULT_TANKS.stream()
                    .map(Tank::new)
                    .collect(Collectors.toList());
            projectiles = new ArrayList<>();
            winnerId = -1;
        }

        public void turnLeft(int tankId) {
            Tank tank = getMutableTankOrThrow(tankId);
            tank.setDirection(turnLeftHelper(tank.getDirection()));
        }

        public void turnRight(int tankId) {
            Tank tank = getMutableTankOrThrow(tankId);
            tank.setDirection(turnRightHelper(tank.getDirection()));
        }

        public void moveForward(int tankId) {
            Tank tank = getMutableTankOrThrow(tankId);
            Point newPosition = tank.getNewPositionAfterMove();

            if (!isValidPosition(newPosition) || isObstacle(newPosition.getX(), newPosition.getY())) {
                return; // Movement blocked by obstacle/bounds
            }

            tank.setPosition(newPosition);
        }

        public void fire(int tankId) {
            Tank tank = getMutableTankOrThrow(tankId);
            Point firePosition = tank.getNewPositionAfterMove();

            if (!isValidPosition(firePosition) || isObstacle(firePosition.getX(), firePosition.getY())) {
                return; // Fire blocked by obstacle/bounds
            }

            projectiles.add(new Projectile(firePosition, tank.getDirection(), tank.getId()));
        }

        public void tick() {
            ListIterator<Projectile> projectileIterator = projectiles.listIterator();
            while (projectileIterator.hasNext()) {
                Projectile projectile = projectileIterator.next();
                Point newPosition = projectile.getPositionAfterMove();

                if (!isValidPosition(newPosition) || isObstacle(newPosition.getX(), newPosition.getY())) {
                    projectileIterator.remove();
                    continue; // Projectile hits obstacle/bounds and is removed
                }

                for (Tank tank : tanks) {
                    if (newPosition.getX() == tank.getX() && newPosition.getY() == tank.getY()) {
                        projectileIterator.remove();
                        tank.takeDamage(1);
                        if (!tank.isAlive()) {
                            setWinnerAndEndGame(findOpponentOf(tank.getId()).getId());
                        }
                        break;
                    }
                }

                if (projectiles.contains(projectile)) {
                    projectile.setPosition(newPosition); // Only update if not removed
                }
            }
        }

        public List<Tank> getTanks() {
            return tanks.stream().map(Tank::new).collect(Collectors.toList());
        }

        public Tank getTank(int tankId) {
            return new Tank(getImmutableTankOrThrow(tankId));
        }

        public List<Projectile> getProjectiles() {
            return projectiles.stream().map(Projectile::new).collect(Collectors.toList());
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

        private Tank getMutableTankOrThrow(int tankId) {
            return tanks.stream()
                    .filter(t -> t.getId() == tankId)
                    .findFirst()
                    .orElseThrow(() -> new IllegalArgumentException("Tank with ID " + tankId + " does not exist."));
        }

        private Tank getImmutableTankOrThrow(int tankId) {
            return getMutableTankOrThrow(tankId);
        }

        private static Direction turnLeftHelper(Direction direction) {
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
                    throw new IllegalArgumentException("Invalid Direction.");
            }
        }

        private static Direction turnRightHelper(Direction direction) {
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
                    throw new IllegalArgumentException("Invalid Direction.");
            }
        }

        private void setWinnerAndEndGame(int winnerId) {
            this.winnerId = winnerId;
            projectiles.clear(); // No more projectiles in the arena after winner is determined
        }

        private Tank findOpponentOf(int tankId) {
            return tanks.stream()
                    .filter(t -> t.getId() != tankId)
                    .findFirst()
                    .orElseThrow(() -> new IllegalArgumentException("No opponent for tank ID " + tankId + " exists."));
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

        public static class Direction {
            public static final Direction NORTH = new Direction(0, -1);
            public static final Direction EAST = new Direction(1, 0);
            public static final Direction SOUTH = new Direction(0, 1);
            public static final Direction WEST = new Direction(-1, 0);

            private final int dx;
            private final int dy;

            private Direction(int dx, int dy) {
                this.dx = dx;
                this.dy = dy;
            }

            public int getDX() {
                return dx;
            }

            public int getDY() {
                return dy;
            }
        }

        public static class Tank {
            private final int id;
            private Point position;
            private Direction direction;
            private int health;

            public Tank(Tank copy) {
                this(copy.getId(), copy.getPosition(), copy.getDirection(), copy.getHealth());
            }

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

            private Point getNewPositionAfterMove() {
                return new Point(
                        getPosition().getX() + direction.getDX(),
                        getPosition().getY() + direction.getDY()
                );
            }

            private void setPosition(Point position) {
                this.position = position;
            }

            private void setDirection(Direction direction) {
                this.direction = direction;
            }

            private void takeDamage(int damage) {
                this.health -= damage;
            }

            private Point getPosition() {
                return position;
            }
        }

        public static class Projectile {
            private Point position;
            private final Direction direction;
            private final int ownerId;

            public Projectile(Projectile copy) {
                this(copy.getPosition(), copy.getDirection(), copy.getOwnerId());
            }

            public Projectile(Point position, Direction direction, int ownerId) {
                this.position = position;
                this.direction = direction;
                this.ownerId = ownerId;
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

            private Point getPositionAfterMove() {
                return new Point(
                        getPosition().getX() + direction.getDX(),
                        getPosition().getY() + direction.getDY()
                );
            }

            private void setPosition(Point position) {
                this.position = position;
            }

            private Point getPosition() {
                return position;
            }
        }
    }
}