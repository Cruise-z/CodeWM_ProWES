import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Main {

    public static class Arena {
        private static final int WIDTH = 7;
        private static final int HEIGHT = 7;
        private static final Set<Point> OBSTACLES = Set.of(
            new Point(1, 2),
            new Point(3, 3),
            new Point(0, 5)
        );
        private List<Tank> tanks;
        private List<Projectile> projectiles;
        private int winnerId;

        public Arena() {
            reset();
        }

        public void reset() {
            tanks = List.of(
                new Tank(1, 1, 1, Direction.EAST),
                new Tank(2, 5, 1, Direction.WEST)
            );
            projectiles = new ArrayList<>();
            winnerId = -1;
        }

        public void resetWithSeed(long seed) {
            // Seed is unused for this fixed fixture; retain for future expansion
            reset();
        }

        public void turnLeft(int tankId) {
            findTank(tankId).turnLeft();
        }

        public void turnRight(int tankId) {
            findTank(tankId).turnRight();
        }

        public void moveForward(int tankId) {
            Tank tank = findTank(tankId);
            Point newPosition = calculateNewPosition(tank);
            if (!isObstacle(newPosition.x, newPosition.y) && isValidPosition(newPosition)) {
                tank.setPosition(newPosition.x, newPosition.y);
            }
        }

        private Point calculateNewPosition(Tank tank) {
            Direction dir = tank.getDirection();
            switch (dir) {
                case NORTH:
                    return new Point(tank.getX(), tank.getY() - 1);
                case EAST:
                    return new Point(tank.getX() + 1, tank.getY());
                case SOUTH:
                    return new Point(tank.getX(), tank.getY() + 1);
                case WEST:
                    return new Point(tank.getX() - 1, tank.getY());
                default:
                    throw new IllegalStateException("Unknown direction");
            }
        }

        private boolean isValidPosition(Point pos) {
            return pos.x >= 0 && pos.x < WIDTH && pos.y >= 0 && pos.y < HEIGHT;
        }

        public void fire(int tankId) {
            Tank tank = findTank(tankId);
            Direction dir = tank.getDirection();
            Point projectilePos = calculateNewPosition(tank);
            if (!isObstacle(projectilePos.x, projectilePos.y) && isValidPosition(projectilePos)) {
                projectiles.add(new Projectile(tank.getId(), projectilePos.x, projectilePos.y, dir));
            }
        }

        public void tick() {
            List<Projectile> projectilesToRemove = new ArrayList<>();
            for (Projectile projectile : projectiles) {
                Point newPos = calculateNewProjectilePosition(projectile);
                if (!isValidPosition(newPos) || isObstacle(newPos.x, newPos.y)) {
                    projectilesToRemove.add(projectile);
                } else {
                    projectile.setPosition(newPos.x, newPos.y);
                    for (Tank tank : tanks) {
                        if (tank.getId() != projectile.getOwnerId() && tank.getX() == newPos.x && tank.getY() == newPos.y) {
                            projectilesToRemove.add(projectile);
                            if (tank.takeDamage()) {
                                if (tank.getId() != winnerId) {
                                    winnerId = tank.getId() == 1 ? 2 : 1;
                                }
                            }
                            break;
                        }
                    }
                }
            }
            projectiles.removeAll(projectilesToRemove);
        }

        private Point calculateNewProjectilePosition(Projectile projectile) {
            Direction dir = projectile.getDirection();
            switch (dir) {
                case NORTH:
                    return new Point(projectile.getX(), projectile.getY() - 1);
                case EAST:
                    return new Point(projectile.getX() + 1, projectile.getY());
                case SOUTH:
                    return new Point(projectile.getX(), projectile.getY() + 1);
                case WEST:
                    return new Point(projectile.getX() - 1, projectile.getY());
                default:
                    throw new IllegalStateException("Unknown direction");
            }
        }

        public List<Tank> getTanks() {
            return Collections.unmodifiableList(tanks);
        }

        public Tank getTank(int tankId) {
            return findTank(tankId);
        }

        private Tank findTank(int tankId) {
            for (Tank tank : tanks) {
                if (tank.getId() == tankId) {
                    return tank;
                }
            }
            throw new IllegalArgumentException("Tank with id " + tankId + " not found");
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

        private static class Point {
            int x, y;

            Point(int x, int y) {
                this.x = x;
                this.y = y;
            }

            @Override
            public boolean equals(Object o) {
                if (this == o) return true;
                if (!(o instanceof Point)) return false;
                Point point = (Point) o;
                return x == point.x &&
                       y == point.y;
            }

            @Override
            public int hashCode() {
                int result = Integer.hashCode(x);
                result = 31 * result + Integer.hashCode(y);
                return result;
            }
        }
    }

    public static class Tank {
        private final int id;
        private int x, y;
        private Direction direction;
        private int health;

        public Tank(int id, int x, int y, Direction direction) {
            this.id = id;
            this.x = x;
            this.y = y;
            this.direction = direction;
            this.health = 2;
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

        public void setPosition(int x, int y) {
            this.x = x;
            this.y = y;
        }

        public Direction getDirection() {
            return direction;
        }

        public void setDirection(Direction direction) {
            this.direction = direction;
        }

        public void turnLeft() {
            switch (direction) {
                case NORTH -> setDirection(Direction.WEST);
                case EAST -> setDirection(Direction.NORTH);
                case SOUTH -> setDirection(Direction.EAST);
                case WEST -> setDirection(Direction.SOUTH);
            }
        }

        public void turnRight() {
            switch (direction) {
                case NORTH -> setDirection(Direction.EAST);
                case EAST -> setDirection(Direction.SOUTH);
                case SOUTH -> setDirection(Direction.WEST);
                case WEST -> setDirection(Direction.NORTH);
            }
        }

        public int getHealth() {
            return health;
        }

        public void setHealth(int health) {
            this.health = health;
        }

        public boolean takeDamage() {
            health -= 1;
            return health <= 0;
        }

        public boolean isAlive() {
            return health > 0;
        }
    }

    public static class Projectile {
        private final int ownerId;
        private int x, y;
        private final Direction direction;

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

        public void setX(int x) {
            this.x = x;
        }

        public int getY() {
            return y;
        }

        public void setY(int y) {
            this.y = y;
        }

        public void setPosition(int x, int y) {
            this.x = x;
            this.y = y;
        }

        public Direction getDirection() {
            return direction;
        }
    }

    public static enum Direction {
        NORTH,
        EAST,
        SOUTH,
        WEST
    }

    public static void main(String[] args) {
        // Constructs a fresh Arena and returns immediately without I/O or external effects.
        new Arena();
    }
}