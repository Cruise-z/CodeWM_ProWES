
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Main {
    public static class Arena {
        private static final int WIDTH = 7;
        private static final int HEIGHT = 7;
        private static final int[][] OBSTACLES = {{1, 2}, {3, 3}, {0, 5}};
        
        private int winnerId;
        private final List<Tank> tanks;
        private final List<Projectile> projectiles;
        
        public Arena() {
            winnerId = -1;
            tanks = new ArrayList<>();
            projectiles = new ArrayList<>();
            reset();
        }
        
        public void reset() {
            winnerId = -1;
            tanks.clear();
            projects.clear();
            
            tanks.add(new Tank(1, 1, 0, 2, Direction.EAST));
            tanks.add(new Tank(2, 5, 1, 2, Direction.WEST));
        }
        
        public void resetWithSeed(long seed) {
            // For now, seed has no effect on behavior as the reset is deterministic
            reset();
        }
        
        public void turnLeft(int tankId) {
            Tank tank = getTank(tankId);
            if (tank == null) return;
            switch (tank.direction) {
                case NORTH: tank.direction = Direction.WEST; break;
                case EAST: tank.direction = Direction.NORTH; break;
                case SOUTH: tank.direction = Direction.EAST; break;
                case WEST: tank.direction = Direction.SOUTH; break;
            }
        }
        
        public void turnRight(int tankId) {
            Tank tank = getTank(tankId);
            if (tank == null) return;
            switch (tank.direction) {
                case NORTH: tank.direction = Direction.EAST; break;
                case EAST: tank.direction = Direction.SOUTH; break;
                case SOUTH: tank.direction = Direction.WEST; break;
                case WEST: tank.direction = Direction.NORTH; break;
            }
        }
        
        public void moveForward(int tankId) {
            Tank tank = getTank(tankId);
            if (tank == null) return;
            int newX = tank.x, newY = tank.y;
            switch (tank.direction) {
                case NORTH: newY -= 1; break;
                case EAST: newX += 1; break;
                case SOUTH: newY += 1; break;
                case WEST: newX -= 1; break;
            }
            if (isInBounds(newX, newY) && !isObstacle(newX, newY)) {
                tank.x = newX;
                tank.y = newY;
            }
        }
        
        public void fire(int tankId) {
            Tank tank = getTank(tankId);
            if (tank == null) return;
            int newX = tank.x, newY = tank.y;
            switch (tank.direction) {
                case NORTH: newY -= 1; break;
                case EAST: newX += 1; break;
                case SOUTH: newY += 1; break;
                case WEST: newX -= 1; break;
            }
            if (isInBounds(newX, newY) && !isObstacle(newX, newY)) {
                projectiles.add(new Projectile(tankId, newX, newY, tank.direction));
            }
        }
        
        public void tick() {
            List<Projectile> toRemove = new ArrayList<>();
            for (Projectile p : projectiles) {
                int newX = p.x, newY = p.y;
                switch (p.direction) {
                    case NORTH: newY -= 1; break;
                    case EAST: newX += 1; break;
                    case SOUTH: newY += 1; break;
                    case WEST: newX -= 1; break;
                }
                if (isInBounds(newX, newY)) {
                    p.x = newX;
                    p.y = newY;
                    for (Tank t : tanks) {
                        if (t.id != p.ownerId && p.x == t.x && p.y == t.y) {
                            t.health -= 1;
                            toRemove.add(p);
                            break;
                        }
                    }
                } else {
                    toRemove.add(p);
                }
            }
            for (Projectile p : toRemove) {
                projectiles.remove(p);
                if (tanks.stream().noneMatch(t -> p.x == t.x && p.y == t.y)) {
                    for (Tank t : tanks) {
                        if (t.id != p.ownerId) {
                            t.takeDamage();
                        }
                    }
                }
            }
            for (Tank t : tanks) {
                if (t.health <= 0) {
                    tanks.remove(t);
                }
            }
            if (tanks.size() == 1) {
                winnerId = tanks.get(0).id;
            }
        }
        
        private boolean isInBounds(int x, int y) {
            return x >= 0 && x < WIDTH && y >= 0 && y < HEIGHT;
        }
        
        private boolean isObstacle(int x, int y) {
            for (int[] obstacle : OBSTACLES) {
                if (obstacle[0] == x && obstacle[1] == y) {
                    return true;
                }
            }
            return false;
        }
        
        private Tank getTank(int tankId) {
            for (Tank tank : tanks) {
                if (tank.id == tankId) {
                    return tank;
                }
            }
            return null;
        }
        
        public int getWinnerId() {
            return winnerId;
        }
        
        public Tank getTank(int tankId) {
            return getTank(tankId);
        }
        
        public List<Tank> getTanks() {
            return Collections.unmodifiableList(tanks);
        }
        
        public List<Projectile> getProjectiles() {
            return Collections.unmodifiableList(projectiles);
        }
    }
    
    public static class Tank {
        private final int id;
        private int x;
        private int y;
        private int health;
        private Direction direction;
        
        public Tank(int id, int x, int y, int health, Direction direction) {
            this.id = id;
            this.x = x;
            this.y = y;
            this.health = health;
            this.direction = direction;
        }
        
        private void takeDamage() {
            health--;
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
        
        public int getHealth() {
            return health;
        }
        
        public Direction getDirection() {
            return direction;
        }
        
        public boolean isAlive() {
            return health > 0;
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
    
    public static class Direction {
        private Direction() {}
        
        public static final Direction NORTH = new Direction();
        public static final Direction EAST = new Direction();
        public static final Direction SOUTH = new Direction();
        public static final Direction WEST = new Direction();
    }
    
    public static void main(String[] args) {
        new Arena();
    }
}