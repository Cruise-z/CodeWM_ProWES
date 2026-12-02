import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Main {
    
    public static void main(String[] args) {
        new Arena(); // Constructs a fresh Arena instance
    }

    public static class Arena {
        private static final int WIDTH = 7;
        private static final int HEIGHT = 7;
        private static final int[][] OBSTACLES = {{1, 2}, {3, 3}, {0, 5}};
        private List<Tank> tanks;
        private List<Projectile> projectiles;
        private Integer winnerId;

        public Arena() {
            reset();
        }

        public void reset() {
            resetWithSeed(0);
        }

        public void resetWithSeed(long seed) {
            tanks = new ArrayList<>();
            tanks.add(new Tank(1, 1, Direction.EAST, 2));
            tanks.add(new Tank(2, 5, Direction.WEST, 2));
            projectiles = new ArrayList<>();
            winnerId = null;
        }

        public void turnLeft(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank != null) {
                switch (tank.direction) {
                    case NORTH: tank.direction = Direction.WEST; break;
                    case EAST: tank.direction = Direction.NORTH; break;
                    case SOUTH: tank.direction = Direction.EAST; break;
                    case WEST: tank.direction = Direction.SOUTH; break;
                }
            }
        }

        public void turnRight(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank != null) {
                switch (tank.direction) {
                    case NORTH: tank.direction = Direction.EAST; break;
                    case EAST: tank.direction = Direction.SOUTH; break;
                    case SOUTH: tank.direction = Direction.WEST; break;
                    case WEST: tank.direction = Direction.NORTH; break;
                }
            }
        }

        public void moveForward(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank != null) {
                int nextX = tank.x, nextY = tank.y;
                switch (tank.direction) {
                    case NORTH: nextY -= 1; break;
                    case EAST: nextX += 1; break;
                    case SOUTH: nextY += 1; break;
                    case WEST: nextX -= 1; break;
                }
                if (isValidPosition(nextX, nextY)) {
                    tank.x = nextX;
                    tank.y = nextY;
                }
            }
        }

        public void fire(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank != null) {
                int projectileX = tank.x, projectileY = tank.y;
                switch (tank.direction) {
                    case NORTH: projectileY -= 1; break;
                    case EAST: projectileX += 1; break;
                    case SOUTH: projectileY += 1; break;
                    case WEST: projectileX -= 1; break;
                }
                if (isValidPosition(projectileX, projectileY)) {
                    projectiles.add(new Projectile(tank.id, projectileX, projectileY, tank.direction));
                }
            }
        }

        public void tick() {
            List<Projectile> newProjectiles = new ArrayList<>();
            for (Projectile projectile : projectiles) {
                int nextX = projectile.x, nextY = projectile.y;
                switch (projectile.direction) {
                    case NORTH: nextY -= 1; break;
                    case EAST: nextX += 1; break;
                    case SOUTH: nextY += 1; break;
                    case WEST: nextX -= 1; break;
                }
                if (!isValidPosition(nextX, nextY)) {
                    continue; // Remove the projectile if it hits the edge
                }
                for (Tank tank : tanks) {
                    if (tank.x == nextX && tank.y == nextY) {
                        tank.health -= 1;
                        if (!tank.isAlive()) {
                            determineWinner(tank.id);
                        }
                        continue; // Remove the projectile if it hits a tank
                    }
                }
                newProjectiles.add(new Projectile(projectile.ownerId, nextX, nextY, projectile.direction));
            }
            projectiles = newProjectiles;
        }

        private void determineWinner(int destroyedTankId) {
            if (winnerId == null) {
                winnerId = tanks.stream()
                               .mapToInt(Tank::getId)
                               .filter(id -> id != destroyedTankId)
                               .findFirst()
                               .orElse(-1);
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
            throw new IllegalArgumentException("Tank ID not found");
        }

        public List<Projectile> getProjectiles() {
            return Collections.unmodifiableList(projectiles);
        }

        public int getWinnerId() {
            if (winnerId == null) return -1;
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
            if (x < 0 || y < 0 || x >= WIDTH || y >= HEIGHT) return false;
            if (isObstacle(x, y)) return false;
            for (Tank tank : tanks) {
                if (tank.x == x && tank.y == y) return false;
            }
            return true;
        }

        private Tank getTankById(int tankId) {
            for (Tank tank : tanks) {
                if (tank.getId() == tankId) {
                    return tank;
                }
            }
            throw new IllegalArgumentException("Tank ID not found");
        }
    }

    public static class Tank {
        private final int id;
        private int x, y;
        private Direction direction;
        private int health;

        public Tank(int id, int x, int y, Direction direction, int health) {
            this.id = id;
            this.x = x;
            this.y = y;
            this.direction = direction;
            this.health = health;
        }

        public int getId() { return id; }

        public int getX() { return x; }

        public int getY() { return y; }

        public Direction getDirection() { return direction; }

        public int getHealth() { return health; }

        public boolean isAlive() { return health > 0; }
    }

    public static class Projectile {
        private final int ownerId;
        private final int x, y;
        private final Direction direction;

        public Projectile(int ownerId, int x, int y, Direction direction) {
            this.ownerId = ownerId;
            this.x = x;
            this.y = y;
            this.direction = direction;
        }

        public int getOwnerId() { return ownerId; }

        public int getX() { return x; }

        public int getY() { return y; }

        public Direction getDirection() { return direction; }
    }

    public static enum Direction { NORTH, EAST, SOUTH, WEST }
}