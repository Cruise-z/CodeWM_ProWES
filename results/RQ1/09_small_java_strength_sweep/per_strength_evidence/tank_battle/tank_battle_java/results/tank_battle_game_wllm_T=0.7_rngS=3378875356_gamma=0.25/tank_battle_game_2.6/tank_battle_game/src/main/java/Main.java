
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

        private static final int[][] OBSTACLES = {
            {1, 2},
            {3, 3},
            {0, 5}
        };

        private List<Tank> tanks;
        private List<Projectile> projectiles;
        private int winnerId;

        public Arena() {
            reset();
        }

        public void reset() {
            tanks = new ArrayList<>();
            tanks.add(new Tank(1, 1, Direction.EAST, INITIAL_HEALTH));
            tanks.add(new Tank(2, 5, Direction.WEST, INITIAL_HEALTH));
            projectiles = new ArrayList<>();
            winnerId = -1;
        }

        public void resetWithSeed(long seed) {
            // For now, seed is not used as the reset fixture is deterministic
            reset();
        }

        public void turnLeft(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank != null) {
                tank.setDirection(Direction.rotateLeft(tank.getDirection()));
            }
        }

        public void turnRight(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank != null) {
                tank.setDirection(Direction.rotateRight(tank.getDirection()));
            }
        }

        public void moveForward(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank == null || isOutOfBoundsOrBlocked(tank.getX(), tank.getY())) {
                return;
            }

            Direction dir = tank.getDirection();
            int newX = tank.getX() + dir.getDeltaX();
            int newY = tank.getY() + dir.getDeltaY();

            if (!isOutOfBoundsOrBlocked(newX, newY)) {
                tank.setX(newX);
                tank.setY(newY);
            }
        }

        public void fire(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank == null) {
                return;
            }

            Direction dir = tank.getDirection();
            int x = tank.getX() + dir.getDeltaX();
            int y = tank.getY() + dir.getDeltaY();

            if (!isOutOfBoundsOrBlocked(x, y)) {
                projectiles.add(new Projectile(tankId, x, y, dir));
            }
        }

        public void tick() {
            List<Projectile> toRemove = new ArrayList<>();
            for (Projectile projectile : projectiles) {
                Direction dir = projectile.getDirection();
                int newX = projectile.getX() + dir.getDeltaX();
                int newY = projectile.getY() + dir.getDeltaY();

                if (isOutOfBoundsOrBlocked(newX, newY)) {
                    toRemove.add(projectile);
                    continue;
                }

                projectile.setX(newX);
                projectile.setY(newY);

                Tank hitTank = getTankAt(newX, newY);
                if (hitTank != null) {
                    hitTank.setHealth(hitTank.getHealth() - PROJECTILE_DAMAGE);
                    if (hitTank.getHealth() <= 0) {
                        hitTank.setAlive(false);
                        determineWinner();
                    }
                    toRemove.add(projectile);
                }
            }

            projectiles.removeAll(toRemove);
        }

        private boolean isOutOfBoundsOrBlocked(int x, int y) {
            return x < 0 || x >= ARENA_WIDTH || y < 0 || y >= ARENA_HEIGHT || isObstacle(x, y);
        }

        public boolean isObstacle(int x, int y) {
            for (int[] obstacle : OBSTACLES) {
                if (obstacle[0] == x && obstacle[1] == y) {
                    return true;
                }
            }
            return false;
        }

        private Tank getTankById(int tankId) {
            for (Tank tank : tanks) {
                if (tank.getId() == tankId) {
                    return tank;
                }
            }
            return null;
        }

        private Tank getTankAt(int x, int y) {
            for (Tank tank : tanks) {
                if (tank.getX() == x && tank.getY() == y && tank.isAlive()) {
                    return tank;
                }
            }
            return null;
        }

        private void determineWinner() {
            int aliveCount = 0;
            for (Tank tank : tanks) {
                if (tank.isAlive()) {
                    aliveCount++;
                    winnerId = tank.getId();
                }
            }
            if (aliveCount != 1) {
                winnerId = -1;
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
            throw new IllegalArgumentException("Invalid tank id");
        }

        public List<Projectile> getProjectiles() {
            return Collections.unmodifiableList(projectiles);
        }

        public int getWinnerId() {
            return winnerId;
        }
    }

    public static class Tank {
        private final int id;
        private int x;
        private int y;
        private Direction direction;
        private int health;
        private boolean alive;

        public Tank(int id, int x, Direction direction, int health) {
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

        public Direction getDirection() {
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

        public void setDirection(Direction direction) {
            this.direction = direction;
        }

        public void setHealth(int health) {
            this.health = health;
        }

        public void setAlive(boolean alive) {
            this.alive = alive;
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

    public static enum Direction {
        NORTH(0, -1),
        EAST(1, 0),
        SOUTH(0, 1),
        WEST(-1, 0);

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

        public static Direction rotateLeft(Direction dir) {
            switch (dir) {
                case NORTH:
                    return WEST;
                case EAST:
                    return NORTH;
                case SOUTH:
                    return EAST;
                case WEST:
                    return SOUTH;
                default:
                    throw new IllegalArgumentException("Unknown direction");
            }
        }

        public static Direction rotateRight(Direction dir) {
            switch (dir) {
                case NORTH:
                    return EAST;
                case EAST:
                    return SOUTH;
                case SOUTH:
                    return WEST;
                case WEST:
                    return NORTH;
                default:
                    throw new IllegalArgumentException("Unknown direction");
            }
        }
    }
}