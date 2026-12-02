
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Entry point constructs a new Arena and returns without side effects
        new Arena();
    }

    public static class Arena {
        private static final int ARENA_WIDTH = 7;
        private static final int ARENA_HEIGHT = 7;
        private static final List<int[]> OBSTACLES = List.of(
                new int[]{1, 2},
                new int[]{3, 3},
                new int[]{0, 5}
        );

        private List<Tank> tanks;
        private List<Projectile> projectiles;
        private int winnerId;

        public Arena() {
            reset();
        }

        public void reset() {
            resetWithSeed(0L);
        }

        public void resetWithSeed(long seed) {
            winnerId = -1;
            tanks = new ArrayList<>();
            tanks.add(new Tank(1, 1, 0));  // Position (1,1), facing EAST (0)
            tanks.add(new Tank(2, 5, 2));  // Position (5,1), facing WEST (2)
            projectiles = new ArrayList<>();
        }

        public void turnLeft(int tankId) {
            Tank tank = getTank(tankId);
            if (tank != null) {
                tank.setDirection((tank.getDirection() + 3) % 4); // Rotate left 90 degrees
            }
        }

        public void turnRight(int tankId) {
            Tank tank = getTank(tankId);
            if (tank != null) {
                tank.setDirection((tank.getDirection() + 1) % 4); // Rotate right 90 degrees
            }
        }

        public void moveForward(int tankId) {
            Tank tank = getTank(tankId);
            if (tank != null) {
                int newX = tank.getX();
                int newY = tank.getY();
                Direction dir = Direction.values()[tank.getDirection()];
                switch (dir) {
                    case NORTH:
                        newY -= 1;
                        break;
                    case EAST:
                        newX += 1;
                        break;
                    case SOUTH:
                        newY += 1;
                        break;
                    case WEST:
                        newX -= 1;
                        break;
                }

                if (isValidPosition(newX, newY) && !isObstacle(newX, newY)) {
                    tank.setPosition(newX, newY);
                }
            }
        }

        public void fire(int tankId) {
            Tank tank = getTank(tankId);
            if (tank != null) {
                int newX = tank.getX();
                int newY = tank.getY();
                Direction dir = Direction.values()[tank.getDirection()];
                switch (dir) {
                    case NORTH:
                        newY -= 1;
                        break;
                    case EAST:
                        newX += 1;
                        break;
                    case SOUTH:
                        newY += 1;
                        break;
                    case WEST:
                        newX -= 1;
                        break;
                }

                if (isValidPosition(newX, newY) && !isObstacle(newX, newY)) {
                    projectiles.add(new Projectile(tank.getId(), newX, newY, dir));
                }
            }
        }

        public void tick() {
            List<Projectile> toRemove = new ArrayList<>();
            for (Projectile projectile : projectiles) {
                int newX = projectile.getX();
                int newY = projectile.getY();
                Direction dir = projectile.getDirection();
                switch (dir) {
                    case NORTH:
                        newY -= 1;
                        break;
                    case EAST:
                        newX += 1;
                        break;
                    case SOUTH:
                        newY += 1;
                        break;
                    case WEST:
                        newX -= 1;
                        break;
                }

                if (isValidPosition(newX, newY) && !isObstacle(newX, newY)) {
                    projectile.setPosition(newX, newY);

                    for (Tank tank : tanks) {
                        if (tank.getX() == newX && tank.getY() == newY && tank.isAlive()) {
                            tank.setHealth(tank.getHealth() - 1);
                            toRemove.add(projectile);
                            if (tank.getHealth() <= 0) {
                                tank.setAlive(false);
                            }
                            break;
                        }
                    }
                } else {
                    toRemove.add(projectile); // Out of bounds or hit an obstacle
                }
            }
            projectiles.removeAll(toRemove);

            if (tanks.size() == 1 && tanks.get(0).isAlive()) {
                winnerId = tanks.get(0).getId();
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

        private boolean isValidPosition(int x, int y) {
            return x >= 0 && x < ARENA_WIDTH && y >= 0 && y < ARENA_HEIGHT;
        }
    }

    public static class Tank {
        private final int id;
        private int x;
        private int y;
        private int direction;
        private int health;
        private boolean alive;

        public Tank(int id, int x, int y) {
            this.id = id;
            this.x = x;
            this.y = y;
            this.direction = EAST.getValue(); // Default to EAST
            this.health = 2; // Initial health
            this.alive = true;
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

        public int getDirection() {
            return direction;
        }

        public int getHealth() {
            return health;
        }

        public boolean isAlive() {
            return alive;
        }

        public void setPosition(int x, int y) {
            this.x = x;
            this.y = y;
        }

        public void setDirection(int direction) {
            this.direction = direction;
        }

        public void setHealth(int health) {
            this.health = health;
            if (this.health <= 0) {
                this.alive = false;
            }
        }

        public void setAlive(boolean alive) {
            this.alive = alive;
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
        NORTH(0),
        EAST(1),
        SOUTH(2),
        WEST(3);

        private final int value;

        Direction(int value) {
            this.value = value;
        }

        public int getValue() {
            return value;
        }
    }
}