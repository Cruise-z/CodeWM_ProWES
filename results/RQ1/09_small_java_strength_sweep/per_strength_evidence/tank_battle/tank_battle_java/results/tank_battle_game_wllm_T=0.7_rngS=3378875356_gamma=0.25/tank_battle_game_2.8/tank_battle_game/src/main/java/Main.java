
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        // Construct a fresh Arena and immediately exit main
        new Arena();
    }

    public static class Arena {
        private static final int WIDTH = 7;
        private static final int HEIGHT = 7;
        private static final int[][] OBSTACLES = {{1, 2}, {3, 3}, {0, 5}};
        private static final int INITIAL_HEALTH = 2;

        private final List<Tank> tanks;
        private final List<Projectile> projectiles;
        private int winnerId;

        public Arena() {
            this.tanks = new ArrayList<>(2);
            this.projectiles = new ArrayList<>();
            reset();
        }

        public void reset() {
            resetWithSeed(0L);
        }

        public void resetWithSeed(long seed) {
            tanks.clear();
            projectiles.clear();
            winnerId = -1;

            tanks.add(new Tank(1, 1, 1, Direction.EAST, INITIAL_HEALTH));
            tanks.add(new Tank(2, 5, 1, Direction.WEST, INITIAL_HEALTH));
        }

        public void turnLeft(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank != null) {
                Direction currentDirection = tank.getDirection();
                switch (currentDirection) {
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
        }

        public void turnRight(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank != null) {
                Direction currentDirection = tank.getDirection();
                switch (currentDirection) {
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
        }

        public void moveForward(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank == null || !tank.isAlive()) {
                return;
            }

            int newX = tank.getX();
            int newY = tank.getY();
            Direction direction = tank.getDirection();

            switch (direction) {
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
            Tank tank = getTankById(tankId);
            if (tank == null || !tank.isAlive()) {
                return;
            }

            int x = tank.getX();
            int y = tank.getY();
            Direction direction = tank.getDirection();

            switch (direction) {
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
                projectiles.add(new Projectile(tankId, x, y, direction));
            }
        }

        public void tick() {
            for (Projectile projectile : new ArrayList<>(projectiles)) {
                int x = projectile.getX();
                int y = projectile.getY();
                Direction direction = projectile.getDirection();

                switch (direction) {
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

                if (!isInBounds(x, y) || isObstacle(x, y)) {
                    projectiles.remove(projectile);
                } else {
                    projectile.setX(x);
                    projectile.setY(y);

                    for (Tank tank : tanks) {
                        if (tank.getX() == x && tank.getY() == y && tank.isAlive()) {
                            tank.setHealth(tank.getHealth() - 1);
                            if (!tank.isAlive()) {
                                determineWinner();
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

        private Tank getTankById(int tankId) {
            for (Tank tank : tanks) {
                if (tank.getId() == tankId) {
                    return tank;
                }
            }
            return null;
        }

        private void determineWinner() {
            if (tanks.stream().filter(Tank::isAlive).count() == 1) {
                winnerId = tanks.stream().filter(Tank::isAlive).findFirst().get().getId();
            }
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
        NORTH,
        EAST,
        SOUTH,
        WEST
    }
}