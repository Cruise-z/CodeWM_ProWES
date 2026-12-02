import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Main {
    
    public static void main(String[] args) {
        new Arena(); // Constructs a new Arena instance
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
            tanks.add(new Tank(1, 1, 0, 2)); // Tank 1 at (1,1), facing EAST, health=2
            tanks.add(new Tank(2, 5, 2, 2)); // Tank 2 at (5,1), facing WEST, health=2
            projectiles = new ArrayList<>();
            winnerId = -1;
        }

        public void turnLeft(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank != null) {
                tank.setDirection((tank.getDirection() + 3) % 4);
            }
        }

        public void turnRight(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank != null) {
                tank.setDirection((tank.getDirection() + 1) % 4);
            }
        }

        public void moveForward(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank != null) {
                int newX = tank.getX();
                int newY = tank.getY();
                switch (tank.getDirection()) {
                    case 0: newY--; break; // NORTH
                    case 1: newX++; break; // EAST
                    case 2: newY++; break; // SOUTH
                    case 3: newX--; break; // WEST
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
                int direction = tank.getDirection();
                switch (direction) {
                    case 0: projectileY--; break; // NORTH
                    case 1: projectileX++; break; // EAST
                    case 2: projectileY++; break; // SOUTH
                    case 3: projectileX--; break; // WEST
                }
                if (isValidPosition(projectileX, projectileY) && !isObstacle(projectileX, projectileY)) {
                    projectiles.add(new Projectile(tank.getId(), projectileX, projectileY, direction));
                }
            }
        }

        public void tick() {
            List<Projectile> newProjectiles = new ArrayList<>();
            for (Projectile projectile : projectiles) {
                int newX = projectile.getX();
                int newY = projectile.getY();
                switch (projectile.getDirection()) {
                    case 0: newY--; break; // NORTH
                    case 1: newX++; break; // EAST
                    case 2: newY++; break; // SOUTH
                    case 3: newX--; break; // WEST
                }
                if (isValidPosition(newX, newY) && !isObstacle(newX, newY)) {
                    projectile.setX(newX);
                    projectile.setY(newY);
                    boolean collision = false;
                    for (Tank tank : tanks) {
                        if (tank.getX() == newX && tank.getY() == newY) {
                            tank.setHealth(tank.getHealth() - 1);
                            collision = true;
                            if (!tank.isAlive()) {
                                if (winnerId == -1) {
                                    winnerId = tank.getId() == 1 ? 2 : 1;
                                }
                            }
                            break;
                        }
                    }
                    if (!collision) {
                        newProjectiles.add(projectile);
                    }
                }
            }
            projectiles = newProjectiles;
            updateWinState();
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

        private void updateWinState() {
            int aliveTanks = 0;
            for (Tank tank : tanks) {
                if (tank.isAlive()) {
                    aliveTanks++;
                }
            }
            if (aliveTanks == 1) {
                winnerId = tanks.stream().filter(Tank::isAlive).findFirst().map(Tank::getId).orElse(-1);
            }
        }
    }

    public static class Tank {
        private final int id;
        private int x;
        private int y;
        private int direction; // 0: NORTH, 1: EAST, 2: SOUTH, 3: WEST
        private int health;

        public Tank(int id, int x, int y, int health) {
            this.id = id;
            this.x = x;
            this.y = y;
            this.direction = 1; // Default to EAST
            this.health = health;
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

        public int getDirection() {
            return direction;
        }

        public void setDirection(int direction) {
            this.direction = direction;
        }

        public int getHealth() {
            return health;
        }

        public void setHealth(int health) {
            this.health = health;
        }

        public boolean isAlive() {
            return health > 0;
        }
    }

    public static class Projectile {
        private final int ownerId;
        private int x;
        private int y;
        private final int direction; // 0: NORTH, 1: EAST, 2: SOUTH, 3: WEST

        public Projectile(int ownerId, int x, int y, int direction) {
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

        public int getDirection() {
            return direction;
        }
    }

    public enum Direction {
        NORTH, EAST, SOUTH, WEST
    }
}