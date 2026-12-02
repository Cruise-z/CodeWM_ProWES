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
        private static final List<int[]> OBSTACLES = List.of(new int[]{1, 2}, new int[]{3, 3}, new int[]{0, 5});

        private Tank tank1;
        private Tank tank2;
        private List<Projectile> projectiles;
        private int winnerId;

        public Arena() {
            reset();
        }

        public void reset() {
            resetWithSeed(0L); // Use a default seed for reset
        }

        public void resetWithSeed(long seed) {
            tank1 = new Tank(1, 1, 0, 2); // id, x, direction (EAST), health
            tank2 = new Tank(2, 5, 2, 2); // id, x, direction (WEST), health
            projectiles = new ArrayList<>();
            winnerId = -1;
        }

        public void turnLeft(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank != null) {
                tank.direction = (tank.direction + 3) % 4; // Rotate left
            }
        }

        public void turnRight(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank != null) {
                tank.direction = (tank.direction + 1) % 4; // Rotate right
            }
        }

        public void moveForward(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank != null) {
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
        }

        public void fire(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank != null) {
                int projectileX = tank.x;
                int projectileY = tank.y;
                switch (tank.direction) {
                    case 0: // EAST
                        projectileX++;
                        break;
                    case 1: // SOUTH
                        projectileY++;
                        break;
                    case 2: // WEST
                        projectileX--;
                        break;
                    case 3: // NORTH
                        projectileY--;
                        break;
                }
                if (isValidPosition(projectileX, projectileY) && !isObstacle(projectileX, projectileY)) {
                    projectiles.add(new Projectile(tank.id, projectileX, projectileY, tank.direction));
                }
            }
        }

        public void tick() {
            List<Projectile> newProjectiles = new ArrayList<>();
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
                if (isValidPosition(newX, newY) && !isObstacle(newX, newY)) {
                    projectile.x = newX;
                    projectile.y = newY;
                    if (collidesWithTank(projectile)) {
                        continue; // Remove projectile
                    }
                    newProjectiles.add(projectile);
                }
            }
            projectiles = newProjectiles;
            checkWinner();
        }

        private boolean collidesWithTank(Projectile projectile) {
            Tank tank1 = this.tank1;
            Tank tank2 = this.tank2;
            if (projectile.x == tank1.x && projectile.y == tank1.y) {
                tank1.takeDamage();
                return true;
            }
            if (projectile.x == tank2.x && projectile.y == tank2.y) {
                tank2.takeDamage();
                return true;
            }
            return false;
        }

        private void checkWinner() {
            if (!tank1.isAlive()) {
                winnerId = tank2.id;
            } else if (!tank2.isAlive()) {
                winnerId = tank1.id;
            }
        }

        public List<Tank> getTanks() {
            return Collections.unmodifiableList(List.of(tank1, tank2));
        }

        public Tank getTank(int tankId) {
            return getTankById(tankId);
        }

        private Tank getTankById(int tankId) {
            if (tank1.id == tankId) {
                return tank1;
            } else if (tank2.id == tankId) {
                return tank2;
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

        public static class Tank {
            public final int id;
            public int x;
            public int y;
            public int direction;
            public int health;

            public Tank(int id, int x, int direction, int health) {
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
                return Direction.values()[direction];
            }

            public int getHealth() {
                return health;
            }

            public boolean isAlive() {
                return health > 0;
            }

            public void takeDamage() {
                health--;
            }
        }

        public static class Projectile {
            public final int ownerId;
            public int x;
            public int y;
            public int direction;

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

            public Direction getDirection() {
                return Direction.values()[direction];
            }
        }

        public enum Direction {
            NORTH, EAST, SOUTH, WEST
        }
    }
}