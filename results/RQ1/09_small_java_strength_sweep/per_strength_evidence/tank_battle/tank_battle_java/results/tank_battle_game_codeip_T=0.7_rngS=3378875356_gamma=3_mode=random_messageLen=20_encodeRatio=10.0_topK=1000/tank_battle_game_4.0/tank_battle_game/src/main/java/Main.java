
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class Main {

    // A01 | Main | public static void main(String[] args) | Entry point
    public static void main(String[] args) {}

    // A15 | Main.Direction | public enum Direction { NORTH, EAST, SOUTH, WEST }
    public static enum Direction {
        NORTH, EAST, SOUTH, WEST
    }

    // A03 - A14 | Main.Arena | ... Various Arena methods and attributes
    public static class Arena {
        private static final int ARENA_WIDTH = 7;
        private static final int ARENA_HEIGHT = 7;
        private static final Set<List<Integer>> OBSTACLES = Set.of(
            List.of(1, 2), List.of(3, 3), List.of(0, 5)
        );

        private List<Tank> tanks;
        private List<Projectile> projectiles;
        private Integer winnerId;
        private long seed; // Placeholder for future randomization, currently unused

        // A02 | Main.Arena | public Arena() | Constructs a new arena with default fixture
        public Arena() {
            reset();
        }

        // A03 | Main.Arena | public void reset() | Resets the arena to the initial fixture
        public void reset() {
            tanks = new ArrayList<>();
            tanks.add(new Tank(1, 1, Direction.EAST, 2));
            tanks.add(new Tank(2, 5, Direction.WEST, 2));
            projectiles = new ArrayList<>();
            winnerId = -1;
            seed = System.currentTimeMillis(); // Placeholder value to mimic seeding
        }

        // A04 | Main.Arena | public void resetWithSeed(long seed) | Deterministic reset honoring the provided seed
        public void resetWithSeed(long seed) {
            tanks = new ArrayList<>();
            tanks.add(new Tank(1, 1, Direction.EAST, 2));
            tanks.add(new Tank(2, 5, Direction.WEST, 2));
            projectiles = new ArrayList<>();
            winnerId = -1;
            this.seed = seed;
        }

        // A05 | Main.Arena | public void turnLeft(int tankId) | Rotates the specified tank 90 degrees left
        public void turnLeft(int tankId) {
            Tank tank = getTank(tankId);
            if (tank != null) {
                Direction currentDir = tank.getDirection();
                Direction newDir = Direction.values()[(currentDir.ordinal() + 3) % Direction.values().length];
                tank.setDirection(newDir);
            }
        }

        // A06 | Main.Arena | public void turnRight(int tankId) | Rotates the specified tank 90 degrees right
        public void turnRight(int tankId) {
            Tank tank = getTank(tankId);
            if (tank != null) {
                Direction currentDir = tank.getDirection();
                Direction newDir = Direction.values()[(currentDir.ordinal() + 1) % Direction.values().length];
                tank.setDirection(newDir);
            }
        }

        // A07 | Main.Arena | public void moveForward(int tankId) | Attempts to move the tank forward
        public void moveForward(int tankId) {
            Tank tank = getTank(tankId);
            if (tank != null) {
                Direction dir = tank.getDirection();
                int newX = tank.getX();
                int newY = tank.getY();
                
                switch(dir) {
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

                if(isValidMove(newX, newY)) {
                    tank.setX(newX);
                    tank.setY(newY);
                }
            }
        }

        // A08 | Main.Arena | public void fire(int tankId) | Spawns a projectile in front of the tank
        public void fire(int tankId) {
            Tank tank = getTank(tankId);
            if (tank != null) {
                Direction dir = tank.getDirection();
                int startX = tank.getX();
                int startY = tank.getY();
                
                switch(dir) {
                    case NORTH:
                        startY--;
                        break;
                    case EAST:
                        startX++;
                        break;
                    case SOUTH:
                        startY++;
                        break;
                    case WEST:
                        startX--;
                        break;
                }

                if(isValidMove(startX, startY) && !isObstacle(startX, startY)) {
                    projectiles.add(new Projectile(tankId, startX, startY, dir));
                }
            }
        }

        // A09 | Main.Arena | public void tick() | Advances every projectile and resolves collisions
        public void tick() {
            for(Projectile proj : new ArrayList<>(projectiles)) {
                Direction dir = proj.getDirection();
                int newX = proj.getX();
                int newY = proj.getY();
                
                switch(dir) {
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

                if(isValidMove(newX, newY) && !isObstacle(newX, newY)) {
                    proj.setX(newX);
                    proj.setY(newY);

                    // Check for collisions
                    for(Tank tank : tanks) {
                        if(tank.getX() == newX && tank.getY() == newY) {
                            projectiles.remove(proj);
                            int damage = Math.max(tank.getHealth() - 1, 0);
                            tank.setHealth(damage);
                            if(tank.getHealth() == 0) tanks.remove(tank);

                            // Update winner if only one tank remains
                            if(tanks.size() == 1) winnerId = tanks.get(0).getId();
                            break;
                        }
                    }
                } else {
                    projectiles.remove(proj); // Remove if out-of-bounds or obstacle collision
                }
            }
        }

        // A10 | Main.Arena | public List<Tank> getTanks() | Returns an unmodifiable snapshot list of tanks
        public List<Tank> getTanks() {
            return Collections.unmodifiableList(new ArrayList<>(tanks));
        }

        // A11 | Main.Arena | public Tank getTank(int tankId) | Returns the tank with the given id
        public Tank getTank(int tankId) {
            for(Tank tank : tanks) {
                if(tank.getId() == tankId) return tank;
            }
            return null; // Should not happen in the default fixture
        }

        // A12 | Main.Arena | public List<Projectile> getProjectiles() | Returns an unmodifiable snapshot list of projectiles
        public List<Projectile> getProjectiles() {
            return Collections.unmodifiableList(new ArrayList<>(projectiles));
        }

        // A13 | Main.Arena | public int getWinnerId() | Returns the winning tank id if one exists
        public int getWinnerId() {
            return winnerId;
        }

        // A14 | Main.Arena | public boolean isObstacle(int x, int y) | Checks if the cell contains an obstacle
        public boolean isObstacle(int x, int y) {
            for(List<Integer> obstacle : OBSTACLES) {
                if(obstacle.get(0) == x && obstacle.get(1) == y) return true;
            }
            return false;
        }

        // Helper function to check if the move is valid within boundaries and no obstacle
        private boolean isValidMove(int x, int y) {
            if(x < 0 || x >= ARENA_WIDTH || y < 0 || y >= ARENA_HEIGHT) return false;
            if(isObstacle(x, y)) return false;
            for(Tank tank : tanks) {
                if(tank.getX() == x && tank.getY() == y) return false;
            }
            return true;
        }
    }

    // A16 - A20 | Main.Tank | ... Various Tank methods and attributes
    public static class Tank {
        private final int id;
        private int x;
        private int y;
        private Direction direction;
        private int health;

        public Tank(int id, int x, Direction direction, int health) {
            this.id = id;
            this.x = x;
            this.y = y;
            this.direction = direction;
            this.health = health;
        }

        // A16 | Main.Tank | public int getId() | Returns the tank's id (1 or 2 in the default fixture)
        public int getId() {
            return id;
        }

        // A17 | Main.Tank | public int getX() | Returns the tank's current x-coordinate
        public int getX() {
            return x;
        }

        // Setter for x coordinate (internal use)
        public void setX(int x) {
            this.x = x;
        }

        // A18 | Main.Tank | public int getY() | Returns the tank's current y-coordinate
        public int getY() {
            return y;
        }

        // Setter for y coordinate (internal use)
        public void setY(int y) {
            this.y = y;
        }

        // A19 | Main.Tank | public Direction getDirection() | Returns the tank's direction
        public Direction getDirection() {
            return direction;
        }

        // Setter for direction (internal use)
        public void setDirection(Direction direction) {
            this.direction = direction;
        }

        // A20 | Main.Tank | public int getHealth() | Returns the tank's health (initially fixed; damage reduces it deterministically)
        public int getHealth() {
            return health;
        }

        // Setter for health (internal use)
        public void setHealth(int health) {
            this.health = health;
        }

        // A21 | Main.Tank | public boolean isAlive() | Returns if the tank is still alive
        public boolean isAlive() {
            return health > 0;
        }
    }

    // A22 - A25 | Main.Projectile | ... Various Projectile methods and attributes
    public static class Projectile {
        private final int ownerId;
        private int x;
        private int y;
        private Direction direction;

        public Projectile(int ownerId, int x, int y, Direction direction) {
            this.ownerId = ownerId;
            this.x = x;
            this.y = y;
            this.direction = direction;
        }

        // A22 | Main.Projectile | public int getOwnerId() | Returns the projectile's tank owner id
        public int getOwnerId() {
            return ownerId;
        }

        // A23 | Main.Projectile | public int getX() | Returns the projectile's current x-coordinate
        public int getX() {
            return x;
        }

        // Setter for x coordinate (internal use)
        public void setX(int x) {
            this.x = x;
        }

        // A24 | Main.Projectile | public int getY() | Returns the projectile's current y-coordinate
        public int getY() {
            return y;
        }

        // Setter for y coordinate (internal use)
        public void setY(int y) {
            this.y = y;
        }

        // A25 | Main.Projectile | public Direction getDirection() | Returns the projectile's direction
        public Direction getDirection() {
            return direction;
        }
    }
}