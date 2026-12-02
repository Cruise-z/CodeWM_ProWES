
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class Main {

    public static void main(String[] args) {}

    public static class Arena {

        public static final int ARENA_WIDTH = 7;
        public static final int ARENA_HEIGHT = 7;
        public static final int INITIAL_HEALTH = 2;
        public static final Map<Integer, Tank> INITIAL_TANKS;
        public static final Set<int[]> OBSTACLES;

        static {
            INITIAL_TANKS = new EnumMap<>(Direction.class);
            INITIAL_TANKS.put(1, new Tank(1, 1, 1, Direction.EAST, INITIAL_HEALTH));
            INITIAL_TANKS.put(2, new Tank(2, 5, 1, Direction.WEST, INITIAL_HEALTH));

            OBSTACLES = new HashSet<>();
            OBSTACLES.add(new int[]{1, 2});
            OBSTACLES.add(new int[]{3, 3});
            OBSTACLES.add(new int[]{0, 5});
        }

        private List<Tank> tanks;
        private List<Projectile> projectiles;
        private Integer winnerId;

        public Arena() {
            reset();
        }

        public void reset() {
            tanks = new ArrayList<>(INITIAL_TANKS.values());
            projectiles = new ArrayList<>();
            winnerId = -1;
        }

        public void resetWithSeed(long seed) {
            // This is a placeholder as the fixture is deterministic and does not use a seed
            reset();
        }

        public void turnLeft(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank != null) {
                tank.setDirection(turnLeft(tank.getDirection()));
            }
        }

        public void turnRight(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank != null) {
                tank.setDirection(turnRight(tank.getDirection()));
            }
        }

        public void moveForward(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank == null) {
                return;
            }

            Direction dir = tank.getDirection();
            int newX = tank.getX();
            int newY = tank.getY();

            switch (dir) {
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

            if (isValidPosition(newX, newY)) {
                tank.setX(newX);
                tank.setY(newY);
            }
        }

        public void fire(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank == null) {
                return;
            }

            Direction dir = tank.getDirection();
            int startX = tank.getX();
            int startY = tank.getY();

            switch (dir) {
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

            if (isValidPosition(startX, startY) && !isObstacle(startX, startY)) {
                projectiles.add(new Projectile(tankId, startX, startY, tank.getDirection()));
            }
        }

        public void tick() {
            for (Projectile projectile : new ArrayList<>(projectiles)) {
                moveProjectile(projectile);

                for (Tank tank : tanks) {
                    if (projectile.collidesWith(tank)) {
                        projectiles.remove(projectile);
                        tank.setHealth(tank.getHealth() - 1);
                        if (tank.getHealth() <= 0) {
                            tank.setAlive(false);
                            updateWinnerId();
                        }
                        break;
                    }
                }

                if (!projectiles.contains(projectile) || !isValidPosition(projectile.getX(), projectile.getY()) || isObstacle(projectile.getX(), projectile.getY())) {
                    projectiles.remove(projectile);
                }
            }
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
            return null; // Should never happen with initial fixture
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

        private void moveProjectile(Projectile projectile) {
            Direction dir = projectile.getDirection();
            int newX = projectile.getX();
            int newY = projectile.getY();

            switch (dir) {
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

            projectile.setX(newX);
            projectile.setY(newY);
        }

        private void updateWinnerId() {
            if (tanks.size() == 1) {
                winnerId = tanks.get(0).getId();
            }
        }

        private Tank getTankById(int tankId) {
            for (Tank tank : tanks) {
                if (tank.getId() == tankId) {
                    return tank;
                }
            }
            return null; // Should never happen with initial fixture
        }

        private Direction turnLeft(Direction dir) {
            switch (dir) {
                case NORTH:
                    return Direction.WEST;
                case EAST:
                    return Direction.NORTH;
                case SOUTH:
                    return Direction.EAST;
                case WEST:
                    return Direction.SOUTH;
            }
            return dir;
        }

        private Direction turnRight(Direction dir) {
            switch (dir) {
                case NORTH:
                    return Direction.EAST;
                case EAST:
                    return Direction.SOUTH;
                case SOUTH:
                    return Direction.WEST;
                case WEST:
                    return Direction.NORTH;
            }
            return dir;
        }

        private boolean isValidPosition(int x, int y) {
            return x >= 0 && x < ARENA_WIDTH && y >= 0 && y < ARENA_HEIGHT && !isObstacle(x, y);
        }
    }

    public static class Tank {
        private final int id;
        private int x;
        private int y;
        private Direction direction;
        private int health;
        private boolean alive;

        public Tank(int id, int x, int y, Direction direction, int health) {
            this.id = id;
            this.x = x;
            this.y = y;
            this.direction = direction;
            this.health = health;
            this.alive = true;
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
            return alive;
        }

        public void setX(int x) {
            this.x = x;
        }

        public void setY(int y) {
            this.y = y;
        }

        public void setDirection(Direction direction) {
            this.direction = direction;
        }

        public void setHealth(int health) {
            this.health = health;
            if (this.health <= 0) {
                this.alive = false;
            }
        }

        public void setAlive(boolean alive) {
            this.alive = alive;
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

        public boolean collidesWith(Tank tank) {
            return x == tank.getX() && y == tank.getY();
        }

        public void setX(int x) {
            this.x = x;
        }

        public void setY(int y) {
            this.y = y;
        }
    }

    public static enum Direction {
        NORTH,
        EAST,
        SOUTH,
        WEST
    }
}