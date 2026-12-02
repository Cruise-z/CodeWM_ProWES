import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public class Main {

    public static void main(String[] args) {
        // Constructs a new Arena and returns immediately without I/O or external effects.
        new Arena();
    }

    public static class Arena {
        private static final int ARENA_WIDTH = 7;
        private static final int ARENA_HEIGHT = 7;
        private static final Map<Integer, Point> OBSTACLES = Map.of(
                1, new Point(1, 2),
                2, new Point(3, 3),
                3, new Point(0, 5)
        );
        private List<Tank> tanks;
        private List<Projectile> projectiles;
        private int winnerId;
        private long seed; // Seed for reproducibility, unused in this simple implementation

        public Arena() {
            reset();
        }

        public void reset() {
            tanks = new ArrayList<>();
            tanks.add(new Tank(1, new Point(1, 1), Direction.EAST));
            tanks.add(new Tank(2, new Point(5, 1), Direction.WEST));
            projectiles = new ArrayList<>();
            winnerId = -1;
            seed = 0L;
        }

        public void resetWithSeed(long seed) {
            reset();
            this.seed = seed;
        }

        public void turnLeft(int tankId) {
            Tank tank = findTankById(tankId);
            if (tank != null) {
                tank.setDirection(tank.getDirection().prev());
            }
        }

        public void turnRight(int tankId) {
            Tank tank = findTankById(tankId);
            if (tank != null) {
                tank.setDirection(tank.getDirection().next());
            }
        }

        public void moveForward(int tankId) {
            Tank tank = findTankById(tankId);
            if (tank != null) {
                Point nextPosition = calculateNextPosition(tank);
                if (!isObstacle(nextPosition.getX(), nextPosition.getY()) && isValidPosition(nextPosition)) {
                    tank.setPosition(nextPosition);
                }
            }
        }

        public void fire(int tankId) {
            Tank tank = findTankById(tankId);
            if (tank != null) {
                Point nextPosition = calculateNextPosition(tank);
                if (!isObstacle(nextPosition.getX(), nextPosition.getY()) && isValidPosition(nextPosition)) {
                    projectiles.add(new Projectile(tankId, nextPosition, tank.getDirection()));
                }
            }
        }

        public void tick() {
            for (Projectile projectile : new ArrayList<>(projectiles)) {
                Point newPosition = new Point(projectile.getX(), projectile.getY());
                switch (projectile.getDirection()) {
                    case NORTH:
                        newPosition.setY(newPosition.getY() - 1);
                        break;
                    case EAST:
                        newPosition.setX(newPosition.getX() + 1);
                        break;
                    case SOUTH:
                        newPosition.setY(newPosition.getY() + 1);
                        break;
                    case WEST:
                        newPosition.setX(newPosition.getX() - 1);
                        break;
                }

                if (!isValidPosition(newPosition) || isObstacle(newPosition.getX(), newPosition.getY())) {
                    projectiles.remove(projectile);
                } else {
                    projectile.setPosition(newPosition);

                    for (Tank tank : tanks) {
                        if (tank.getId() != projectile.getOwnerId() &&
                                tank.getX() == newPosition.getX() &&
                                tank.getY() == newPosition.getY()) {
                            projectiles.remove(projectile);
                            tank.takeDamage(1);
                            if (!tank.isAlive()) {
                                winnerId = projectile.getOwnerId();
                                tanks.remove(tank);
                            }
                            break;
                        }
                    }
                }
            }
        }

        public List<Tank> getTanks() {
            return Collections.unmodifiableList(tanks);
        }

        public Tank getTank(int tankId) {
            return findTankById(tankId);
        }

        public List<Projectile> getProjectiles() {
            return Collections.unmodifiableList(projectiles);
        }

        public int getWinnerId() {
            return winnerId;
        }

        public boolean isObstacle(int x, int y) {
            return OBSTACLES.values().contains(new Point(x, y));
        }

        private Tank findTankById(int tankId) {
            for (Tank tank : tanks) {
                if (tank.getId() == tankId) {
                    return tank;
                }
            }
            return null;
        }

        private Point calculateNextPosition(Tank tank) {
            int x = tank.getX();
            int y = tank.getY();
            switch (tank.getDirection()) {
                case NORTH:
                    return new Point(x, y - 1);
                case EAST:
                    return new Point(x + 1, y);
                case SOUTH:
                    return new Point(x, y + 1);
                case WEST:
                    return new Point(x - 1, y);
            }
            return new Point(x, y);
        }

        private boolean isValidPosition(Point point) {
            return point.getX() >= 0 && point.getX() < ARENA_WIDTH &&
                   point.getY() >= 0 && point.getY() < ARENA_HEIGHT;
        }
    }

    public static class Tank {
        private final int id;
        private Point position;
        private Direction direction;
        private int health;

        public Tank(int id, Point position, Direction direction) {
            this.id = id;
            this.position = position;
            this.direction = direction;
            this.health = 2;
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
            health -= damage;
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
        NORTH, EAST, SOUTH, WEST;

        public Direction next() {
            return values()[(ordinal() + 1) % values().length];
        }

        public Direction prev() {
            return values()[(ordinal() - 1 + values().length) % values().length];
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
            return 31 * x + y;
        }
    }
}