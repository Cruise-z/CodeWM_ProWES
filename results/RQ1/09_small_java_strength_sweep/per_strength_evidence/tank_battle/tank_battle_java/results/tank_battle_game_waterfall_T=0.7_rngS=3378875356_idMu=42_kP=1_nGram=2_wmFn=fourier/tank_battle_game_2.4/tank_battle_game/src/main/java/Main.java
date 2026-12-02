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

            tanks = new EnumMap<>(Integer.class);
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
            for (Tank tank : tanks.values()) {
                tank.reset();
            }
            projectiles.clear();
            winnerId = -1;
        }

        public void turnLeft(int tankId) {
            Tank tank = tanks.get(tankId);
            if (tank != null) {
                tank.turnLeft();
            }
        }

        public void turnRight(int tankId) {
            Tank tank = tanks.get(tankId);
            if (tank != null) {
                tank.turnRight();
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
            for (Projectile projectile : new ArrayList<>(projectiles)) {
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

                if (isValidPosition(newX, newY)) {
                    projectile.setPosition(newX, newY);

                    for (Tank tank : tanks.values()) {
                        if (tank.getId() != projectile.getOwnerId() && tank.getX() == newX && tank.getY() == newY) {
                            tank.takeDamage();
                            projectiles.remove(projectile);
                            if (!tank.isAlive()) {
                                winnerId = projectile.getOwnerId();
                            }
                            break;
                        }
                    }

                    if (isObstacle(newX, newY)) {
                        projectiles.remove(projectile);
                    }
                } else {
                    projectiles.remove(projectile);
                }
            }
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
    }

    public static class Tank {
        private final int id;
        private int x;
        private int y;
        private Direction direction;
        private int health;
        private boolean alive;

        public Tank(int id, int x, int y, Direction direction) {
            this.id = id;
            this.x = x;
            this.y = y;
            this.direction = direction;
            this.health = 2;
            this.alive = true;
        }

        public void reset() {
            switch (id) {
                case 1:
                    x = 1;
                    y = 1;
                    direction = Direction.EAST;
                    break;
                case 2:
                    x = 5;
                    y = 1;
                    direction = Direction.WEST;
                    break;
            }
            health = 2;
            alive = true;
        }

        public void turnLeft() {
            switch (direction) {
                case NORTH:
                    direction = Direction.WEST;
                    break;
                case EAST:
                    direction = Direction.NORTH;
                    break;
                case SOUTH:
                    direction = Direction.EAST;
                    break;
                case WEST:
                    direction = Direction.SOUTH;
                    break;
            }
        }

        public void turnRight() {
            switch (direction) {
                case NORTH:
                    direction = Direction.EAST;
                    break;
                case EAST:
                    direction = Direction.SOUTH;
                    break;
                case SOUTH:
                    direction = Direction.WEST;
                    break;
                case WEST:
                    direction = Direction.NORTH;
                    break;
            }
        }

        public void takeDamage() {
            health--;
            if (health <= 0) {
                alive = false;
            }
        }

        public void setPosition(int x, int y) {
            this.x = x;
            this.y = y;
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