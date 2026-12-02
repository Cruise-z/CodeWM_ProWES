import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        new Arena();
    }

    public static class Arena {
        private static final int ARENA_WIDTH = 7;
        private static final int ARENA_HEIGHT = 7;
        private static final int[][] OBSTACLES = {{1, 2}, {3, 3}, {0, 5}};
        private List<Tank> tanks;
        private List<Projectile> projectiles;
        private int winnerId;

        public Arena() {
            reset();
        }

        public void reset() {
            resetWithSeed(0);
        }

        public void resetWithSeed(long seed) {
            tanks = new ArrayList<>();
            projectiles = new ArrayList<>();
            winnerId = -1;

            // Initialize tanks
            tanks.add(new Tank(1, 1, 1, Direction.EAST, 2));
            tanks.add(new Tank(2, 5, 1, Direction.WEST, 2));

            // Seed is stored for reproducibility, not used in current deterministic fixture
        }

        public void turnLeft(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank != null) {
                tank.turnLeft();
            }
        }

        public void turnRight(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank != null) {
                tank.turnRight();
            }
        }

        public void moveForward(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank != null && !isObstacle(tank.getNextX(), tank.getNextY())) {
                tank.moveForward();
            }
        }

        public void fire(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank != null) {
                int nextX = tank.getX() + tank.getDirection().dx;
                int nextY = tank.getY() + tank.getDirection().dy;
                if (isValidPosition(nextX, nextY) && !isObstacle(nextX, nextY)) {
                    projectiles.add(new Projectile(tank.getId(), nextX, nextY, tank.getDirection()));
                }
            }
        }

        public void tick() {
            List<Projectile> projectilesToRemove = new ArrayList<>();
            for (Projectile projectile : projectiles) {
                int nextX = projectile.getX() + projectile.getDirection().dx;
                int nextY = projectile.getY() + projectile.getDirection().dy;

                if (isValidPosition(nextX, nextY)) {
                    if (isObstacle(nextX, nextY)) {
                        projectilesToRemove.add(projectile);
                    } else {
                        Tank targetTank = getTankAt(nextX, nextY);
                        if (targetTank != null) {
                            targetTank.takeDamage();
                            if (!targetTank.isAlive()) {
                                winnerId = projectile.getOwnerId();
                            }
                            projectilesToRemove.add(projectile);
                        } else {
                            projectile.moveForward();
                        }
                    }
                } else {
                    projectilesToRemove.add(projectile);
                }
            }
            projectiles.removeAll(projectilesToRemove);

            if (tanks.size() == 1) {
                winnerId = tanks.get(0).getId();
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
            return winnerId;
        }

        public boolean isObstacle(int x, int y) {
            for (int[] obstacle : OBSTACLES) {
                if (obstacle[0] == x && obstacle[1] == y) {
                    return true;
                }
            }
            return false;
        }

        private boolean isValidPosition(int x, int y) {
            return x >= 0 && x < ARENA_WIDTH && y >= 0 && y < ARENA_HEIGHT;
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

        public int getNextX() {
            return x + direction.dx;
        }

        public int getNextY() {
            return y + direction.dy;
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

        public void turnLeft() {
            direction = direction.rotateLeft();
        }

        public void turnRight() {
            direction = direction.rotateRight();
        }

        public void moveForward() {
            if (isValidPosition(getNextX(), getNextY())) {
                x += direction.dx;
                y += direction.dy;
            }
        }

        public void takeDamage() {
            health -= 1;
        }

        private boolean isValidPosition(int x, int y) {
            return x >= 0 && x < Arena.ARENA_WIDTH && y >= 0 && y < Arena.ARENA_HEIGHT;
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

        public void moveForward() {
            x += direction.dx;
            y += direction.dy;
        }
    }

    public enum Direction {
        NORTH(0, -1),
        EAST(1, 0),
        SOUTH(0, 1),
        WEST(-1, 0);

        public final int dx;
        public final int dy;

        Direction(int dx, int dy) {
            this.dx = dx;
            this.dy = dy;
        }

        public Direction rotateLeft() {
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
                    throw new IllegalStateException("Unexpected direction: " + this);
            }
        }

        public Direction rotateRight() {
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
                    throw new IllegalStateException("Unexpected direction: " + this);
            }
        }
    }
}