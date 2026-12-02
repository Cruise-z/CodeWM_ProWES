import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public class Main {

    public static void main(String[] args) {
        // Constructs a new Arena and returns immediately without I/O or external effects.
        new Arena();
    }

    public static class Arena {
        private static final int ARENA_WIDTH = 7;
        private static final int ARENA_HEIGHT = 7;
        private static final Map<Integer, Tank> tanks;
        private static final List<Projectile> projectiles;
        private int winnerId;
        private long seed; // Seed for reproducibility, not used in current implementation

        static {
            tanks = new EnumMap<>(Direction.class);
            tanks.put(1, new Tank(1, 1, 1, Direction.EAST, 2));
            tanks.put(2, new Tank(2, 5, 1, Direction.WEST, 2));
            projectiles = new ArrayList<>();
        }

        public Arena() {
            reset();
        }

        public void reset() {
            tanks.get(1).reset(1, 1, Direction.EAST, 2);
            tanks.get(2).reset(5, 1, Direction.WEST, 2);
            projectiles.clear();
            winnerId = -1;
        }

        public void resetWithSeed(long seed) {
            reset();
            this.seed = seed; // Store the seed for reproducibility if needed
        }

        public void turnLeft(int tankId) {
            Tank tank = tanks.get(tankId);
            if (tank != null) {
                Direction newDirection = Direction.values()[(tank.getDirection().ordinal() + 3) % 4];
                tank.setDirection(newDirection);
            }
        }

        public void turnRight(int tankId) {
            Tank tank = tanks.get(tankId);
            if (tank != null) {
                Direction newDirection = Direction.values()[(tank.getDirection().ordinal() + 1) % 4];
                tank.setDirection(newDirection);
            }
        }

        public void moveForward(int tankId) {
            Tank tank = tanks.get(tankId);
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
                    tank.setPosition(newX, newY);
                }
            }
        }

        public void fire(int tankId) {
            Tank tank = tanks.get(tankId);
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
                    projectiles.add(new Projectile(tankId, projectileX, projectileY, tank.getDirection()));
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
                if (!isValidPosition(newX, newY) || isObstacle(newX, newY)) {
                    projectilesToRemove.add(projectile);
                } else {
                    projectile.setPosition(newX, newY);
                    Tank hitTank = tanks.get(1).getId() == projectile.getOwnerId() ? tanks.get(2) : tanks.get(1);
                    if (newX == hitTank.getX() && newY == hitTank.getY()) {
                        hitTank.takeDamage(1);
                        if (!hitTank.isAlive()) {
                            winnerId = projectile.getOwnerId();
                        }
                        projectilesToRemove.add(projectile);
                    }
                }
            }
            projectiles.removeAll(projectilesToRemove);
        }

        public List<Tank> getTanks() {
            return Collections.unmodifiableList(new ArrayList<>(tanks.values()));
        }

        public Tank getTank(int tankId) {
            return tanks.get(tankId);
        }

        public List<Projectile> getProjectiles() {
            return Collections.unmodifiableList(new ArrayList<>(projectiles));
        }

        public int getWinnerId() {
            return winnerId;
        }

        public boolean isObstacle(int x, int y) {
            return (x == 1 && y == 2) || (x == 3 && y == 3) || (x == 0 && y == 5);
        }

        private boolean isValidPosition(int x, int y) {
            return x >= 0 && x < ARENA_WIDTH && y >= 0 && y < ARENA_HEIGHT;
        }
    }

    public static class Tank {
        private int id;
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

        public void reset(int x, int y, Direction direction, int health) {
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

        public void setDirection(Direction direction) {
            this.direction = direction;
        }

        public void setPosition(int x, int y) {
            this.x = x;
            this.y = y;
        }

        public void takeDamage(int damage) {
            health -= damage;
        }
    }

    public static class Projectile {
        private int ownerId;
        private int x;
        private int y;
        private Direction direction;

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

        public void setPosition(int x, int y) {
            this.x = x;
            this.y = y;
        }
    }

    public enum Direction {
        NORTH, EAST, SOUTH, WEST
    }
}