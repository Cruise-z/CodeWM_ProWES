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
        private static final int[][] OBSTACLE_MAP = {
            {1, 2},
            {3, 3},
            {0, 5}
        };
        private List<Tank> tanks;
        private List<Projectile> projectiles;
        private int winnerId;

        public Arena() {
            reset();
        }

        public void reset() {
            resetWithSeed(0L); // Use a default seed for reset
        }

        public void resetWithSeed(long seed) {
            tanks = new ArrayList<>();
            projectiles = new ArrayList<>();
            winnerId = -1;
            tanks.add(new Tank(1, 1, 1, Direction.EAST));
            tanks.add(new Tank(2, 5, 1, Direction.WEST));
        }

        public void turnLeft(int tankId) {
            Tank tank = getTank(tankId);
            if (tank != null) {
                tank.direction = Direction.values()[(tank.direction.ordinal() + 3) % 4];
            }
        }

        public void turnRight(int tankId) {
            Tank tank = getTank(tankId);
            if (tank != null) {
                tank.direction = Direction.values()[(tank.direction.ordinal() + 1) % 4];
            }
        }

        public void moveForward(int tankId) {
            Tank tank = getTank(tankId);
            if (tank != null) {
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
                if (isValidPosition(newX, newY) && !isObstacle(newX, newY)) {
                    tank.x = newX;
                    tank.y = newY;
                }
            }
        }

        public void fire(int tankId) {
            Tank tank = getTank(tankId);
            if (tank != null) {
                int projectileX = tank.x;
                int projectileY = tank.y;
                switch (tank.direction) {
                    case NORTH:
                        projectileY--;
                        break;
                    case EAST:
                        projectileX++;
                        break;
                    case SOUTH:
                        projectileY++;
                        break;
                    case WEST:
                        projectileX--;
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
                    if (handleProjectileCollision(projectile.ownerId, newX, newY)) {
                        continue;
                    }
                    projectile.x = newX;
                    projectile.y = newY;
                    newProjectiles.add(projectile);
                }
            }
            projectiles = newProjectiles;
            checkWinner();
        }

        private boolean handleProjectileCollision(int ownerId, int x, int y) {
            for (Tank tank : tanks) {
                if (tank.x == x && tank.y == y && tank.id != ownerId) {
                    tank.health--;
                    if (tank.health <= 0) {
                        winnerId = ownerId;
                        return true;
                    }
                }
            }
            return false;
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

        public boolean isObstacle(int x, int y) {
            for (int[] obstacle : OBSTACLE_MAP) {
                if (obstacle[0] == x && obstacle[1] == y) {
                    return true;
                }
            }
            return false;
        }

        private boolean isValidPosition(int x, int y) {
            return x >= 0 && x < ARENA_WIDTH && y >= 0 && y < ARENA_HEIGHT;
        }

        private void checkWinner() {
            if (tanks.size() == 1) {
                winnerId = tanks.get(0).id;
            }
        }

        public static class Tank {
            public final int id;
            public int x;
            public int y;
            public Direction direction;
            public int health;

            public Tank(int id, int x, int y, Direction direction) {
                this.id = id;
                this.x = x;
                this.y = y;
                this.direction = direction;
                this.health = 2;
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
            public final int ownerId;
            public int x;
            public int y;
            public Direction direction;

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

        public enum Direction {
            NORTH,
            EAST,
            SOUTH,
            WEST
        }
    }
}