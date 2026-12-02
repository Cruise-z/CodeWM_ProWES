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
            // Use fixed initial positions, directions, and health without seed consideration
            tanks = new ArrayList<>();
            tanks.add(new Tank(1, 1, 1, Direction.EAST, INITIAL_HEALTH));
            tanks.add(new Tank(2, 5, 1, Direction.WEST, INITIAL_HEALTH));

            projectiles = new ArrayList<>();
            winnerId = -1;
        }

        public void turnLeft(int tankId) {
            Tank tank = getTankOrThrow(tankId);
           tank turn(tank, -1);
        }

        public void turnRight(int tankId) {
            Tank tank = getTankOrThrow(tankId);
            turn(tank, 1);
        }

        private void turn(Tank tank, int directionValue) {
            Direction[] directions = Direction.values();
            int currentIndex =tank.getDirection().ordinal();
            int newIndex = (currentIndex + directionValue + directions.length) % directions.length;
            tank.setDirection(directions[newIndex]);
        }

        public void moveForward(int tankId) {
            Tank tank = getTankOrThrow(tankId);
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
                tank.setxCoor(newX);
                tank.setyCoor(newY);
            }
        }

        public void fire(int tankId) {
            Tank tank = getTankOrThrow(tankId);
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
            List<Projectile> finishedProjectiles = new ArrayList<>();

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
                    finishedProjectiles.add(projectile);
                } else {
                    // Check collision with tanks
                    for (Tank tank : tanks) {
                        if (tank.isAlive() && tank.getX() == newX && tank.getY() == newY) {
                            tank.setHealth(tank.getHealth() - 1);
                            if (!tank.isAlive()) {
                                updateWinner();
                            }
                            finishedProjectiles.add(projectile);
                            break;
                        }
                    }

                    // If no collision, continue with next step
                    if (!finishedProjectiles.contains(projectile)) {
                        projectile.setxCoor(newX);
                        projectile.setyCoor(newY);
                    }
                }
            }

            for (Projectile projectile : finishedProjectiles) {
                projectiles.remove(projectile);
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
            throw new IllegalArgumentException("Unknown tank Id: " + tankId);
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

        private Tank getTankOrThrow(int tankId) {
            for (Tank tank : tanks) {
                if (tank.getId() == tankId) {
                    return tank;
                }
            }
            throw new IllegalArgumentException("Unknown tank Id: " + tankId);
        }

        private void updateWinner() {
            for (Tank tank : tanks) {
                if (tank.isAlive()) {
                    winnerId = tank.getId();
                    break;
                }
            }
        }
    }

    public static class Tank {
        private final int id;
        private int x Coor;
        private int yCoor;
        private Direction direction;
        private int health;

        public Tank(int id, int xCoor, int yCoor, Direction direction, int health) {
            this.id = id;
            this.xCoor = xCoor;
            this.yCoor = yCoor;
            this.direction = direction;
            this.health = health;
        }

        public int getId() {
            return id;
        }

        public int getX() {
            return xCoor;
        }

        public int getY() {
            return yCoor;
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

        public void setxCoor(int xCoor) {
            this.xCoor = xCoor;
        }

        public void setyCoor(int yCoor) {
            this.yCoor = yCoor;
        }

        public void setDirection(Direction direction) {
            this.direction = direction;
        }

        public void setHealth(int health) {
            this.health = health;
        }
    }

    public static class Projectile {
        private final int ownerId;
        private int xCoor;
        private int yCoor;
        private Direction direction;

        public Projectile(int ownerId, int xCoor, int yCoor, Direction direction) {
            this.ownerId = ownerId;
            this.xCoor = xCoor;
            this.yCoor = yCoor;
            this.direction = direction;
        }

        public int getOwnerId() {
            return ownerId;
        }

        public int getX() {
            return xCoor;
        }

        public int getY() {
            return yCoor;
        }

        public Direction getDirection() {
            return direction;
        }

        public void setxCoor(int xCoor) {
            this.xCoor = xCoor;
        }

        public void setyCoor(int yCoor) {
            this.yCoor = yCoor;
        }
    }

    public static enum Direction {
        NORTH,
        EAST,
        SOUTH,
        WEST
    }
}