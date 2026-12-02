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

        private final int[][] obstacles = new int[][]{
            {1, 2}, {3, 3}, {0, 5}
        };

        public Arena() {
            this(42L); // using default seed for deterministic resetWithSeed
        }

        public Arena(long seed) {
            this.seed = seed;
            this.tanks = new ArrayList<>();
            this.projectiles = new ArrayList<>();
            reset();
        }

        public void reset() {
            resetWithSeed(this.seed);
        }

        public void resetWithSeed(long seed) {
            this.tanks.clear();
            this.projectiles.clear();
            this.winnerId = -1;
            this.tanks.add(new Tank(1, 1, Direction.EAST, 2));
            this.tanks.add(new Tank(2, 5, 1, Direction.WEST, 2));
        }

        public void turnLeft(int tankId) {
            for (Tank tank : tanks) {
                if (tank.getId() == tankId) {
                    tank.turnLeft();
                    break;
                }
            }
        }

        public void turnRight(int tankId) {
            for (Tank tank : tanks) {
                if (tank.getId() == tankId) {
                    tank.turnRight();
                    break;
                }
            }
        }

        public void moveForward(int tankId) {
            for (Tank tank : tanks) {
                if (tank.getId() == tankId) {
                    int nextX = tank.getX(), nextY = tank.getY();
                    switch (tank.getDirection()) {
                        case NORTH:
                            nextY -= 1;
                            break;
                        case EAST:
                            nextX += 1;
                            break;
                        case SOUTH:
                            nextY += 1;
                            break;
                        case WEST:
                            nextX -= 1;
                            break;
                    }

                    if (!isObstacle(nextX, nextY) && nextX >= 0 && nextX < width && nextY >= 0 && nextY < height) {
                        tank.setPosition(nextX, nextY);
                    }

                    break;
                }
            }
        }

        public void fire(int tankId) {
            for (Tank tank : tanks) {
                if (tank.getId() == tankId) {
                    Direction dir = tank.getDirection();
                    int startX = tank.getX(), startY = tank.getY();
                    switch (dir) {
                        case NORTH:
                            startY -= 1;
                            break;
                        case EAST:
                            startX += 1;
                            break;
                        case SOUTH:
                            startY += 1;
                            break;
                        case WEST:
                            startX -= 1;
                            break;
                    }

                    if (!isObstacle(startX, startY) && startX >= 0 && startX < width && startY >= 0 && startY < height) {
                        projectiles.add(new Projectile(tank.getId(), startX, startY, dir));
                    }

                    break;
                }
            }
        }

        public void tick() {
            for (int i = 0; i < projectiles.size(); i++) {
                Projectile projectile = projectiles.get(i);

                int nextX = projectile.getX(), nextY = projectile.getY();
                switch (projectile.getDirection()) {
                    case NORTH:
                        nextY -= 1;
                        break;
                    case EAST:
                        nextX += 1;
                        break;
                    case SOUTH:
                        nextY += 1;
                        break;
                    case WEST:
                        nextX -= 1;
                        break;
                }

                if (!isValidPosition(nextX, nextY)) {
                    projectiles.remove(projectile);
                    i--; // Adjust index since list size decreased
                    continue;
                }

                if (isObstacle(nextX, nextY)) {
                    projectiles.remove(projectile);
                    i--; // Adjust index since list size decreased
                    continue;
                }

                for (Tank tank : tanks) {
                    if (!tank.isAlive())
                        continue;

                    if (nextX == tank.getX() && nextY == tank.getY()) {
                        projectile.hitTarget();
                        projectile = projectiles.remove(i);
                        if (!tank.isDestroyedAfterCollision()) {
                            i--; // Adjust index since list size decreased
                        } else {
                            checkWinnerState();
                        }
                    }
                }

                if (!projectile.isRemoved()) {
                    projectile.setX(nextX);
                    projectile.setY(nextY);
                }
            }
        }

        private void checkWinnerState() {
            List<Tank> aliveTanks = tanks.stream().filter(Tank::isAlive).toList();

            if (aliveTanks.isEmpty()) {
                winnerId = -1; // No tanks left alive
            } else if (aliveTanks.size() == 1) {
                winnerId = aliveTanks.get(0).getId();
            } else {
                winnerId = -1; // Multiple tanks still alive
            }
        }

        public java.util.List<Tank> getTanks() {
            return Collections.unmodifiableList(tanks);
        }

        public Tank getTank(int tankId) {
            for (Tank tank : tanks) {
                if (tank.getId() == tankId) return tank;
            }
            throw new IllegalStateException("Tank ID not found");
        }

        public java.util.List<Projectile> getProjectiles() {
            return Collections.unmodifiableList(projectiles);
        }

        public int getWinnerId() {
            return winnerId;
        }

        public boolean isObstacle(int x, int y) {
            for (int[] obstacle : obstacles) {
                if (obstacle[0] == x && obstacle[1] == y) return true;
            }
            return false;
        }

        private boolean isValidPosition(int x, int y) {
            return x >= 0 && x < width && y >= 0 && y < height;
        }
    }

    public static enum Direction { NORTH, EAST, SOUTH, WEST }

    public static class Tank {
        private final int id;
        private final Direction initialDirection;
        private final int initialHealth;

        private int x, y, health;
        private Direction currentDirection;
        private boolean isDestroyed = false;

        public Tank(int id, int startX, int startY, Direction startDirection, int startHealth) {
            this.id = id;
            this.initialDirection = startDirection;
            this.initialHealth = startHealth;

            this.currentDirection = startDirection;
            this.health = startHealth;

            this.setPosition(startX, startY);
            this.setInitialDirection(startDirection);
            this.setInitialHealth(startHealth);
        }

        private void setInitialDirection(Direction startDirection) {}

        private void setInitialHealth(int startHealth) {}

        public int getId() { return id; }

        public int getX() { return x; }

        public int getY() { return y; }

        public Direction getDirection() { return currentDirection; }

        public int getHealth() { return health; }

        public boolean isAlive() { return !isDestroyed && health > 0; }

        public void setPosition(int newX, int newY) { this.x = newX; this.y = newY;}

        public void setHealth(int newHealth) { this.health = newHealth; }

        public void setDestroyed(boolean value) { this.isDestroyed = value;}

        public void turnLeft() { this.currentDirection = rotateLeft(currentDirection);}

        public void turnRight() { this.currentDirection = rotateRight(currentDirection);}

        public boolean isDestroyedAfterCollision() {
            this.setHealth(this.getHealth() - 1); 

            if (!this.isAlive()){
                this.setDestroyed(true);   
            } 
            else {     
              return false;
            } 
            return true;      
        }  

        private Direction rotateLeft(Direction currentDir) {
            if (currentDir.equals(Direction.NORTH)) return Direction.WEST;
            if (currentDir.equals(Direction.WEST)) return Direction.SOUTH;
            if (currentDir.equals(Direction.SOUTH)) return Direction.EAST;
            if (currentDir.equals(Direction.EAST)) return Direction.NORTH;            
            throw new IllegalStateException(); // Unreachable code
        }        

        private Direction rotateRight(Direction currentDir) {     
            if (currentDir.equals(Direction.NORTH)) return Direction.EAST;
            if (currentDir.equals(Direction.EAST)) return Direction.SOUTH;            
            if (currentDir.equals(Direction.SOUTH)) return Direction.WEST;
            if (currentDir.equals(Direction.WEST)) return Direction.NORTH;            
            throw new IllegalStateException(); // Unreachable code          
        } 
   }
    
   public static class Projectile {

       private final int ownerId;
       private final Direction initialDirection;
  
       private int x, y;
       private Direction currentDirection;
       private boolean isRemoved = false;

        public Projectile(int ownerId, int startX, int startY, Direction startDirection) {             
            this.ownerId = ownerId;
            this.initialDirection = startDirection;
            
            this.currentDirection = startDirection;
            
            this.setPosition(startX, startY);
            this.setInitialDirection(startDirection);
        }  

        private void setInitialDirection(Direction startDirection) {}

        public int getOwnerId() { return ownerId;}

        public int getX() { return x; }

        public int getY() { return y; }

        public Direction getDirection() { return currentDirection; }

        public boolean isRemoved() { return isRemoved;}        

        public void setPosition(int newX, int newY) { this.x = newX; this.y = newY;}

        public void setRemoved(boolean value) { this.isRemoved = value;}

        public void setX(int newX) { this.x = newX; }

        public void setY(int newY) { this.y = newY;}

        public void hitTarget() { this.setRemoved(true); }         
     }
}