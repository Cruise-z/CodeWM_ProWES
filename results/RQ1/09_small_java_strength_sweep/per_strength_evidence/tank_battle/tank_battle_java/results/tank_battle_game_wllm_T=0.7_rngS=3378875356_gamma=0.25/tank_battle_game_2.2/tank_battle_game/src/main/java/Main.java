
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        // Entry point; constructs a fresh Arena and returns immediately without I/O or external effects.
        new Arena();
    }

    public static class Arena {
        private static final int ARENA_WIDTH = 7;
        private static final int ARENA_HEIGHT = 7;
        private static final int[][] OBSTACLES = {{1, 2}, {3, 3}, {0, 5}};
        private static final int INITIAL_TANK_HEALTH = 2;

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
            // Currently seed is unused, but kept for future extension
            tanks = new ArrayList<>();
            projectiles = new ArrayList<>();
            winnerId = -1;

            tanks.add(new Tank(1, 1, Direction.EAST, INITIAL_TANK_HEALTH));
            tanks.add(new Tank(2, 5, Direction.WEST, INITIAL_TANK_HEALTH));
        }

        public void turnLeft(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank != null) {
                Direction currentDirection = tank.getDirection();
                Direction newDirection = Direction.NORTH;
                switch (currentDirection) {
                    case NORTH:
                        newDirection = Direction.WEST;
                        break;
                    case EAST:
                        newDirection = Direction.NORTH;
                        break;
                    case SOUTH:
                        newDirection = Direction.EAST;
                        break;
                    case WEST:
                        newDirection = Direction.SOUTH;
                        break;
                }
                tank.setDirection(newDirection);
            }
        }

        public void turnRight(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank != null) {
                Direction currentDirection = tank.getDirection();
                Direction newDirection = Direction.NORTH;
                switch (currentDirection) {
                    case NORTH:
                        newDirection = Direction.EAST;
                        break;
                    case EAST:
                        newDirection = Direction.SOUTH;
                        break;
                    case SOUTH:
                        newDirection = Direction.WEST;
                        break;
                    case WEST:
                        newDirection = Direction.NORTH;
                        break;
                }
                tank.setDirection(newDirection);
            }
        }

        public void moveForward(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank != null) {
                Direction direction = tank.getDirection();
                int newX = tank.getX();
                int newY = tank.getY();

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

                if (isValidPosition(newX, newY) && !isObstacle(newX, newY)) {
                    tank.setX(newX);
                    tank.setY(newY);
                }
            }
        }

        public void fire(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank != null) {
                Direction direction = tank.getDirection();
                int x = tank.getX();
                int y = tank.getY();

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

                if (isValidPosition(x, y) && !isObstacle(x, y)) {
                    projectiles.add(new Projectile(tank.getId(), x, y, direction));
                }
            }
        }

        public void tick() {
            List<Projectile> toRemove = new ArrayList<>();

            for (Projectile projectile : projectiles) {
                Direction direction = projectile.getDirection();
                int x = projectile.getX();
                int y = projectile.getY();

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

                if (isValidPosition(x, y) && !isObstacle(x, y)) {
                    projectile.setX(x);
                    projectile.setY(y);

                    // Check for collisions with tanks
                    for (Tank tank : tanks) {
                        if (tank.getX() == x && tank.getY() == y && tank.isAlive()) {
                            tank.setHealth(tank.getHealth() - 1);
                            toRemove.add(projectile);
                            if (!tank.isAlive()) {
                                determineWinner();
                            }
                            break;
                        }
                    }
                } else {
                    // Projectile collides with boundary or obstacle
                    toRemove.add(projectile);
                }
            }

            projectiles.removeAll(toRemove);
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
            return null; // This should never happen in the default fixture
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

        private boolean isValidPosition(int x, int y) {
            return x >= 0 && x < ARENA_WIDTH && y >= 0 && y < ARENA_HEIGHT;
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
            if (tanks.size() == 1 && tanks.get(0).isAlive()) {
                winnerId = tanks.get(0).getId();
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

        public void setHealth(int health) {
            this.health = health;
        }

        public boolean isAlive() {
            return health > 0;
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

    public static enum Direction {
        NORTH,
        EAST,
        SOUTH,
        WEST
    }
}