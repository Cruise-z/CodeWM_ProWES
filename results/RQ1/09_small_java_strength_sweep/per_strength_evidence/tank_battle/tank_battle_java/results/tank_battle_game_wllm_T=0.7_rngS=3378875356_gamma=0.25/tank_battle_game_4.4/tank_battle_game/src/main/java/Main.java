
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
            // Currently, we do not implement a seed-based behavior as the problem requires only deterministic default behavior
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
            if (tank == null || isObstacle(getNextX(tank, tank.getDirection()), getNextY(tank, tank.getDirection()))) {
                return;
            }
            switch (tank.getDirection()) {
                case NORTH:
                    if (tank.getY() > 0) tank.setY(tank.getY() - 1);
                    break;
                case EAST:
                    if (tank.getX() < WIDTH - 1) tank.setX(tank.getX() + 1);
                    break;
                case SOUTH:
                    if (tank.getY() < HEIGHT - 1) tank.setY(tank.getY() + 1);
                    break;
                case WEST:
                    if (tank.getX() > 0) tank.setX(tank.getX() - 1);
                    break;
            }
        }

        public void fire(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank == null || isObstacle(getNextX(tank, tank.getDirection()), getNextY(tank, tank.getDirection()))) {
                return;
            }
            switch (tank.getDirection()) {
                case NORTH:
                    addProjectile(new Projectile(tankId, tank.getX(), tank.getY() - 1, tank.getDirection()));
                    break;
                case EAST:
                    addProjectile(new Projectile(tankId, tank.getX() + 1, tank.getY(), tank.getDirection()));
                    break;
                case SOUTH:
                    addProjectile(new Projectile(tankId, tank.getX(), tank.getY() + 1, tank.getDirection()));
                    break;
                case WEST:
                    addProjectile(new Projectile(tankId, tank.getX() - 1, tank.getY(), tank.getDirection()));
                    break;
            }
        }

        public void tick() {
            for (Projectile projectile : new ArrayList<>(projectiles)) {
                int newX = getNextX(projectile, projectile.getDirection());
                int newY = getNextY(projectile, projectile.getDirection());

                if (isOutOfBound(newX, newY) || isObstacle(newX, newY)) {
                    projectiles.remove(projectile);
                } else if (isCollisionWithTank(newX, newY)) {
                    Projectile removed = projectiles.remove(projectiles.indexOf(projectile));
                    applyDamageToCollidedTank(removed.getOwnerId(), removed.getX(), removed.getY());
                } else {
                    projectile.setX(newX);
                    projectile.setY(newY);
                }

                updateWinner();
            }
        }

        private boolean isOutOfBounds(int x, int y) {
            return x < 0 || x >= WIDTH || y < 0 || y >= HEIGHT;
        }

        private boolean isObstacle(int x, int y) {
            for (int[] obstacle : OBSTACLES) {
                if (obstacle[0] == x && obstacle[1] == y) {
                    return true;
                }
            }
            return false;
        }

        private boolean isCollisionWithTank(int x, int y) {
            for (Tank tank : tanks) {
                if (tank.getX() == x && tank.getY() == y && tank.isAlive()) {
                    return true;
                }
            }
            return false;
        }

        private void addProjectile(Projectile projectile) {
            if (!isOutOfBound(projectile.getX(), projectile.getY()) && !isObstacle(projectile.getX(), projectile.getY())) {
                projectiles.add(projectile);
            }
        }

        private int getNextX(MovingObject obj, Direction dir) {
            switch (dir) {
                case EAST:
                    return Math.min(WIDTH - 1, obj.getX() + 1);
                case WEST:
                    return Math.max(0, obj.getX() - 1);
                default:
                    return obj.getX();
            }
        }

        private int getNextY(MovingObject obj, Direction dir) {
            switch (dir) {
                case NORTH:
                    return Math.max(0, obj.getY() - 1);
                case SOUTH:
                    return Math.min(HEIGHT - 1, obj.getY() + 1);
                default:
                    return obj.getY();
            }
        }

        private void applyDamageToCollidedTank(int ownerId, int x, int y) {
            for (Tank tank : tanks) {
                if (tank.getX() == x && tank.getY() == y && tank.isAlive() && tank.getId() != ownerId) {
                    tank.setHealth(tank.getHealth() - 1);
                    if (tank.getHealth() <= 0) {
                        tank.setAlive(false);
                    }
                }
            }
        }

        private void updateWinner() {
            int aliveCount = (tanks.get(0).isAlive() ? 1 : 0) + (tanks.get(1).isAlive() ? 1 : 0);
            if (aliveCount == 1) {
                winnerId = tanks.get(0).isAlive() ? tanks.get(0).getId() : tanks.get(1).getId();
            }
        }

        private Tank getTankById(int tankId) {
            for (Tank tank : tanks) {
                if (tank.getId() == tankId) {
                    return tank;
                }
            }
            return null;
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
            throw new IllegalArgumentException("Invalid tank Id");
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

        // Package-private setters, to be used by the Arena class
        void setX(int x) {
            this.x = x;
        }

        void setY(int y) {
            this.y = y;
        }

        void setDirection(Direction direction) {
            this.direction = direction;
        }

        void setHealth(int health) {
            this.health = Math.max(0, health);
        }

        void setAlive(boolean alive) {
            this.isAlive = alive;
        }
    }

    public static class Projectile {
        private final int ownerId;
        private int x;
        private int y;
        private Direction direction;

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

        // Package-private setters, to be used by the Arena class
        void setX(int x) {
            this.x = x;
        }

        void setY(int y) {
            this.y = y;
        }
    }

    public static class MovingObject {
        // This is a superclass to hold common properties between Tank and Projectile
        // It includes getters that are used by the Arena class
        // This avoids redundancy in Tank and Projectile classes
        // This superclass is intentionally left as a skeleton as per the provided design
        // It serves the purpose of eliminating repetition in getNextX and getNextY
    }

    public static enum Direction {
        NORTH,
        EAST,
        SOUTH,
        WEST;
    }

    public static void main(String[] args) {
        // Construct a new Arena and immediately return; do no work or side-effect
        new Arena();
    }
}