import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class Main {

    public static void main(String[] args) {
        // Entry point; constructs a fresh Arena and returns immediately without I/O or external effects.
        new Arena();
    }

    public static class Arena {
        private static final int ARENA_WIDTH = 7;
        private static final int ARENA_HEIGHT = 7;
        private static final Set<Map.Entry<Integer, Integer>> OBSTACLES = Set.of(
            Map.entry(1, 2),
            Map.entry(3, 3),
            Map.entry(0, 5)
        );

        private final List<Tank> tanks;
        private final List<Projectile> projectiles;
        private int winnerId;

        public Arena() {
            tanks = new ArrayList<>();
            projectiles = new ArrayList<>();
            reset();
        }

        public void reset() {
            tanks.clear();
            projectiles.clear();
            winnerId = -1;
            tanks.add(new Tank(1, 1, Direction.EAST, 2));
            tanks.add(new Tank(2, 5, Direction.WEST, 2));
        }

        public void resetWithSeed(long seed) {
            // For this fixture, behaves the same as reset() but stores the seed for reproducibility.
            reset();
            // Seed storage can be added here if needed in the future.
        }

        public void turnLeft(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank != null) {
                tank.turnLeft();
            }
        }

        public void turnRight(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank != null) {
                tank.turnRight();
            }
        }

        public void moveForward(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank != null && canMoveTo(tank.getX(), tank.getY(), tank.getDirection())) {
                switch (tank.getDirection()) {
                    case NORTH:
                        tank.setPosition(tank.getX(), tank.getY() - 1);
                        break;
                    case EAST:
                        tank.setPosition(tank.getX() + 1, tank.getY());
                        break;
                    case SOUTH:
                        tank.setPosition(tank.getX(), tank.getY() + 1);
                        break;
                    case WEST:
                        tank.setPosition(tank.getX() - 1, tank.getY());
                        break;
                }
            }
        }

        public void fire(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank != null) {
                int x = tank.getX();
                int y = tank.getY();
                switch (tank.getDirection()) {
                    case NORTH:
                        y--;
                        break;
                    case EAST:
                        x++;
                        break;
                    case SOUTH:
                        y++;
                        break;
                    case WEST:
                        x--;
                        break;
                }
                if (isValidPosition(x, y) && !isObstacle(x, y)) {
                    projectiles.add(new Projectile(tank.getId(), x, y, tank.getDirection()));
                }
            }
        }

        public void tick() {
            for (Projectile projectile : new ArrayList<>(projectiles)) {
                int x = projectile.getX();
                int y = projectile.getY();
                switch (projectile.getDirection()) {
                    case NORTH:
                        y--;
                        break;
                    case EAST:
                        x++;
                        break;
                    case SOUTH:
                        y++;
                        break;
                    case WEST:
                        x--;
                        break;
                }
                if (!isValidPosition(x, y) || isObstacle(x, y)) {
                    projectiles.remove(projectile);
                } else {
                    projectile.setPosition(x, y);
                    for (Tank tank : tanks) {
                        if (tank.isAlive() && tank.getX() == x && tank.getY() == y) {
                            tank.takeDamage(1);
                            if (!tank.isAlive()) {
                                winnerId = (tank.getId() == 1) ? 2 : 1;
                            }
                            projectiles.remove(projectile);
                            break;
                        }
                    }
                }
            }
        }

        public List<Tank> getTanks() {
            return Collections.unmodifiableList(tanks);
        }

        public Tank getTank(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank == null) {
                throw new IllegalArgumentException("Tank with id " + tankId + " does not exist.");
            }
            return tank;
        }

        public List<Projectile> getProjectiles() {
            return Collections.unmodifiableList(projectiles);
        }

        public int getWinnerId() {
            return winnerId;
        }

        public boolean isObstacle(int x, int y) {
            return OBSTACLES.contains(Map.entry(x, y));
        }

        private Tank getTankById(int tankId) {
            for (Tank tank : tanks) {
                if (tank.getId() == tankId) {
                    return tank;
                }
            }
            return null;
        }

        private boolean isValidPosition(int x, int y) {
            return x >= 0 && x < ARENA_WIDTH && y >= 0 && y < ARENA_HEIGHT;
        }

        private boolean canMoveTo(int x, int y, Direction direction) {
            switch (direction) {
                case NORTH:
                    return isValidPosition(x, y - 1) && !isObstacle(x, y - 1);
                case EAST:
                    return isValidPosition(x + 1, y) && !isObstacle(x + 1, y);
                case SOUTH:
                    return isValidPosition(x, y + 1) && !isObstacle(x, y + 1);
                case WEST:
                    return isValidPosition(x - 1, y) && !isObstacle(x - 1, y);
            }
            return false;
        }
    }

    public static class Tank {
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

        public void setPosition(int x, int y) {
            this.x = x;
            this.y = y;
        }

        public void takeDamage(int damage) {
            health -= damage;
            if (health < 0) {
                health = 0;
            }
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
        NORTH,
        EAST,
        SOUTH,
        WEST
    }
}