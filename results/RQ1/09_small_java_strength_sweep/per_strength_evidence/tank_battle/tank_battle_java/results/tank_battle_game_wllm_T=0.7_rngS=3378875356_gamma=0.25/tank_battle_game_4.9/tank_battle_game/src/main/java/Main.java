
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
            // It behaves as a reset() call in this scenario.
        }

        public void turnLeft(int tankId) {
            Tank tank = getTankInternal(tankId);
            switch (tank.getDirection()) {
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
            switch (tank.getDirection()) {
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

            if (isInBounds(newX, newY) && !isObstacle(newX, newY)) {
                tank.setX(newX);
                tank.setY(newY);
            }
        }

        public void fire(int tankId) {
            Tank tank = getTankInternal(tankId);
            int x = tank.getX();
            int y = tank.getY();
            Direction dir = tank.getDirection();

            switch (dir) {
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

            if (isInBounds(x, y) && !isObstacle(x, y)) {
                projectiles.add(new Projectile(tankId, x, y, dir));
            }
        }

        public void tick() {
            for (int i = 0; i < projectiles.size(); ) {
                Projectile projectile = projectiles.get(i);
                int x = projectile.getX() + projectile.getDirection().getVector()[0];
                int y = projectile.getY() + projectile.getDirection().getVector()[1];

                if (!isInBounds(x, y) || isObstacle(x, y)) {
                    projectiles.remove(i);
                    continue;
                }

                projectile.setX(x);
                projectile.setY(y);

                // Check collision with tanks
                for (Tank tank : tanks) {
                    if (tank.getX() == x && tank.getY() == y && tank.isAlive()) {
                        tank.setHealth(tank.getHealth() - 1);
                        if (tank.getHealth() <= 0) {
                            winnerId = (tankId == tank.getId()) ? (tankId % 2 == 0 ? tankId - 1 : tankId + 1) : tankId;
                            winnerId = Math.max(1, Math.min(2, winnerId)); // Ensures the winnerId is either 1 or 2
                            tanks.remove(tank); // Remove the destroyed tank from the list
                        }
                        projectiles.remove(i);
                        continue;
                    }
                }

                i++;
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
            throw new IllegalArgumentException("Invalid tank Id");
        }

        public List<Projectile> getProjectiles() {
            return Collections.unmodifiableList(new ArrayList<>(projectiles));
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

        private boolean isInBounds(int x, int y) {
            return x >= 0 && x < WIDTH && y >= 0 && y < HEIGHT;
        }

        private Tank getTankInternal(int tankId) {
            for (Tank tank : tanks) {
                if (tank.getId() == tankId) {
                    return tank;
                }
            }
            throw new IllegalArgumentException("Invalid tank Id");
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
            this.health = Arena.INITIAL_HEALTH;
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

        public void setX(int x) {
            this.x = x;
        }

        public void setY(int y) {
            this.y = y;
        }
    }

    public static class Direction {
        public static final Direction NORTH = new Direction(-1, 0);
        public static final Direction EAST = new Direction(0, 1);
        public static final Direction SOUTH = new Direction(1, 0);
        public static final Direction WEST = new Direction(0, -1);

        private final int x;
        private final int y;

        private Direction(int x, int y) {
            this.x = x;
            this.y = y;
        }

        public int[] getVector() {
            return new int[]{x, y};
        }
    }

    public static void main(String[] args) {
        // Construct a fresh Arena and immediately exits the main method.
        // No IO or external effects.
        Arena arena = new Arena();
    }
}