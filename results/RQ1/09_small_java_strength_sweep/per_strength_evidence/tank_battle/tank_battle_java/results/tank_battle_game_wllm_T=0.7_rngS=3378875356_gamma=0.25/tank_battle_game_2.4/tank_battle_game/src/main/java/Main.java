
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        // Entry point constructs a fresh Arena and returns immediately
        new Arena();
    }

    public static class Arena {
        private static final int ARENA_WIDTH = 7;
        private static final int ARENA_HEIGHT = 7;
        private static final int INITIAL_HEALTH = 2;
        private static final int PROJECTILE_DAMAGE = 1;

        private final List<Tank> tanks;
        private final List<Projectile> projectiles;
        private final List<int[]> obstacles;
        private int winnerId;

        public Arena() {
            tanks = new ArrayList<>();
            projectiles = new ArrayList<>();
            obstacles = List.of(
                new int[]{1, 2},
                new int[]{3, 3},
                new int[]{0, 5}
            );
            reset();
        }

        public void reset() {
            resetWithSeed(0);
        }

        public void resetWithSeed(long seed) {
            tanks.clear();
            projectiles.clear();
            winnerId = -1;
            tanks.add(new Tank(1, 1, 1, Direction.EAST, INITIAL_HEALTH));
            tanks.add(new Tank(2, 5, 1, Direction.WEST, INITIAL_HEALTH));
        }

        public void turnLeft(int tankId) {
            Tank tank = findTankById(tankId);
            if (tank != null) {
                tank.setDirection(tank.getDirection().turnLeft());
            }
        }

        public void turnRight(int tankId) {
            Tank tank = findTankById(tankId);
            if (tank != null) {
                tank.setDirection(tank.getDirection().turnRight());
            }
        }

        public void moveForward(int tankId) {
            Tank tank = findTankById(tankId);
            if (tank == null || isObstacleOrBoundary(tank.getX() + tank.getDirection().getDeltaX(), tank.getY() + tank.getDirection().getDeltaY())) {
                return;
            }
            tank.setX(tank.getX() + tank.getDirection().getDeltaX());
            tank.setY(tank.getY() + tank.getDirection().getDeltaY());
        }

        public void fire(int tankId) {
            Tank tank = findTankById(tankId);
            if (tank == null || isObstacleOrBoundary(tank.getX() + tank.getDirection().getDeltaX(), tank.getY() + tank.getDirection().getDeltaY())) {
                return;
            }
            projectiles.add(new Projectile(tankId, tank.getX() + tank.getDirection().getDeltaX(), tank.getY() + tank.getDirection().getDeltaY(), tank.getDirection()));
        }

        public void tick() {
            for (Projectile projectile : new ArrayList<>(projectiles)) {
                int newX = projectile.getX() + projectile.getDirection().getDeltaX();
                int newY = projectile.getY() + projectile.getDirection().getDeltaY();
                if (isObstacleOrBoundary(newX, newY)) {
                    projectiles.remove(projectile);
                    continue;
                }

                Tank targetTank = findTankAt(newX, newY);
                if (targetTank != null && targetTank.getOwnerId() != projectile.getOwnerId()) {
                    projectiles.remove(projectile);
                    targetTank.setHealth(targetTank.getHealth() - PROJECTILE_DAMAGE);
                    if (!targetTank.isAlive()) {
                        winnerId = projectile.getOwnerId();
                    }
                    continue;
                }

                projectile.setX(newX);
                projectile.setY(newY);
            }
        }

        public List<Tank> getTanks() {
            return Collections.unmodifiableList(tanks);
        }

        public Tank getTank(int tankId) {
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
            for (int[] obstacle : obstacles) {
                if (obstacle[0] == x && obstacle[1] == y) {
                    return true;
                }
            }
            return false;
        }

        private boolean isObstacleOrBoundary(int x, int y) {
            return x < 0 || x >= ARENA_WIDTH || y < 0 || y >= ARENA_HEIGHT || isObstacle(x, y);
        }

        private Tank findTankById(int tankId) {
            for (Tank tank : tanks) {
                if (tank.getId() == tankId) {
                    return tank;
                }
            }
            return null;
        }

        private Tank findTankAt(int x, int y) {
            for (Tank tank : tanks) {
                if (tank.getX() == x && tank.getY() == y) {
                    return tank;
                }
            }
            return null;
        }
    }

    public static class Tank {
        private final int id;
        private int x;
        private int y;
        private Direction direction;
        private int health;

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

        public void setDirection(Direction direction) {
            this.direction = direction;
        }

        public void setX(int x) {
            this.x = x;
        }

        public void setY(int y) {
            this.y = y;
        }

        public void setHealth(int health) {
            this.health = health;
        }
    }

    public static class Projectile {
        private final int ownerId;
        private int x;
        private int y;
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

        public int getY() {
            return y;
        }

        public Direction getDirection() {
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
        NORTH(-1, 0),
        EAST(0, 1),
        SOUTH(1, 0),
        WEST(0, -1);

        private final int deltaX;
        private final int deltaY;

        Direction(int deltaX, int deltaY) {
            this.deltaX = deltaX;
            this.deltaY = deltaY;
        }

        public int getDeltaX() {
            return deltaX;
        }

        public int getDeltaY() {
            return deltaY;
        }

        public Direction turnLeft() {
            switch (this) {
                case NORTH:
                    return WEST;
                case EAST:
                    return NORTH;
                case SOUTH:
                    return EAST;
                case WEST:
                    return SOUTH;
                default:
                    throw new IllegalStateException("Unknown direction");
            }
        }

        public Direction turnRight() {
            switch (this) {
                case NORTH:
                    return EAST;
                case EAST:
                    return SOUTH;
                case SOUTH:
                    return WEST;
                case WEST:
                    return NORTH;
                default:
                    throw new IllegalStateException("Unknown direction");
            }
        }
    }
}