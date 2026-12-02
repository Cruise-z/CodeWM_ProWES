
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        // Entry point; constructs a fresh Arena and returns immediately
        Arena arena = new Arena();
    }

    public static class Arena {
        private static final int WIDTH = 7;
        private static final int HEIGHT = 7;
        private static final List<int[]> OBSTACLES = List.of(new int[]{1, 2}, new int[]{3, 3}, new int[]{0, 5});
        private List<Tank> tanks;
        private List<Projectile> projectiles;
        private Integer winnerId;

        public Arena() {
            reset();
        }

        public void reset() {
            resetWithSeed(0L);
        }

        public void resetWithSeed(long seed) {
            // For simplicity, seed is ignored in this implementation
            tanks = new ArrayList<>();
            tanks.add(new Tank(1, 1, 1, Direction.EAST, 2));
            tanks.add(new Tank(2, 5, 1, Direction.WEST, 2));
            projectiles = new ArrayList<>();
            winnerId = -1;
        }

        public void turnLeft(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank != null) {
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
        }

        public void turnRight(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank != null) {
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
        }

        public void moveForward(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank != null) {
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
                    tank.setX(newX);
                    tank.setY(newY);
                }
            }
        }

        public void fire(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank != null) {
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
                    projectiles.add(new Projectile(tank.getId(), projectileX, projectileY, tank.getDirection()));
                }
            }
        }

        public void tick() {
            List<Projectile> projectilesToRemove = new ArrayList<>();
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
                if (isValidPosition(newX, newY) && !isObstacle(newX, newY)) {
                    projectile.setX(newX);
                    projectile.setY(newY);
                    // Check for collision with tanks
                    for (Tank tank : tanks) {
                        if (tank.isAlive() && tank.getX() == newX && tank.getY() == newY) {
                            tank.setHealth(tank.getHealth() - 1);
                            if (tank.getHealth() <= 0) {
                                tank.setAlive(false);
                                if (tanks.stream().filter(Tank::isAlive).count() == 1) {
                                    winnerId = tanks.stream().filter(Tank::isAlive).findFirst().get().getId();
                                }
                            }
                            projectilesToRemove.add(projectile);
                            break;
                        }
                    }
                } else {
                    // Remove projectile on boundary or obstacle collision
                    projectilesToRemove.add(projectile);
                }
            }
            projectiles.removeAll(projectilesToRemove);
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
    }

    public static class Tank {
        private final int id;
        private int x;
        private int y;
        private Direction direction;
        private int health;
        private boolean alive;

        public Tank(int id, int x, int y, Direction direction, int health) {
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

        public void setX(int x) {
            this.x = x;
        }

        public int getY() {
            return y;
        }

        public void setY(int y) {
            this.y = y;
        }

        public Direction getDirection() {
            return direction;
        }

        public void setDirection(Direction direction) {
            this.direction = direction;
        }

        public int getHealth() {
            return health;
        }

        public void setHealth(int health) {
            this.health = health;
            this.alive = health > 0;
        }

        public boolean isAlive() {
            return alive;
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

        public void setX(int x) {
            this.x = x;
        }

        public int getY() {
            return y;
        }

        public void setY(int y) {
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
}