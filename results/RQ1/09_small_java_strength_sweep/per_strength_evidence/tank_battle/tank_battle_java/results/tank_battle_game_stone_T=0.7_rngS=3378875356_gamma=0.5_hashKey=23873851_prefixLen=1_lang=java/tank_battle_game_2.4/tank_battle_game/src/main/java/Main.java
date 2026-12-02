import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Constructs a new Arena and returns immediately without I/O or external effects.
    }

    public static class Arena {
        private static final int WIDTH = 7;
        private static final int HEIGHT = 7;
        private static final List<int[]> OBSTACLES = List.of(new int[]{1, 2}, new int[]{3, 3}, new int[]{0, 5});
        private List<Tank> tanks;
        private List<Projectile> projectiles;
        private int winnerId;

        public Arena() {
            reset();
        }

        public void reset() {
            resetWithSeed(0L);
        }

        public void resetWithSeed(long seed) {
            tanks = new ArrayList<>();
            tanks.add(new Tank(1, 1, 0, 2));
            tanks.add(new Tank(2, 5, 2, 2));
            projectiles = new ArrayList<>();
            winnerId = -1;
        }

        public void turnLeft(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank != null) {
                tank.direction = Direction.values()[(tank.direction.ordinal() + 3) % 4];
            }
        }

        public void turnRight(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank != null) {
                tank.direction = Direction.values()[(tank.direction.ordinal() + 1) % 4];
            }
        }

        public void moveForward(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank == null || !canMove(tank)) {
                return;
            }
            switch (tank.direction) {
                case NORTH:
                    tank.y--;
                    break;
                case EAST:
                    tank.x++;
                    break;
                case SOUTH:
                    tank.y++;
                    break;
                case WEST:
                    tank.x--;
                    break;
            }
        }

        public void fire(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank == null) {
                return;
            }
            int projectileX = tank.x;
            int projectileY = tank.y;
            switch (tank.direction) {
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
                projectiles.add(new Projectile(tankId, projectileX, projectileY, tank.direction));
            }
        }

        public void tick() {
            List<Projectile> newProjectiles = new ArrayList<>();
            for (Projectile projectile : projectiles) {
                int newX = projectile.x;
                int newY = projectile.y;
                switch (projectile.direction) {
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
                if (isValidPosition(newX, newY)) {
                    if (isObstacle(newX, newY)) {
                        continue;
                    }
                    Tank hitTank = getTankByPosition(newX, newY);
                    if (hitTank != null) {
                        hitTank.health--;
                        if (!hitTank.isAlive()) {
                            winnerId = (hitTank.id == 1) ? 2 : 1;
                        }
                        continue;
                    }
                    projectile.x = newX;
                    projectile.y = newY;
                    newProjectiles.add(projectile);
                }
            }
            projectiles = newProjectiles;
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

        private Tank getTankById(int id) {
            for (Tank tank : tanks) {
                if (tank.id == id) {
                    return tank;
                }
            }
            return null;
        }

        private Tank getTankByPosition(int x, int y) {
            for (Tank tank : tanks) {
                if (tank.x == x && tank.y == y) {
                    return tank;
                }
            }
            return null;
        }

        private boolean canMove(Tank tank) {
            int newX = tank.x;
            int newY = tank.y;
            switch (tank.direction) {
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
            return isValidPosition(newX, newY) && !isObstacle(newX, newY);
        }

        private boolean isValidPosition(int x, int y) {
            return x >= 0 && x < WIDTH && y >= 0 && y < HEIGHT;
        }
    }

    public static class Tank {
        public final int id;
        public int x;
        public int y;
        public Direction direction;
        public int health;

        public Tank(int id, int x, int y, int health) {
            this.id = id;
            this.x = x;
            this.y = y;
            this.direction = Direction.EAST;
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
    }

    public static class Projectile {
        public final int ownerId;
        public int x;
        public int y;
        public Direction direction;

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