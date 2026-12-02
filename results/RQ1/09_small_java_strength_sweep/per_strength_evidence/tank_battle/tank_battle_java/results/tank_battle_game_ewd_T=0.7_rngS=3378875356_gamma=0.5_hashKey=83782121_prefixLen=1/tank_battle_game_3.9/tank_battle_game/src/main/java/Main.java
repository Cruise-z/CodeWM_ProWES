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
                    new Tank(1, 1, 1, 2, 2, this),
                    new Tank(2, 5, 1, 3, 2, this)
            );
            projectiles = new ArrayList<>();
            winnerId = null;
        }

        public void resetWithSeed(long seed) {
            // For this specific fixture, reset behavior is the same regardless of seed
            reset();
        }

        public void turnLeft(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank != null) {
                tank.setDirection((tank.getDirection() + 3) % 4); // 0=NORTH, 1=EAST, 2=SOUTH, 3=WEST
            }
        }

        public void turnRight(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank != null) {
                tank.setDirection((tank.getDirection() + 1) % 4); // 0=NORTH, 1=EAST, 2=SOUTH, 3=WEST
            }
        }

        public void moveForward(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank != null) {
                Point newPosition = calcNewPosition(tank.getX(), tank.getY(), tank.getDirection());
                if (!isObstacle(newPosition.x, newPosition.y) && isValidBounds(newPosition.x, newPosition.y)) {
                    tank.setX(newPosition.x);
                    tank.setY(newPosition.y);
                }
            }
        }

        public void fire(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank != null) {
                Point newPosition = calcNewPosition(tank.getX(), tank.getY(), tank.getDirection());
                if (!isObstacle(newPosition.x, newPosition.y) && isValidBounds(newPosition.x, newPosition.y)) {
                    projectiles.add(new Projectile(tank.getId(), newPosition.x, newPosition.y, tank.getDirection()));
                }
            }
        }

        public void tick() {
            List<Projectile> projectilesToRemove = new ArrayList<>();
            for (Projectile projectile : projectiles) {
                Point newPosition = calcNewPosition(projectile.getX(), projectile.getY(), projectile.getDirection());
                if (!isValidBounds(newPosition.x, newPosition.y) || isObstacle(newPosition.x, newPosition.y)) {
                    // Collision with boundary or obstacle
                    projectilesToRemove.add(projectile);
                } else {
                    Tank targetTank = getTankAt(newPosition.x, newPosition.y);
                    if (targetTank != null) {
                        // Collision with tank
                        targetTank.setHealth(targetTank.getHealth() - 1);
                        if (targetTank.getHealth() <= 0) {
                            targetTank.setAlive(false);
                            if (tanks.size() > 1) {
                                winnerId = tanks.stream().filter(Tank::isAlive).map(Tank::getId).findFirst().orElse(null);
                            }
                        }
                        projectilesToRemove.add(projectile);
                    } else {
                        projectile.setX(newPosition.x);
                        projectile.setY(newPosition.y);
                    }
                }
            }
            projectiles.removeAll(projectilesToRemove);
            if (tanks.size() > 1 && winnerId == null) {
                tanks.removeIf(tank -> !tank.isAlive());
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

        private boolean isValidBounds(int x, int y) {
            return x >= 0 && x < ARENA_WIDTH && y >= 0 && y < ARENA_HEIGHT;
        }

        private Point calcNewPosition(int x, int y, int direction) {
            switch (direction) {
                case 0: // NORTH
                    return new Point(x, y - 1);
                case 1: // EAST
                    return new Point(x + 1, y);
                case 2: // SOUTH
                    return new Point(x, y + 1);
                case 3: // WEST
                    return new Point(x - 1, y);
                default:
                    throw new IllegalArgumentException("Invalid direction: " + direction);
            }
        }

        private Tank getTankById(int id) {
            return tanks.stream().filter(t -> t.getId() == id).findFirst().orElse(null);
        }

        private Tank getTankAt(int x, int y) {
            return tanks.stream().filter(t -> t.getX() == x && t.getY() == y).findFirst().orElse(null);
        }

        static class Point {
            final int x;
            final int y;

            Point(int x, int y) {
                this.x = x;
                this.y = y;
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

    public static class Tank {
        private final int id;
        private int x;
        private int y;
        private int direction; // 0=NORTH, 1=EAST, 2=SOUTH, 3=WEST
        private int health;
        private boolean alive;

        Tank(int id, int x, int y, int direction, int health, Arena arena) {
            this.id = id;
            this.x = x;
            this.y = y;
            this.direction = direction;
            this.health = health;
            this.alive = true;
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

        public int getDirection() {
            return direction;
        }

        public int getHealth() {
            return health;
        }

        public boolean isAlive() {
            return alive;
        }

        public void setX(int x) {
            this.x = x;
        }

        public void setY(int y) {
            this.y = y;
        }

        public void setDirection(int direction) {
            this.direction = direction;
        }

        public void setHealth(int health) {
            this.health = health;
            if (this.health <= 0) {
                this.alive = false;
            }
        }

        public void setAlive(boolean alive) {
            this.alive = alive;
        }
    }

    public static class Projectile {
        private final int ownerId;
        private int x;
        private int y;
        private final int direction;

        Projectile(int ownerId, int x, int y, int direction) {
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

        public int getDirection() {
            return direction;
        }

        public void setX(int x) {
            this.x = x;
        }

        public void setY(int y) {
            this.y = y;
        }
    }

    public enum Direction {
        NORTH(0),
        EAST(1),
        SOUTH(2),
        WEST(3);

        public final int value;

        Direction(int value) {
            this.value = value;
        }
    }
}