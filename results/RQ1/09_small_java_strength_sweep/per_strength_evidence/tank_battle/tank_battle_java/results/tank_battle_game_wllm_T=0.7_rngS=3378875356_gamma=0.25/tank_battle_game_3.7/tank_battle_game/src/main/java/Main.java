
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Main {

    public static class Arena {
        private static final int WIDTH = 7;
        private static final int HEIGHT = 7;
        private static final int[][] OBSTACLES = {{1, 2}, {3, 3}, {0, 5}};
        private static final int INITIAL_HEALTH = 2;

        private List<Tank> tanks;
        private List<Projectile> projectiles;
        private int winnerId;

        public Arena() {
            reset();
        }

        public void reset() {
            tanks = new ArrayList<>();
            tanks.add(new Tank(1, 1, 1, Direction.EAST));
            tanks.add(new Tank(2, 5, 1, Direction.WEST));
            projectiles = new ArrayList<>();
            winnerId = -1;
        }

        public void resetWithSeed(long seed) {
            reset();
            // This implementation does not actually use the seed; extending this for real seeded behavior requires RNG integration.
        }

        public void turnLeft(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank == null) return;
            switch (tank.getDirection()) {
                case NORTH:
                    tank.setDirection(Direction.WEST);
                    break;
                case EAST:
                    tank.setDirection(Direction.NORTH);
                    break;
                case SOUTH:
                    tank.setDirection(Direction.EAST);
                    break;
                case WEST:
                    tank.setDirection(Direction.SOUTH);
                    break;
            }
        }

        public void turnRight(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank == null) return;
            switch (tank.getDirection()) {
                case NORTH:
                    tank.setDirection(Direction.EAST);
                    break;
                case EAST:
                    tank.setDirection(Direction.SOUTH);
                    break;
                case SOUTH:
                    tank.setDirection(Direction.WEST);
                    break;
                case WEST:
                    tank.setDirection(Direction.NORTH);
                    break;
            }
        }

        public void moveForward(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank == null || isObstacle(getNextX(tank), getNextY(tank))) return;
            switch (tank.getDirection()) {
                case NORTH:
                    tank.setY(tank.getY() - 1);
                    break;
                case EAST:
                    tank.setX(tank.getX() + 1);
                    break;
                case SOUTH:
                    tank.setY(tank.getY() + 1);
                    break;
                case WEST:
                    tank.setX(tank.getX() - 1);
                    break;
            }
        }

        public void fire(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank == null || isObstacle(getNextX(tank), getNextY(tank))) return;
            projectiles.add(new Projectile(tank.getId(), getNextX(tank), getNextY(tank), tank.getDirection()));
        }

        public void tick() {
            for (int i = 0; i < projectiles.size(); ) {
                Projectile projectile = projectiles.get(i);
                int nextX = projectile.getX() + getDeltaX(projectile.getDirection());
                int nextY = projectile.getY() + getDeltaY(projectile.getDirection());

                if (!isInBounds(nextX, nextY) || isObstacle(nextX, nextY)) {
                    projectiles.remove(i);
                    continue;
                }

                projectile.setX(nextX);
                projectile.setY(nextY);

                for (Tank tank : tanks) {
                    if (tank.getX() == projectile.getX() && tank.getY() == projectile.getY() && tank.isAlive()) {
                        tank.setHealth(tank.getHealth() - 1);
                        if (tank.getHealth() <= 0) tank.setAlive(false);
                        checkForWinner();
                        projectiles.remove(i);
                        continue;
                    }
                }

                i++;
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

        private boolean isInBounds(int x, int y) {
            return x >= 0 && x < WIDTH && y >= 0 && y < HEIGHT;
        }

        private Tank getTankById(int tankId) {
            for (Tank tank : tanks) {
                if (tank.getId() == tankId) {
                    return tank;
                }
            }
            return null;
        }

        private int getNextX(Tank tank) {
            switch (tank.getDirection()) {
                case EAST:
                    return tank.getX() + 1;
                case WEST:
                    return tank.getX() - 1;
                default:
                    return tank.getX();
            }
        }

        private int getNextY(Tank tank) {
            switch (tank.getDirection()) {
                case NORTH:
                    return tank.getY() - 1;
                case SOUTH:
                    return tank.getY() + 1;
                default:
                    return tank.getY();
            }
        }

        private int getDeltaX(Direction direction) {
            switch (direction) {
                case EAST:
                    return 1;
                case WEST:
                    return -1;
                default:
                    return 0;
            }
        }

        private int getDeltaY(Direction direction) {
            switch (direction) {
                case NORTH:
                    return -1;
                case SOUTH:
                    return 1;
                default:
                    return 0;
            }
        }

        private void checkForWinner() {
            int aliveCount = (tanks.get(0).isAlive() ? 1 : 0) + (tanks.get(1).isAlive() ? 1 : 0);
            if (aliveCount == 1) {
                winnerId = tanks.get(0).isAlive() ? 1 : 2;
            }
        }
    }

    public static class Tank {
        private final int id;
        private int x;
        private int y;
        private Direction direction;
        private int health;
        private boolean isAlive;

        public Tank(int id, int x, int y, Direction direction) {
            this.id = id;
            this.x = x;
            this.y = y;
            this.direction = direction;
            this.health = INITIAL_HEALTH;
            this.isAlive = true;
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
            return isAlive;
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
            if (this.health <= 0) {
                this.isAlive = false;
            }
        }

        public void setAlive(boolean alive) {
            this.isAlive = alive;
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
        NORTH,
        EAST,
        SOUTH,
        WEST
    }

    public static void main(String[] args) {
        // Construct a fresh Arena and immediately return without any I/O or external effects.
        new Arena();
    }
}