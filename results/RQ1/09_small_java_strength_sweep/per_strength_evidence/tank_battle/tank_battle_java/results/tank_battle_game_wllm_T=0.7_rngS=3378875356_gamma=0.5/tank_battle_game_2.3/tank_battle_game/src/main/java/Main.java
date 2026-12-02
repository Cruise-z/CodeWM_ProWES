
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Entry point constructs a fresh Arena and returns immediately without side effects.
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
            tanks = new ArrayList<>();
            projectiles = new ArrayList<>();
            winnerId = -1;
            reset();
        }

        public void reset() {
            tanks.clear();
            projectiles.clear();
            winnerId = -1;

            tanks.add(new Tank(1, 1, 0, INITIAL_HEALTH)); // Tank 1 at (1,1), facing EAST
            tanks.add(new Tank(2, 5, 2, INITIAL_HEALTH)); // Tank 2 at (5,1), facing WEST
        }

        public void resetWithSeed(long seed) {
            // For this fixture, resetWithSeed behaves the same as reset.
            reset();
        }

        public void turnLeft(int tankId) {
            Tank tank = getTank(tankId);
            if (tank != null) {
                tank.direction = (tank.direction + 3) % 4; // Rotate 90 degrees left
            }
        }

        public void turnRight(int tankId) {
            Tank tank = getTank(tankId);
            if (tank != null) {
                tank.direction = (tank.direction + 1) % 4; // Rotate 90 degrees right
            }
        }

        public void moveForward(int tankId) {
            Tank tank = getTank(tankId);
            if (tank == null) {
                return;
            }

            int newX = tank.x;
            int newY = tank.y;

            switch (tank.direction) {
                case 0: // EAST
                    newX++;
                    break;
                case 1: // SOUTH
                    newY++;
                    break;
                case 2: // WEST
                    newX--;
                    break;
                case 3: // NORTH
                    newY--;
                    break;
            }

            if (isValidPosition(newX, newY) && !isObstacle(newX, newY)) {
                tank.x = newX;
                tank.y = newY;
            }
        }

        public void fire(int tankId) {
            Tank tank = getTank(tankId);
            if (tank == null) {
                return;
            }

            int newX = tank.x;
            int newY = tank.y;

            switch (tank.direction) {
                case 0: // EAST
                    newX++;
                    break;
                case 1: // SOUTH
                    newY++;
                    break;
                case 2: // WEST
                    newX--;
                    break;
                case 3: // NORTH
                    newY--;
                    break;
            }

            if (isValidPosition(newX, newY) && !isObstacle(newX, newY)) {
                projectiles.add(new Projectile(tank.id, newX, newY, tank.direction));
            }
        }

        public void tick() {
            List<Projectile> toRemove = new ArrayList<>();

            for (Projectile projectile : projectiles) {
                int newX = projectile.x;
                int newY = projectile.y;

                switch (projectile.direction) {
                    case 0: // EAST
                        newX++;
                        break;
                    case 1: // SOUTH
                        newY++;
                        break;
                    case 2: // WEST
                        newX--;
                        break;
                    case 3: // NORTH
                        newY--;
                        break;
                }

                if (!isValidPosition(newX, newY) || isObstacle(newX, newY)) {
                    toRemove.add(projectile);
                } else {
                    for (Tank tank : tanks) {
                        if (tank.isAlive() && tank.x == newX && tank.y == newY) {
                            tank.health--;
                            toRemove.add(projectile);
                            if (!tank.isAlive()) {
                                determineWinner();
                            }
                            break;
                        }
                    }

                    if (!toRemove.contains(projectile)) {
                        projectile.x = newX;
                        projectile.y = newY;
                    }
                }
            }

            projectiles.removeAll(toRemove);
        }

        private void determineWinner() {
            if (tanks.size() == 1) {
                winnerId = tanks.get(0).id;
            }
        }

        private boolean isObstacle(int x, int y) {
            for (int[] obstacle : OBSTACLES) {
                if (obstacle[0] == x && obstacle[1] == y) {
                    return true;
                }
            }
            return false;
        }

        private boolean isValidPosition(int x, int y) {
            return x >= 0 && x < WIDTH && y >= 0 && y < HEIGHT;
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
            return null;
        }

        public List<Projectile> getProjectiles() {
            return Collections.unmodifiableList(projectiles);
        }

        public int getWinnerId() {
            return winnerId;
        }
    }

    public static class Tank {
        private final int id;
        private int x;
        private int y;
        private int direction;
        private int health;

        public Tank(int id, int x, int y, int health) {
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

        public Main.Direction getDirection() {
            return Main.Direction.values()[direction];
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
        private final int direction;

        public Projectile(int ownerId, int x, int y, int direction) {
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

        public Main.Direction getDirection() {
            return Main.Direction.values()[direction];
        }
    }

    public static enum Direction {
        NORTH,
        EAST,
        SOUTH,
        WEST
    }
}