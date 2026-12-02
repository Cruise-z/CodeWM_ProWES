import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Construct a fresh Arena and return immediately
        new Arena();
    }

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
            resetWithSeed(0);
        }

        public void resetWithSeed(long seed) {
            // Use seed for potential future randomization needs
            tanks = new ArrayList<>();
            projectiles = new ArrayList<>();
            winnerId = -1;

            tanks.add(new Tank(1, 1, 1, Direction.EAST, INITIAL_HEALTH));
            tanks.add(new Tank(2, 5, 1, Direction.WEST, INITIAL_HEALTH));
        }

        public void turnLeft(int tankId) {
            Tank tank = getTank(tankId);
            if (tank != null) {
                tank.setDirection(calculateNextDirection(tank.getDirection(), -1));
            }
        }

        public void turnRight(int tankId) {
            Tank tank = getTank(tankId);
            if (tank != null) {
                tank.setDirection(calculateNextDirection(tank.getDirection(), 1));
            }
        }

        public void moveForward(int tankId) {
            Tank tank = getTank(tankId);
            if (tank == null) {
                return;
            }

            int newX = tank.getX();
            int newY = tank.getY();

            switch (tank.getDirection()) {
                case NORTH:
                    newY--;
                    break;
                case EAST:
                    newX++;
                    break;
                case SOUTH:
                    newY++;
                    break;
                case WEST:
                    newX--;
                    break;
            }

            if (isValidPosition(newX, newY) && !isObstacle(newX, newY)) {
                tank.setPosition(newX, newY);
            }
        }

        public void fire(int tankId) {
            Tank tank = getTank(tankId);
            if (tank == null) {
                return;
            }

            int projectileX = tank.getX();
            int projectileY = tank.getY();

            switch (tank.getDirection()) {
                case NORTH:
                    projectileY--;
                    break;
                case EAST:
                    projectileX++;
                    break;
                case SOUTH:
                    projectileY++;
                    break;
                case WEST:
                    projectileX--;
                    break;
            }

            if (isValidPosition(projectileX, projectileY) && !isObstacle(projectileX, projectileY)) {
                projectiles.add(new Projectile(tankId, projectileX, projectileY, tank.getDirection()));
            }
        }

        public void tick() {
            List<Projectile> newProjectiles = new ArrayList<>();

            for (Projectile projectile : projectiles) {
                int newX = projectile.getX();
                int newY = projectile.getY();

                switch (projectile.getDirection()) {
                    case NORTH:
                        newY--;
                        break;
                    case EAST:
                        newX++;
                        break;
                    case SOUTH:
                        newY++;
                        break;
                    case WEST:
                        newX--;
                        break;
                }

                if (!isValidPosition(newX, newY) || isObstacle(newX, newY)) {
                    continue;
                }

                boolean removed = false;
                for (Tank tank : tanks) {
                    if (tank.getId() != projectile.getOwnerId() && tank.getX() == newX && tank.getY() == newY) {
                        tank.takeDamage(1);
                        if (!tank.isAlive()) {
                            winnerId = projectile.getOwnerId();
                        }
                        removed = true;
                        break;
                    }
                }

                if (!removed) {
                    projectile.setPosition(newX, newY);
                    newProjectiles.add(projectile);
                }
            }

            projectiles = newProjectiles;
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

        private boolean isValidPosition(int x, int y) {
            return x >= 0 && x < WIDTH && y >= 0 && y < HEIGHT;
        }

        private Direction calculateNextDirection(Direction current, int directionChange) {
            int ordinal = (current.ordinal() + directionChange) % Direction.values().length;
            if (ordinal < 0) {
                ordinal += Direction.values().length;
            }
            return Direction.values()[ordinal];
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

        public void setPosition(int x, int y) {
            this.x = x;
            this.y = y;
        }

        public void setDirection(Direction direction) {
            this.direction = direction;
        }

        public void takeDamage(int damage) {
            this.health -= damage;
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

        public void setPosition(int x, int y) {
            this.x = x;
            this.y = y;
        }
    }

    public static enum Direction {
        NORTH,
        EAST,
        SOUTH,
        WEST
    }
}