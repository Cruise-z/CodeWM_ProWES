import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Main {
    
    public static void main(String[] args) {
        new Arena(); // constructs a fresh Arena, per requirement
    }

    public static class Arena {
        private final int width = 7;
        private final int height = 7;
        private final List<Tank> tanks;
        private final List<Projectile> projectiles;
        private final long seed;
        private int winnerId;
        private final boolean[][] obstacles;
        
        public Arena() {
            this(0L); // Initialize with a default seed
        }
        
        public Arena(long seed) {
            this.seed = seed;
            this.tanks = new ArrayList<>();
            this.projectiles = new ArrayList<>();
            this.winnerId = -1;
            this.obstacles = new boolean[width][height];
            initializeObstacles();
            reset();
        }
        
        private void initializeObstacles() {
            setObstacle(1, 2);
            setObstacle(3, 3);
            setObstacle(0, 5);
        }
        
        private void setObstacle(int x, int y) {
            if (isValidPosition(x, y)) {
                obstacles[x][y] = true;
            }
        }
        
        public void reset() {
            tanks.clear();
            projectiles.clear();
            winnerId = -1;
            addTank(new Tank(1, 1, Direction.EAST, 2));
            addTank(new Tank(2, 5, Direction.WEST, 2));
        }
        
        public void resetWithSeed(long seed) {
            this.seed = seed;
            reset();
        }
        
        private void addTank(Tank tank) {
            tanks.add(tank);
        }
        
        public void turnLeft(int tankId) {
            getTankById(tankId).rotate(-90);
        }
        
        public void turnRight(int tankId) {
            getTankById(tankId).rotate(90);
        }
        
        public void moveForward(int tankId) {
            Tank tank = getTankById(tankId);
            if (!canMove(tank)) return;
            moveTankForward(tank);
        }
        
        private boolean canMove(Tank tank) {
            int nextX = getNextCoordinate(tank.getX(), tank.getDirection());
            int nextY = getNextCoordinate(tank.getY(), tank.getDirection() % 90 == 0 ? tank.getDirection() - 90 : tank.getDirection() + 90);
            return isValidPosition(nextX, nextY) && !isObstacle(nextX, nextY);
        }
        
        private int getNextCoordinate(int coordinate, int direction) {
            if (direction == Direction.NORTH) return coordinate - 1;
            if (direction == Direction.SOUTH) return coordinate + 1;
            if (direction == Direction.EAST) return coordinate + 1;
            if (direction == Direction.WEST) return coordinate - 1;
            throw new IllegalStateException("Invalid direction: " + direction);
        }
        
        private void moveTankForward(Tank tank) {
            tank.setX(getNextCoordinate(tank.getX(), tank.getDirection()));
            tank.setY(getNextCoordinate(tank.getY(), tank.getDirection() % 90 == 0 ? tank.getDirection() - 90 : tank.getDirection() + 90));
        }
        
        public void fire(int tankId) {
            Tank tank = getTankById(tankId);
            if (!canFireProjectile(tank)) return;
            addProjectile(new Projectile(tank.getId(), tank.getX(), tank.getY(), tank.getDirection()));
        }
        
        private boolean canFireProjectile(Tank tank) {
            int nextX = getNextCoordinate(tank.getX(), tank.getDirection());
            int nextY = getNextCoordinate(tank.getY(), tank.getDirection() % 90 == 0 ? tank.getDirection() - 90 : tank.getDirection() + 90);
            return isValidPosition(nextX, nextY) && !isObstacle(nextX, nextY);
        }
        
        private void addProjectile(Projectile projectile) {
            projectiles.add(projectile);
        }
        
        public void tick() {
            List<Projectile> newProjectiles = new ArrayList<>();
            for (Projectile projectile : projectiles) {
                if (!moveProjectile(projectile)) {
                    continue;
                }
                if (resolveProjectileCollision(projectile)) {
                    continue;
                }
                newProjectiles.add(projectile);
            }
            projectiles.clear();
            projectiles.addAll(newProjectiles);
            determineWinner();
        }
        
        private boolean moveProjectile(Projectile projectile) {
            projectile.setX(getNextCoordinate(projectile.getX(), projectile.getDirection()));
            projectile.setY(getNextCoordinate(projectile.getY(), projectile.getDirection() % 90 == 0 ? projectile.getDirection() - 90 : projectile.getDirection() + 90));
            return isValidPosition(projectile.getX(), projectile.getY()) && !isObstacle(projectile.getX(), projectile.getY());
        }
        
        private boolean resolveProjectileCollision(Projectile projectile) {
            for (Tank tank : tanks) {
                if (!tank.isAlive()) continue;
                if (projectile.getX() == tank.getX() && projectile.getY() == tank.getY()) {
                    tank.takeDamage();
                    if (!tank.isAlive()) {
                        winnerId = projectile.getOwnerId() == 1 ? 2 : 1;
                    }
                    return true; // projectile collides and is destroyed
                }
            }
            return false;
        }
        
        private void determineWinner() {
            if (tanks.stream().filter(Tank::isAlive).count() == 1) {
                winnerId = tanks.stream().filter(Tank::isAlive).findFirst().map(Tank::getId).orElse(-1);
            }
        }
        
        public Tank getTank(int tankId) {
            return getTankById(tankId);
        }
        
        private Tank getTankById(int tankId) {
            for (Tank tank : tanks) {
                if (tank.getId() == tankId) {
                    return tank;
                }
            }
            throw new IllegalArgumentException("Tank ID not found: " + tankId);
        }
        
        public List<Tank> getTanks() {
            return Collections.unmodifiableList(tanks);
        }
        
        public List<Projectile> getProjectiles() {
            return Collections.unmodifiableList(projectiles);
        }
        
        public int getWinnerId() {
            return winnerId;
        }
        
        public boolean isObstacle(int x, int y) {
            if (!isValidPosition(x, y)) return true;
            return obstacles[x][y];
        }
        
        private boolean isValidPosition(int x, int y) {
            return x >= 0 && x < width && y >= 0 && y < height;
        }
    }
    
    public static enum Direction {
        NORTH(90),
        EAST(0),
        SOUTH(270),
        WEST(180);
        
        private final int degree;

        Direction(int degree) {
            this.degree = degree;
        }

        public int getValue() {
            return degree;
        }
    }
    
    public static class Tank {
        private final int id;
        private int x, y, direction;
        private int health;
        
        public Tank(int id, int x, int y, Direction direction, int health) {
            this.id = id;
            this.x = x;
            this.y = y;
            this.direction = direction.getValue();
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
            for (Direction dir : Direction.values()) {
                if (dir.getValue() == this.direction) return dir;
            }
            throw new IllegalStateException("Invalid direction: " + this.direction);
        }
        
        public int getHealth() {
            return health;
        }
        
        public boolean isAlive() {
            return health > 0;
        }
        
        public void setX(int x) {
            this.x = x;
        }
        
        public void setY(int y) {
            this.y = y;
        }
        
        public void setDirection(Direction direction) {
            this.direction = direction.getValue();
        }
        
        public void rotate(int degree) {
            this.direction = Math.floorMod(this.direction + degree, 360);
            for (Direction dir : Direction.values()) {
                if (this.direction == dir.getValue()) break;
            }
        }
        
        public void takeDamage() {
            this.health--;
        }
    }
    
    public static class Projectile {
        private final int ownerId;
        private int x, y, direction;
        
        public Projectile(int ownerId, int startX, int startY, Direction direction) {
            this.ownerId = ownerId;
            this.x = getNextCoordinate(startX, direction, 1); 
            this.y = getNextCoordinate(startY, direction, (direction.getValue() % 90 == 0) ? direction.getValue() - 90 : direction.getValue() + 90);
            this.direction = direction.getValue();
        }
        
        private int getNextCoordinate(int coordinate, Direction direction, int offset) {
            if (direction.getValue() == Direction.NORTH.getValue()) return coordinate - offset;
            if (direction.getValue() == Direction.SOUTH.getValue()) return coordinate + offset;
            if (direction.getValue() == Direction.EAST.getValue()) return coordinate + offset;
            if (direction.getValue() == Direction.WEST.getValue()) return coordinate - offset;
            throw new IllegalStateException("Invalid direction: " + direction.getValue());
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
            for (Direction dir : Direction.values()) {
                if (this.direction == dir.getValue()) return dir;
            }
            throw new IllegalStateException("Invalid direction: " + this.direction);
        }
    }
}