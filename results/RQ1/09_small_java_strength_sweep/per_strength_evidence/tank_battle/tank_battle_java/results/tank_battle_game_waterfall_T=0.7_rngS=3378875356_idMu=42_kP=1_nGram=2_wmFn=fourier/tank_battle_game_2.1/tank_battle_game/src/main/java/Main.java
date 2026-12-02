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
        private static final List<int[]> obstacles;
        private int winnerId;

        static {
            obstacles = new ArrayList<>();
            obstacles.add(new int[]{1, 2});
            obstacles.add(new int[]{3, 3});
            obstacles.add(new int[]{0, 5});

            tanks = new EnumMap<>(Direction.class);
            tanks.put(1, new Tank(1, 1, 1, Direction.EAST));
            tanks.put(2, new Tank(2, 5, 1, Direction.WEST));

            projectiles = new ArrayList<>();
        }

        public Arena() {
            reset();
        }

        public void reset() {
            resetWithSeed(0L);
        }

        public void resetWithSeed(long seed) {
            winnerId = -1;
            tanks.get(1).setPosition(1, 1).setDirection(Direction.EAST).setHealth(2);
            tanks.get(2).setPosition(5, 1).setDirection(Direction.WEST).setHealth(2);
            projectiles.clear();
        }

        public void turnLeft(int tankId) {
            Tank tank = tanks.get(tankId);
            if (tank != null) {
                Direction newDirection = switch (tank.getDirection()) {
                    case NORTH -> Direction.WEST;
                    case EAST -> Direction.NORTH;
                    case SOUTH -> Direction.EAST;
                    case WEST -> Direction.SOUTH;
                };
                tank.setDirection(newDirection);
            }
        }

        public void turnRight(int tankId) {
            Tank tank = tanks.get(tankId);
            if (tank != null) {
                Direction newDirection = switch (tank.getDirection()) {
                    case NORTH -> Direction.EAST;
                    case EAST -> Direction.SOUTH;
                    case SOUTH -> Direction.WEST;
                    case WEST -> Direction.NORTH;
                };
                tank.setDirection(newDirection);
            }
        }

        public void moveForward(int tankId) {
            Tank tank = tanks.get(tankId);
            if (tank != null && canMove(tank.getX(), tank.getY(), tank.getDirection())) {
                int newX = tank.getX();
                int newY = tank.getY();
                switch (tank.getDirection()) {
                    case NORTH -> newY--;
                    case EAST -> newX++;
                    case SOUTH -> newY++;
                    case WEST -> newX--;
                }
                tank.setPosition(newX, newY);
            }
        }

        public void fire(int tankId) {
            Tank tank = tanks.get(tankId);
            if (tank != null) {
                int projectileX = tank.getX();
                int projectileY = tank.getY();
                switch (tank.getDirection()) {
                    case NORTH -> projectileY--;
                    case EAST -> projectileX++;
                    case SOUTH -> projectileY++;
                    case WEST -> projectileX--;
                }
                if (isValidPosition(projectileX, projectileY) && !isObstacle(projectileX, projectileY)) {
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
                    case NORTH -> newY--;
                    case EAST -> newX++;
                    case SOUTH -> newY++;
                    case WEST -> newX--;
                }
                if (isValidPosition(newX, newY) && !isObstacle(newX, newY)) {
                    projectile.setPosition(newX, newY);
                    for (Tank tank : tanks.values()) {
                        if (tank.getX() == newX && tank.getY() == newY && tank.isAlive()) {
                            tank.takeDamage();
                            toRemove.add(projectile);
                            if (!tank.isAlive()) {
                                winnerId = tank.getId() == 1 ? 2 : 1;
                            }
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
            for (int[] obstacle : obstacles) {
                if (obstacle[0] == x && obstacle[1] == y) {
                    return true;
                }
            }
            return false;
        }

        private boolean isValidPosition(int x, int y) {
            return x >= 0 && x < ARENA_WIDTH && y >= 0 && y < ARENA_HEIGHT;
        }

        private boolean canMove(int x, int y, Direction direction) {
            int newX = x;
            int newY = y;
            switch (direction) {
                case NORTH -> newY--;
                case EAST -> newX++;
                case SOUTH -> newY++;
                case WEST -> newX--;
            }
            return isValidPosition(newX, newY) && !isObstacle(newX, newY);
        }
    }

    public static class Tank {
        private final int id;
        private int x;
        private int y;
        private Direction direction;
        private int health;

        public Tank(int id, int x, int y, Direction direction) {
            this.id = id;
            this.x = x;
            this.y = y;
            this.direction = direction;
            this.health = 2;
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

        public Tank setPosition(int x, int y) {
            this.x = x;
            this.y = y;
            return this;
        }

        public Tank setDirection(Direction direction) {
            this.direction = direction;
            return this;
        }

        public Tank setHealth(int health) {
            this.health = health;
            return this;
        }

        public void takeDamage() {
            health = Math.max(0, health - 1);
        }
    }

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

        public Projectile setPosition(int x, int y) {
            this.x = x;
            this.y = y;
            return this;
        }
    }

    public enum Direction {
        NORTH, EAST, SOUTH, WEST
    }
}