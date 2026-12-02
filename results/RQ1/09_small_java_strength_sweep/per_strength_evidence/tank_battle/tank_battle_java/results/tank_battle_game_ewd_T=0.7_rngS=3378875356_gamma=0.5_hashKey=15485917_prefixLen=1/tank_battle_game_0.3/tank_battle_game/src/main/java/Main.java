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
            obstacles.put(1, Map.of(2, true));
            obstacles.put(3, Map.of(3, true));
            obstacles.put(0, Map.of(5, true));
            projectiles = new ArrayList<>();
        }

        public Arena() {
            reset();
        }

        public void reset() {
            resetWithSeed(0L);
        }

        public void resetWithSeed(long seed) {
            // Reset to initial state with seed for reproducibility
            tanks.get(1).reset(1, 1, Direction.EAST, 2);
            tanks.get(2).reset(5, 1, Direction.WEST, 2);
            projectiles.clear();
            winnerId = -1;
        }

        public void turnLeft(int tankId) {
            Tank tank = tanks.get(tankId);
            if (tank != null) {
                tank.setDirection(tank.getDirection().turnLeft());
            }
        }

        public void turnRight(int tankId) {
            Tank tank = tanks.get(tankId);
            if (tank != null) {
                tank.setDirection(tank.getDirection().turnRight());
            }
        }

        public void moveForward(int tankId) {
            Tank tank = tanks.get(tankId);
            if (tank != null && !isObstacle(tank.getX() + tank.getDirection().dx(), tank.getY() + tank.getDirection().dy())) {
                int newX = tank.getX() + tank.getDirection().dx();
                int newY = tank.getY() + tank.getDirection().dy();
                if (newX >= 0 && newX < WIDTH && newY >= 0 && newY < HEIGHT) {
                    tank.setPosition(newX, newY);
                }
            }
        }

        public void fire(int tankId) {
            Tank tank = tanks.get(tankId);
            if (tank != null) {
                int x = tank.getX() + tank.getDirection().dx();
                int y = tank.getY() + tank.getDirection().dy();
                if (!isObstacle(x, y) && x >= 0 && x < WIDTH && y >= 0 && y < HEIGHT) {
                    projectiles.add(new Projectile(tank.getId(), x, y, tank.getDirection()));
                }
            }
        }

        public void tick() {
            List<Projectile> toRemove = new ArrayList<>();
            for (Projectile projectile : projectiles) {
                int newX = projectile.getX() + projectile.getDirection().dx();
                int newY = projectile.getY() + projectile.getDirection().dy();
                if (newX >= 0 && newX < WIDTH && newY >= 0 && newY < HEIGHT && !isObstacle(newX, newY)) {
                    projectile.setPosition(newX, newY);
                    for (Tank tank : tanks.values()) {
                        if (tank.getX() == newX && tank.getY() == newY && tank.isAlive()) {
                            tank.takeDamage(1);
                            toRemove.add(projectile);
                            if (!tank.isAlive()) {
                                winnerId = tank.getId() == 1 ? 2 : 1;
                            }
                            break;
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
            return Collections.unmodifiableList(new ArrayList<>(projectiles));
        }

        public int getWinnerId() {
            return winnerId;
        }

        public boolean isObstacle(int x, int y) {
            Map<Integer, Boolean> row = obstacles.get(x);
            return row != null && row.get(y) != null;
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
            this.health -= damage;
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

    public static enum Direction {
        NORTH(0, -1),
        EAST(1, 0),
        SOUTH(0, 1),
        WEST(-1, 0);

        private final int dx;
        private final int dy;

        Direction(int dx, int dy) {
            this.dx = dx;
            this.dy = dy;
        }

        public int dx() {
            return dx;
        }

        public int dy() {
            return dy;
        }

        public Direction turnLeft() {
            switch (this) {
                case NORTH:
                    return WEST;
                case EAST:
                    return NORTH;
                case SOUTH:
                    return EAST;
                case WEST:
                    return SOUTH;
                default:
                    throw new IllegalStateException("Unknown direction");
            }
        }

        public Direction turnRight() {
            switch (this) {
                case NORTH:
                    return EAST;
                case EAST:
                    return SOUTH;
                case SOUTH:
                    return WEST;
                case WEST:
                    return NORTH;
                default:
                    throw new IllegalStateException("Unknown direction");
            }
        }
    }
}