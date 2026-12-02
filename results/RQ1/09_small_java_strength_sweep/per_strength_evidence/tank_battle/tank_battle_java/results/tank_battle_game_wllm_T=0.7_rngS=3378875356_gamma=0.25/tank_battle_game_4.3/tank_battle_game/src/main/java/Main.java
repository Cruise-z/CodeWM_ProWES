
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Main {

    public static class Arena {
        private static final int WIDTH = 7;
        private static final int HEIGHT = 7;
        private static final int[][] OBSTACLES = {{1, 2}, {3, 3}, {0, 5}};
        private static final int INITIAL_HEALTH = 2;

        private List<Tank> tanks;
        private List<Projectile> projectiles;
        private int winnerId;

        public Arena() {
            reset();
        }

        public void reset() {
            tanks = new ArrayList<>();
            tanks.add(new Tank(1, 1, 1, Direction.EAST));
            tanks.add(new Tank(2, 5, 1, Direction.WEST));
            projectiles = new ArrayList<>();
            winnerId = -1;
        }

        public void resetWithSeed(long seed) {
            reset();
            // This specific game implementation doesn't utilize seed.
            // It can be extended in a future version for randomization.
        }

        public void turnLeft(int tankId) {
            Tank tank = getTankInternal(tankId);
            Direction nextDir = switch (tank.getDirection()) {
                case NORTH -> Direction.WEST;
                case EAST -> Direction.NORTH;
                case SOUTH -> Direction.EAST;
                case WEST -> Direction.SOUTH;
            };
            tank.setDirection(nextDir);
        }

        public void turnRight(int tankId) {
            Tank tank = getTankInternal(tankId);
            Direction nextDir = switch (tank.getDirection()) {
                case NORTH -> Direction.EAST;
                case EAST -> Direction.SOUTH;
                case SOUTH -> Direction.WEST;
                case WEST -> Direction.NORTH;
            };
            tank.setDirection(nextDir);
        }

        public void moveForward(int tankId) {
            Tank tank = getTankInternal(tankId);
            int newX = tank.getX();
            int newY = tank.getY();
            switch (tank.getDirection()) {
                case NORTH -> newY--;
                case EAST -> newX++;
                case SOUTH -> newY++;
                case WEST -> newX--;
            }
            if (isInBounds(newX, newY) && !isObstacle(newX, newY)) {
                tank.setX(newX);
                tank.setY(newY);
            }
        }

        public void fire(int tankId) {
            Tank tank = getTankInternal(tankId);
            Direction dir = tank.getDirection();
            int x = tank.getX();
            int y = tank.getY();
            switch (dir) {
                case NORTH -> y--;
                case EAST -> x++;
                case SOUTH -> y++;
                case WEST -> x--;
            }
            if (isInBounds(x, y) && !isObstacle(x, y)) {
                projectiles.add(new Projectile(tankId, x, y, dir));
            }
        }

        public void tick() {
            for (Projectile projectile : new ArrayList<>(projectiles)) {
                Direction dir = projectile.getDirection();
                int x = projectile.getX();
                int y = projectile.getY();
                switch (dir) {
                    case NORTH -> y--;
                    case EAST -> x++;
                    case SOUTH -> y++;
                    case WEST -> x--;
                }

                if (!isInBounds(x, y) || isObstacle(x, y)) {
                    projectiles.remove(projectile);
                    continue;
                }

                boolean collision = false;
                for (Tank tank : tanks) {
                    if (tank.getX() == x && tank.getY() == y && tank.isAlive()) {
                        tank.setHealth(tank.getHealth() - 1);
                        if (tank.getHealth() <= 0) {
                            winnerId = tank.getId() == 1 ? 2 : 1;
                            winnerId = tank.isAlive() ? -1 : winnerId;
                        }
                        collision = true;
                    }
                }

                if (collision) {
                    projectiles.remove(projectile);
                } else {
                    projectile.setX(x);
                    projectile.setY(y);
                }
            }
        }

        public List<Tank> getTanks() {
            return Collections.unmodifiableList(new ArrayList<>(tanks));
        }

        public Tank getTank(int tankId) {
            for (Tank tank : tanks) {
                if (tank.getId() == tankId) {
                    return tank;
                }
            }
            throw new IllegalArgumentException("Invalid tank id");
        }

        public List<Projectile> getProjectiles() {
            return Collections.unmodifiableList(new ArrayList<>(projectiles));
        }

        public int getWinnerId() {
            return winnerId;
        }

        public boolean isObstacle(int x, int y) {
            for (int[] obstacle : OBSTACLES) {
                if (x == obstacle[0] && y == obstacle[1]) {
                    return true;
                }
            }
            return false;
        }

        private boolean isInBounds(int x, int y) {
            return x >= 0 && x < WIDTH && y >= 0 && y < HEIGHT;
        }

        private Tank getTankInternal(int tankId) {
            for (Tank tank : tanks) {
                if (tank.getId() == tankId) {
                    return tank;
                }
            }
            throw new IllegalArgumentException("Invalid tank id");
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
            this.health = INITIAL_HEALTH;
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

        // Package-private setters, to be used only within the Arena class
        void setX(int x) {
            this.x = x;
        }

        void setY(int y) {
            this.y = y;
        }

        void setDirection(Direction direction) {
            this.direction = direction;
        }

        void setHealth(int health) {
            this.health = Math.max(0, health);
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

        // Package-private setters, to be used only within the Arena class
        void setX(int x) {
            this.x = x;
        }

        void setY(int y) {
            this.y = y;
        }
    }

    public static enum Direction {
        NORTH,
        EAST,
        SOUTH,
        WEST;
    }

    public static void main(String[] args) {
        // Construct a fresh Arena and immediately exit main.
        // No IO or external effects.
        Arena arena = new Arena();
    }
}