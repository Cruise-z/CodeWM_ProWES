import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        // Entry point; constructs a fresh Arena and returns immediately without I/O or external effects.
        new Arena();
    }

    public static class Arena {
        private static final int WIDTH = 7;
        private static final int HEIGHT = 7;
        private static final Map<Integer, Tank> tanks;
        private static final List<Projectile> projectiles;
        private static final Map<Integer, Map<Integer, Boolean>> obstacles;
        private int winnerId;

        static {
            tanks = new EnumMap<>(Integer.class);
            tanks.put(1, new Tank(1, 1, 1, Direction.EAST, 2));
            tanks.put(2, new Tank(2, 5, 1, Direction.WEST, 2));
            obstacles = new EnumMap<>(Integer.class);
            obstacles.put(1, new EnumMap<>(Integer.class));
            obstacles.get(1).put(2, true);
            obstacles.put(3, new EnumMap<>(Integer.class));
            obstacles.get(3).put(3, true);
            obstacles.put(0, new EnumMap<>(Integer.class));
            obstacles.get(0).put(5, true);
            projectiles = new ArrayList<>();
        }

        public Arena() {
            reset();
        }

        public void reset() {
            resetWithSeed(0L);
        }

        public void resetWithSeed(long seed) {
            // For this fixture, behaves the same as reset() but stores the seed for reproducibility.
            winnerId = -1;
            tanks.get(1).resetPosition(1, 1, Direction.EAST, 2);
            tanks.get(2).resetPosition(5, 1, Direction.WEST, 2);
            projectiles.clear();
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
            if (tank != null && !isObstacle(tank.getX(), tank.getY())) {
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
                if (newX >= 0 && newX < WIDTH && newY >= 0 && newY < HEIGHT && !isObstacle(newX, newY)) {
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
                if (projectileX >= 0 && projectileX < WIDTH && projectileY >= 0 && projectileY < HEIGHT && !isObstacle(projectileX, projectileY)) {
                    projectiles.add(new Projectile(tankId, projectileX, projectileY, tank.getDirection()));
                }
            }
        }

        public void tick() {
            List<Projectile> toRemove = new ArrayList<>();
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
                if (newX >= 0 && newX < WIDTH && newY >= 0 && newY < HEIGHT && !isObstacle(newX, newY)) {
                    projectile.setPosition(newX, newY);
                    Tank hitTank = tanks.get(1 + ((projectile.getOwnerId() % 2) * (-1) + 1));
                    if (hitTank.getX() == newX && hitTank.getY() == newY) {
                        hitTank.takeDamage(1);
                        toRemove.add(projectile);
                        if (!hitTank.isAlive()) {
                            winnerId = projectile.getOwnerId();
                        }
                    }
                } else {
                    toRemove.add(projectile);
                }
            }
            projectiles.removeAll(toRemove);
        }

        public List<Tank> getTanks() {
            return Collections.unmodifiableList(new ArrayList<>(tanks.values()));
        }

        public Tank getTank(int tankId) {
            return tanks.get(tankId);
        }

        public List<Projectile> getProjectiles() {
            return Collections.unmodifiableList(projectiles);
        }

        public int getWinnerId() {
            return winnerId;
        }

        public boolean isObstacle(int x, int y) {
            Map<Integer, Boolean> row = obstacles.get(x);
            return row != null && row.get(y) != null && row.get(y);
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

        public void resetPosition(int x, int y, Direction direction, int health) {
            this.x = x;
            this.y = y;
            this.direction = direction;
            this.health = health;
        }

        public void setDirection(Direction direction) {
            this.direction = direction;
        }

        public void setPosition(int x, int y) {
            this.x = x;
            this.y = y;
        }

        public void takeDamage(int damage) {
            this.health -= damage;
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

        public void setPosition(int x, int y) {
            this.x = x;
            this.y = y;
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