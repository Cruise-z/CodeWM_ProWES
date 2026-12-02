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
                        tank.setY(tank.getY() - 1);
                        break;
                    case EAST:
                        tank.setX(tank.getX() + 1);
                        break;
                    case SOUTH:
                        tank.setY(tank.getY() + 1);
                        break;
                    case WEST:
                        tank.setX(tank.getX() - 1);
                        break;
                }
            }
        }

        public void fire(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank != null) {
                int x = tank.getX();
                int y = tank.getY();
                Direction direction = tank.getDirection();
                switch (direction) {
                    case NORTH:
                        if (canMoveTo(x, y - 1, direction)) {
                            projectiles.add(new Projectile(tankId, x, y - 1, direction));
                        }
                        break;
                    case EAST:
                        if (canMoveTo(x + 1, y, direction)) {
                            projectiles.add(new Projectile(tankId, x + 1, y, direction));
                        }
                        break;
                    case SOUTH:
                        if (canMoveTo(x, y + 1, direction)) {
                            projectiles.add(new Projectile(tankId, x, y + 1, direction));
                        }
                        break;
                    case WEST:
                        if (canMoveTo(x - 1, y, direction)) {
                            projectiles.add(new Projectile(tankId, x - 1, y, direction));
                        }
                        break;
                }
            }
        }

        public void tick() {
            for (Projectile projectile : new ArrayList<>(projectiles)) {
                int x = projectile.getX();
                int y = projectile.getY();
                Direction direction = projectile.getDirection();
                switch (direction) {
                    case NORTH:
                        if (canMoveTo(x, y - 1, direction)) {
                            projectile.setY(y - 1);
                        } else {
                            projectiles.remove(projectile);
                            handleCollision(projectile, x, y - 1);
                        }
                        break;
                    case EAST:
                        if (canMoveTo(x + 1, y, direction)) {
                            projectile.setX(x + 1);
                        } else {
                            projectiles.remove(projectile);
                            handleCollision(projectile, x + 1, y);
                        }
                        break;
                    case SOUTH:
                        if (canMoveTo(x, y + 1, direction)) {
                            projectile.setY(y + 1);
                        } else {
                            projectiles.remove(projectile);
                            handleCollision(projectile, x, y + 1);
                        }
                        break;
                    case WEST:
                        if (canMoveTo(x - 1, y, direction)) {
                            projectile.setX(x - 1);
                        } else {
                            projectiles.remove(projectile);
                            handleCollision(projectile, x - 1, y);
                        }
                        break;
                }
            }
            if (tanks.size() == 1) {
                winnerId = tanks.get(0).getId();
            }
        }

        private void handleCollision(Projectile projectile, int x, int y) {
            for (Tank tank : tanks) {
                if (tank.getX() == x && tank.getY() == y) {
                    tank.takeDamage(1);
                    if (!tank.isAlive()) {
                        tanks.remove(tank);
                    }
                    break;
                }
            }
        }

        private boolean canMoveTo(int x, int y, Direction direction) {
            return x >= 0 && x < ARENA_WIDTH && y >= 0 && y < ARENA_HEIGHT && !isObstacle(x, y);
        }

        public List<Tank> getTanks() {
            return Collections.unmodifiableList(tanks);
        }

        public Tank getTank(int tankId) {
            return getTankById(tankId);
        }

        private Tank getTankById(int tankId) {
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
            return OBSTACLES.contains(Map.entry(x, y));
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

        public void setX(int x) {
            this.x = x;
        }

        public int getY() {
            return y;
        }

        public void setY(int y) {
            this.y = y;
        }

        public Direction getDirection() {
            return direction;
        }

        public void setDirection(Direction direction) {
            this.direction = direction;
        }

        public int getHealth() {
            return health;
        }

        public void takeDamage(int damage) {
            this.health -= damage;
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

        public void setX(int x) {
            this.x = x;
        }

        public int getY() {
            return y;
        }

        public void setY(int y) {
            this.y = y;
        }

        public Direction getDirection() {
            return direction;
        }
    }

    public enum Direction {
        NORTH,
        EAST,
        SOUTH,
        WEST
    }
}