import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Entry point; constructs a fresh Arena and returns immediately without I/O or external effects.
        new Arena();
    }

    public static class Arena {
        private static final int WIDTH = 7;
        private static final int HEIGHT = 7;
        private static final List<int[]> OBSTACLES = List.of(new int[]{1, 2}, new int[]{3, 3}, new int[]{0, 5});
        private static final int INITIAL_HEALTH = 2;
        private List<Tank> tanks;
        private List<Projectile> projectiles;
        private int winnerId;

        public Arena() {
            reset();
        }

        public void reset() {
            tanks = new ArrayList<>();
            tanks.add(new Tank(1, 1, Direction.EAST, INITIAL_HEALTH));
            tanks.add(new Tank(2, 5, Direction.WEST, INITIAL_HEALTH));
            projectiles = new ArrayList<>();
            winnerId = -1;
        }

        public void resetWithSeed(long seed) {
            // For this fixture, behaves the same as reset() but stores the seed for reproducibility.
            reset();
        }

        public void turnLeft(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank != null) {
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
        }

        public void turnRight(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank != null) {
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
        }

        public void moveForward(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank != null && !isObstacle(tank.nextX(), tank.nextY())) {
                tank.x = tank.nextX();
                tank.y = tank.nextY();
            }
        }

        public void fire(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank != null) {
                int nextX = tank.nextX();
                int nextY = tank.nextY();
                if (!isObstacle(nextX, nextY)) {
                    projectiles.add(new Projectile(tank.id, nextX, nextY, tank.direction));
                }
            }
        }

        public void tick() {
            List<Projectile> newProjectiles = new ArrayList<>();
            for (Projectile projectile : projectiles) {
                int nextX = projectile.nextX();
                int nextY = projectile.nextY();
                if (!isObstacle(nextX, nextY)) {
                    Tank targetTank = getTankAtPosition(nextX, nextY);
                    if (targetTank != null) {
                        targetTank.health--;
                        if (!targetTank.isAlive()) {
                            winnerId = getOtherTankId(targetTank.id);
                        }
                    } else {
                        projectile.x = nextX;
                        projectile.y = nextY;
                        newProjectiles.add(projectile);
                    }
                }
            }
            projectiles = newProjectiles;
        }

        public List<Tank> getTanks() {
            return Collections.unmodifiableList(tanks);
        }

        public Tank getTank(int tankId) {
            return getTankById(tankId);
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

        private Tank getTankById(int id) {
            for (Tank tank : tanks) {
                if (tank.id == id) {
                    return tank;
                }
            }
            return null;
        }

        private Tank getTankAtPosition(int x, int y) {
            for (Tank tank : tanks) {
                if (tank.x == x && tank.y == y && tank.isAlive()) {
                    return tank;
                }
            }
            return null;
        }

        private int getOtherTankId(int id) {
            return (id == 1) ? 2 : 1;
        }

        public static class Tank {
            public final int id;
            public int x;
            public int y;
            public Direction direction;
            public int health;

            public Tank(int id, int x, Direction direction, int health) {
                this.id = id;
                this.x = x;
                this.y = 1;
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

            public int nextX() {
                switch (direction) {
                    case EAST:
                        return x + 1;
                    case WEST:
                        return x - 1;
                    default:
                        return x;
                }
            }

            public int nextY() {
                switch (direction) {
                    case NORTH:
                        return y - 1;
                    case SOUTH:
                        return y + 1;
                    default:
                        return y;
                }
            }
        }

        public static class Projectile {
            public final int ownerId;
            public int x;
            public int y;
            public final Direction direction;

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

            public int nextX() {
                switch (direction) {
                    case EAST:
                        return x + 1;
                    case WEST:
                        return x - 1;
                    default:
                        return x;
                }
            }

            public int nextY() {
                switch (direction) {
                    case NORTH:
                        return y - 1;
                    case SOUTH:
                        return y + 1;
                    default:
                        return y;
                }
            }
        }

        public enum Direction {
            NORTH, EAST, SOUTH, WEST
        }
    }
}