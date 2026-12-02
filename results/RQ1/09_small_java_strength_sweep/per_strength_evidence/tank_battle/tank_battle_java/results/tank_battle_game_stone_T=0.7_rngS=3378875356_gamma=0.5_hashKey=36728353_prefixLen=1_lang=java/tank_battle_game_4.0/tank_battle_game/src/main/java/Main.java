import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Main {
    
    public static void main(String[] args) {
        new Arena(); // constructs a fresh Arena, per requirement A01
    }

    public static class Arena {
        private static final int WIDTH = 7;
        private static final int HEIGHT = 7;
        private static final int[][] OBSTACLES = {{1, 2}, {3, 3}, {0, 5}};
        
        private List<Tank> tanks;
        private List<Projectile> projectiles;
        private int winnerId;
        
        public Arena() {
            reset();
        }
        
        public void reset() {
            resetWithSeed(0L); // use a default deterministic seed
        }
        
        public void resetWithSeed(long seed) {
            tanks = new ArrayList<>();
            tanks.add(new Tank(1, 1, 0, Direction.EAST, 2)); // tank 1 at (1,1) facing east
            tanks.add(new Tank(2, 5, 0, Direction.WEST, 2)); // tank 2 at (5,1) facing west
            projectiles = new ArrayList<>();
            winnerId = -1;
        }
        
        public void turnLeft(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank != null) {
                tank.setDirection(Direction.values()[(tank.getDirection().ordinal() + 3) % 4]);
            }
        }
        
        public void turnRight(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank != null) {
                tank.setDirection(Direction.values()[(tank.getDirection().ordinal() + 1) % 4]);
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
                    continue; // projectile removed
                }
                Tank hitTank = getTankAtPosition(newX, newY);
                if (hitTank != null) {
                    hitTank.takeDamage(1);
                    if (!hitTank.isAlive()) {
                        winnerId = (hitTank.getId() == 1) ? 2 : 1;
                    }
                    continue; // projectile removed
                }
                newProjectiles.add(new Projectile(projectile.getOwnerId(), newX, newY, projectile.getDirection()));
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
        
        private Tank getTankAtPosition(int x, int y) {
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
        
        public void takeDamage(int amount) {
            this.health -= amount;
            if (this.health < 0) {
                this.health = 0;
            }
        }
        
        public boolean isAlive() {
            return health > 0;
        }
    }
    
    public static class Projectile {
        private final int ownerId;
        private final int x;
        private final int y;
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
        NORTH,
        EAST,
        SOUTH,
        WEST
    }
}