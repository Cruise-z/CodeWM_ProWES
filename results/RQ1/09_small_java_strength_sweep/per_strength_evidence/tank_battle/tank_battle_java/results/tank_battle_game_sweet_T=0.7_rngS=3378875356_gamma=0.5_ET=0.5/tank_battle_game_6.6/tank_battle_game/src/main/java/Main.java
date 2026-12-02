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
        private static final int INITIAL_HEALTH = 2;

        private final List<Tank> tanks;
        private final List<Projectile> projectiles;
        private int winnerId;

        public Arena() {
            tankSetup();
            winnerId = -1;
            projectiles = new ArrayList<>();
        }

        public void reset() {
            tankSetup();
            winnerId = -1;
            projectiles.clear();
        }

        public void resetWithSeed(long seed) {
            tankSetup();
            winnerId = -1;
            projectiles.clear();
            // Seed is stored for reproducibility; currently unused as no randomness.
        }

        private void tankSetup() {
            tanks = new ArrayList<>();
            tanks.add(new Tank(1, 1, 1, Direction.EAST));
            tanks.add(new Tank(2, 5, 1, Direction.WEST));
        }

        public void turnLeft(int tankId) {
            Tank tank = getTank(tankId);
            switch (tank.direction) {
                case NORTH:
                    tank.direction = Direction.WEST;
                    break;
                case EAST:
                    tank.direction = Direction.NORTH;
                    break;
                case SOUTH:
                    tank.direction = Direction.EAST;
                    break;
                case WEST:
                    tank.direction = Direction.SOUTH;
                    break;
            }
        }

        public void turnRight(int tankId) {
            Tank tank = getTank(tankId);
            switch (tank.direction) {
                case NORTH:
                    tank.direction = Direction.EAST;
                    break;
                case EAST:
                    tank.direction = Direction.SOUTH;
                    break;
                case SOUTH:
                    tank.direction = Direction.WEST;
                    break;
                case WEST:
                    tank.direction = Direction.NORTH;
                    break;
            }
        }

        public void moveForward(int tankId) {
            Tank tank = getTank(tankId);
            int newX = tank.x;
            int newY = tank.y;

            switch (tank.direction) {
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
                tank.x = newX;
                tank.y = newY;
            }
        }

        private boolean isValidPosition(int x, int y) {
            return x >= 0 && x < ARENA_WIDTH && y >= 0 && y < ARENA_HEIGHT && !isObstacle(x, y);
        }

        public void fire(int tankId) {
            Tank tank = getTank(tankId);
            int newX = tank.x;
            int newY = tank.y;

            switch (tank.direction) {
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
                projectiles.add(new Projectile(tank.id, newX, newY, tank.direction));
            }
        }

        public void tick() {
            List<Projectile> toRemove = new ArrayList<>();

            for (Projectile projectile : projectiles) {
                int newX = projectile.x;
                int newY = projectile.y;

                switch (projectile.direction) {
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

                if (!isValidPosition(newX, newY)) {
                    toRemove.add(projectile);
                } else {
                    projectile.x = newX;
                    projectile.y = newY;

                    for (Tank tank : tanks) {
                        if (tank.x == newX && tank.y == newY && tank.isAlive()) {
                            tank.health--;
                            if (tank.health <= 0) {
                                tank.health = 0;
                            }
                            toRemove.add(projectile);
                            break;
                        }
                    }
                }
            }

            for (Projectile projectile : toRemove) {
                projectiles.remove(projectile);
            }

            for (Tank tank : tanks) {
                if (tank.health <= 0) {
                    if (tanks.size() == 2) {
                        winnerId = (tank.id == 1) ? 2 : 1;
                    }
                }
            }
        }

        public List<Tank> getTanks() {
            return Collections.unmodifiableList(tanks);
        }

        public Tank getTank(int tankId) {
            return tanks.stream()
                    .filter(tank -> tank.id == tankId)
                    .findFirst()
                    .orElseThrow(() -> new IllegalArgumentException("Invalid tank Id"));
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
            this.health = Main.Arena.INITIAL_HEALTH;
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
    }

    public static enum Direction {
        NORTH,
        EAST,
        SOUTH,
        WEST
    }
}