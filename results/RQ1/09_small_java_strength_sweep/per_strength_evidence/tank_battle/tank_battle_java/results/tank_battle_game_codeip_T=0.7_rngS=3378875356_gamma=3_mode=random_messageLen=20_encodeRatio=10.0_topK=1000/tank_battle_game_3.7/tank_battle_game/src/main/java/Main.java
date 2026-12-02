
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
            Collections.sort(tanks);
            projectiles = new ArrayList<>();
            winnerId = null;
        }

        public void resetWithSeed(long seed) {
            // Since the fixture is deterministic and no randomness is involved in the initial setup,
            // we do not use the seed directly. This is a placeholder method for future extensions.
            reset();
        }

        public void turnLeft(int tankId) {
            Tank tank = getTank(tankId);
            if (tank != null) {
                Direction currentDir = tank.getDirection();
                Direction newDir = Direction.values()[(currentDir.ordinal() + 3) % Direction.values().length];
                tank.setDirection(newDir);
            }
        }

        public void turnRight(int tankId) {
            Tank tank = getTank(tankId);
            if (tank != null) {
                Direction currentDir = tank.getDirection();
                Direction newDir = Direction.values()[(currentDir.ordinal() + 1) % Direction.values().length];
                tank.setDirection(newDir);
            }
        }

        public void moveForward(int tankId) {
            Tank tank = getTank(tankId);
            if (tank != null && canMove(tank)) {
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
                tank.setX(newX);
                tank.setY(newY);
            }
        }

        public void fire(int tankId) {
            Tank tank = getTank(tankId);
            if (tank != null) {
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
                if (isValidCell(startX, startY) && !isObstacle(startX, startY)) {
                    projectiles.add(new Projectile(tankId, startX, startY, dir));
                }
            }
        }

        public void tick() {
            for (Projectile projectile : new ArrayList<>(projectiles)) {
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

                if (!isValidCell(newX, newY) || isObstacle(newX, newY)) {
                    projectiles.remove(projectile);
                    continue;
                }

                for (Tank tank : tanks) {
                    if (tank.getId() != projectile.getOwnerId() && tank.getX() == newX && tank.getY() == newY) {
                        projectiles.remove(projectile);
                        tank.setHealth(tank.getHealth() - 1);
                        if (!tank.isAlive()) {
                            if (tanks.size() > 1) {
                                tanks.remove(tank);
                                if (tanks.size() == 1) {
                                    winnerId = tanks.get(0).getId();
                                }
                            }
                        }
                        break;
                    }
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
            return null; // This should not happen in the default fixture
        }

        public List<Projectile> getProjectiles() {
            return Collections.unmodifiableList(projectiles);
        }

        public int getWinnerId() {
            if (winnerId == null) {
                return -1;
            }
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

        private boolean isValidCell(int x, int y) {
            return x >= 0 && x < ARENA_WIDTH && y >= 0 && y < ARENA_HEIGHT;
        }

        private boolean canMove(Tank tank) {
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
            return isValidCell(newX, newY) && !isObstacle(newX, newY);
        }
    }

    public static class Tank implements Comparable<Tank> {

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
        }

        @Override
        public int compareTo(Tank other) {
            return Integer.compare(this.id, other.id);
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

        public void setX(int x) {
            this.x = x;
        }

        public void setY(int y) {
            this.y = y;
        }
    }

    public static enum Direction {
        NORTH, EAST, SOUTH, WEST
    }
}