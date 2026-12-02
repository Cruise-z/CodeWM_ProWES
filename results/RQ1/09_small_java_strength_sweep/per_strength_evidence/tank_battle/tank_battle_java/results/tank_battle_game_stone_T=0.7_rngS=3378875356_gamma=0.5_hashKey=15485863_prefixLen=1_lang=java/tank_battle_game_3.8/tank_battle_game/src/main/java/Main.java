import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Entry point; constructs a fresh Arena and returns immediately without I/O or external effects.
        new Arena();
    }

    public static class Arena {
        private static final int ARENA_WIDTH = 7;
        private static final int ARENA_HEIGHT = 7;
        private static final int[][] OBSTACLE_MAP = {
            {1, 2},
            {3, 3},
            {0, 5}
        };
        
        private List<Tank> tanks;
        private List<Projectile> projectiles;
        private int winnerId;

        public Arena() {
            reset();
        }

        public void reset() {
            resetWithSeed(0L); // Use a default seed of 0 for simplicity
        }

        public void resetWithSeed(long seed) {
            tanks = new ArrayList<>();
            projectiles = new ArrayList<>();
            winnerId = -1;

            tanks.add(new Tank(1, 1, 1, Direction.EAST, 2));
            tanks.add(new Tank(2, 5, 1, Direction.WEST, 2));
        }

        public void turnLeft(int tankId) {
            Tank tank = getTank(tankId);
            if (tank != null) {
                switch (tank.getDirection()) {
                    case NORTH:
                        tank.direction = Direction.WEST;
                        break;
                    case EAST:
                        tank.direction = Direction.NORTH;
                        break;
                    case SOUTH:
                        tank.direction = Direction.EAST;
                        break;
                    case WEST:
                        tank.direction = Direction.SOUTH;
                        break;
                }
            }
        }

        public void turnRight(int tankId) {
            Tank tank = getTank(tankId);
            if (tank != null) {
                switch (tank.getDirection()) {
                    case NORTH:
                        tank.direction = Direction.EAST;
                        break;
                    case EAST:
                        tank.direction = Direction.SOUTH;
                        break;
                    case SOUTH:
                        tank.direction = Direction.WEST;
                        break;
                    case WEST:
                        tank.direction = Direction.NORTH;
                        break;
                }
            }
        }

        public void moveForward(int tankId) {
            Tank tank = getTank(tankId);
            if (tank != null) {
                int newX = tank.x;
                int newY = tank.y;
                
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
                    tank.x = newX;
                    tank.y = newY;
                }
            }
        }

        public void fire(int tankId) {
            Tank tank = getTank(tankId);
            if (tank != null) {
                int newX = tank.x;
                int newY = tank.y;
                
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
                    projectiles.add(new Projectile(tank.id, newX, newY, tank.direction));
                }
            }
        }

        public void tick() {
            List<Projectile> newProjectiles = new ArrayList<>(projectiles);

            for (Projectile projectile : projectiles) {
                int newX = projectile.x;
                int newY = projectile.y;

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
                    projectile.x = newX;
                    projectile.y = newY;
                    
                    // Check for tank collision
                    for (Tank tank : tanks) {
                        if (projectile.x == tank.x && projectile.y == tank.y) {
                            tank.health -= 1;
                            if (!tank.isAlive()) {
                                tanks.remove(tank);
                                if (tanks.size() == 1) {
                                    winnerId = tanks.get(0).getId();
                                }
                            }
                            newProjectiles.remove(projectile);
                            break;
                        }
                    }
                } else {
                    // Remove projectile if it hits an obstacle or goes out of bounds
                    newProjectiles.remove(projectile);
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
            for (int[] obstacle : OBSTACLE_MAP) {
                if (obstacle[0] == x && obstacle[1] == y) {
                    return true;
                }
            }
            return false;
        }

        private boolean isValidPosition(int x, int y) {
            return x >= 0 && x < ARENA_WIDTH && y >= 0 && y < ARENA_HEIGHT;
        }
    }

    public static class Tank {
        public final int id;
        public int x;
        public int y;
        public Direction direction;
        public int health;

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

    public enum Direction {
        NORTH, EAST, SOUTH, WEST
    }
}