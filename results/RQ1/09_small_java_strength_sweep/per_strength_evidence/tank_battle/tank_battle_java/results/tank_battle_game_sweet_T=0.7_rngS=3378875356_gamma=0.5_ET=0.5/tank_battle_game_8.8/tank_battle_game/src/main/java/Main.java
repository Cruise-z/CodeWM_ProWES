
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        // Entry point; constructs a fresh Arena and returns immediately without I/O or external effects.
        new Arena();
    }

    public static class Arena {
        private static final int ARENA_WIDTH = 7;
        private static final int ARENA_HEIGHT = 7;
        private static final int[][] OBSTACLES = {{1, 2}, {3, 3}, {0, 5}};
        private static final int INITIAL_HEALTH = 2;

        private final List<Tank> tanks;
        private final List<Projectile> projectiles;
        private int winnerId;

        public Arena() {
            tankSetup();
            winnerId = -1;
            projectiles = new ArrayList<>();
        }

        public void reset() {
            tankSetup();
            winnerId = -1;
            projectiles.clear();
        }

        public void resetWithSeed(long seed) {
            tankSetup();
            winnerId = -1;
            projectiles.clear();
            // Seed is stored for reproducibility; currently unused as no randomness.
        }

        private void tankSetup() {
            tanks = new ArrayList<>();
            tanks.add(new Tank(1, 1, 1, Direction.EAST, INITIAL_HEALTH));
            tanks.add(new Tank(2, 5, 1, Direction.WEST, INITIAL_HEALTH));
        }

        public void turnLeft(int tankId) {
            Tank tank = getTank(tankId);
            if (tank != null) {
                Direction nextDirection = switch (tank.getDirection()) {
                    case NORTH -> Direction.WEST;
                    case EAST -> Direction.NORTH;
                    case SOUTH -> Direction.EAST;
                    case WEST -> Direction.SOUTH;
                };
                tank.setDirection(nextDirection);
            }
        }

        public void turnRight(int tankId) {
            Tank tank = getTank(tankId);
            if (tank != null) {
                Direction nextDirection = switch (tank.getDirection()) {
                    case NORTH -> Direction.EAST;
                    case EAST -> Direction.SOUTH;
                    case SOUTH -> Direction.WEST;
                    case WEST -> Direction.NORTH;
                };
                tank.setDirection(nextDirection);
            }
        }

        public void moveForward(int tankId) {
            Tank tank = getTank(tankId);
            if (tank == null || !canMove(tank)) {
                return;
            }
            switch (tank.getDirection()) {
                case NORTH -> tank.setY(tank.getY() - 1);
                case EAST -> tank.setX(tank.getX() + 1);
                case SOUTH -> tank.setY(tank.getY() + 1);
                case WEST -> tank.setX(tank.getX() - 1);
            }
        }

        private boolean canMove(Tank tank) {
            int newX = tank.getX();
            int newY = tank.getY();
            switch (tank.getDirection()) {
                case NORTH -> newY -= 1;
                case EAST -> newX += 1;
                case SOUTH -> newY += 1;
                case WEST -> newX -= 1;
            }
            return isValidPosition(newX, newY) && !isObstacle(newX, newY);
        }

        private boolean isValidPosition(int x, int y) {
            return x >= 0 && x < ARENA_WIDTH && y >= 0 && y < ARENA_HEIGHT;
        }

        public void fire(int tankId) {
            Tank tank = getTank(tankId);
            if (tank == null) {
                return;
            }
            int x = tank.getX();
            int y = tank.getY();
            switch (tank.getDirection()) {
                case NORTH -> y -= 1;
                case EAST -> x += 1;
                case SOUTH -> y += 1;
                case WEST -> x -= 1;
            }
            if (isValidPosition(x, y) && !isObstacle(x, y)) {
                projectiles.add(new Projectile(tankId, x, y, tank.getDirection()));
            }
        }

        public void tick() {
            for (ListIterator<Projectile> iterator = projectiles.listIterator(); iterator.hasNext();) {
                Projectile projectile = iterator.next();
                moveProjectile(projectile);

                if (!isValidPosition(projectile.getX(), projectile.getY()) || isObstacle(projectile.getX(), projectile.getY())) {
                    iterator.remove();
                    continue;
                }

                if (hitTank(projectile)) {
                    iterator.remove();
                }
            }
            if (tanks.size() == 1) {
                winnerId = tanks.get(0).getId();
            }
        }

        private void moveProjectile(Projectile projectile) {
            switch (projectile.getDirection()) {
                case NORTH -> projectile.setY(projectile.getY() - 1);
                case EAST -> projectile.setX(projectile.getX() + 1);
                case SOUTH -> projectile.setY(projectile.getY() + 1);
                case WEST -> projectile.setX(projectile.getX() - 1);
            }
        }

        private boolean hitTank(Projectile projectile) {
            for (Tank tank : tanks) {
                if (tank.getX() == projectile.getX() && tank.getY() == projectile.getY()) {
                    tank.setHealth(tank.getHealth() - 1);
                    if (tank.getHealth() <= 0) {
                        tanks.remove(tank);
                    }
                    return true;
                }
            }
            return false;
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
            return null;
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

        private void setX(int x) {
            this.x = x;
        }

        private void setY(int y) {
            this.y = y;
        }

        private void setDirection(Direction direction) {
            this.direction = direction;
        }

        private void setHealth(int health) {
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
    }

    public static enum Direction {
        NORTH, EAST, SOUTH, WEST
    }
}