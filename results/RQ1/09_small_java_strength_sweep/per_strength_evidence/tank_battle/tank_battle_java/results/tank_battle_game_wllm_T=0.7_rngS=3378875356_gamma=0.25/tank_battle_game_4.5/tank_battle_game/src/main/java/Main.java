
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
            resetWithSeed(0);
        }

        public void resetWithSeed(long seed) {
            tanks = new ArrayList<>();
            tanks.add(new Tank(1, 1, 1, Direction.EAST, INITIAL_HEALTH));
            tanks.add(new Tank(2, 5, 1, Direction.WEST, INITIAL_HEALTH));
            projectiles = new ArrayList<>();
            winnerId = -1;
        }

        public void turnLeft(int tankId) {
            Tank tank = getTankInternal(tankId);
            switch (tank.direction) {
                case NORTH:
                    tank.setDirection(Direction.WEST);
                    break;
                case EAST:
                    tank.setDirection(Direction.NORTH);
                    break;
                case SOUTH:
                    tank.setDirection(Direction.EAST);
                    break;
                case WEST:
                    tank.setDirection(Direction.SOUTH);
                    break;
            }
        }

        public void turnRight(int tankId) {
            Tank tank = getTankInternal(tankId);
            switch (tank.direction) {
                case NORTH:
                    tank.setDirection(Direction.EAST);
                    break;
                case EAST:
                    tank.setDirection(Direction.SOUTH);
                    break;
                case SOUTH:
                    tank.setDirection(Direction.WEST);
                    break;
                case WEST:
                    tank.setDirection(Direction.NORTH);
                    break;
            }
        }

        public void moveForward(int tankId) {
            Tank tank = getTankInternal(tankId);
            switch (tank.direction) {
                case NORTH:
                    moveIfValid(tank, tank.x, tank.y - 1);
                    break;
                case EAST:
                    moveIfValid(tank, tank.x + 1, tank.y);
                    break;
                case SOUTH:
                    moveIfValid(tank, tank.x, tank.y + 1);
                    break;
                case WEST:
                    moveIfValid(tank, tank.x - 1, tank.y);
                    break;
            }
        }

        private void moveIfValid(Tank tank, int newX, int newY) {
            if (isInBounds(newX, newY) && !isObstacle(newX, newY)) {
                tank.setX(newX);
                tank.setY(newY);
            }
        }

        public void fire(int tankId) {
            Tank tank = getTankInternal(tankId);
            switch (tank.direction) {
                case NORTH:
                    addProjectileIfValid(tank, tank.x, tank.y - 1);
                    break;
                case EAST:
                    addProjectileIfValid(tank, tank.x + 1, tank.y);
                    break;
                case SOUTH:
                    addProjectileIfValid(tank, tank.x, tank.y + 1);
                    break;
                case WEST:
                    addProjectileIfValid(tank, tank.x - 1, tank.y);
                    break;
            }
        }

        private void addProjectileIfValid(Tank tank, int x, int y) {
            if (isInBounds(x, y) && !isObstacle(x, y)) {
                projectiles.add(new Projectile(tank.id, x, y, tank.direction));
            }
        }

        public void tick() {
            for (int i = 0; i < projectiles.size(); ) {
                Projectile projectile = projectiles.get(i);
                int newX = projectile.getX();
                int newY = projectile.getY();
                Direction dir = projectile.direction;
                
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

                if (!isInBounds(newX, newY) || isObstacle(newX, newY)) {
                    // Projectile removed due to boundary or obstacle
                    projectiles.remove(i);
                    continue;
                }

                // Check collision with tanks
                for (Tank tank : tanks) {
                    if (tank.getX() == newX && tank.getY() == newY && tank.isAlive()) {
                        tank.setHealth(tank.health - 1);
                        if (tank.health <= 0) {
                            winnerId = tank.opponentId();
                        }
                        // Projectile removed due to collision with tank
                        projectiles.remove(i);
                        return;
                    }
                }

                // No collision, projectile moved
                projectile.setX(newX);
                projectile.setY(newY);
                i++;
            }
        }

        public List<Tank> getTanks() {
            return Collections.unmodifiableList(tanks);
        }

        public Tank getTank(int tankId) {
            for (Tank tank : tanks) {
                if (tank.id == tankId) {
                    return tank;
                }
            }
            throw new IllegalArgumentException("Invalid tank Id");
        }

        public List<Projectile> getProjectiles() {
            return Collections.unmodifiableList(projectiles);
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
                if (tank.id == tankId) {
                    return tank;
                }
            }
            throw new IllegalArgumentException("Invalid tank Id");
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

        public int opponentId() {
            return this.id == 1 ? 2 : 1;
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

        public void setX(int x) {
            this.x = x;
        }

        public void setY(int y) {
            this.y = y;
        }
    }

    public static class Direction {
        public static final Direction NORTH = new Direction("NORTH");
        public static final Direction EAST = new Direction("EAST");
        public static final Direction SOUTH = new Direction("SOUTH");
        public static final Direction WEST = new Direction("WEST");

        private final String name;

        private Direction(String name) {
            this.name = name;
        }

        @Override
        public String toString() {
            return this.name;
        }
    }

    public static void main(String[] args) {
        // No IO or external effects, just constructs a fresh Arena and exits immediately
        Arena arena = new Arena();
    }
}