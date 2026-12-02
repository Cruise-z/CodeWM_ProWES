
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

        private final List<Tank> tanks;
        private final List<Projectile> projectiles;
        private int winnerId;

        public Arena() {
            tanks = new ArrayList<>(2);
            projectiles = new ArrayList<>();
            winnerId = -1;
            reset();
        }

        public void reset() {
            resetWithSeed(0L);
        }

        public void resetWithSeed(long seed) {
            tanks.clear();
            projects.clear();
            winnerId = -1;

            tanks.add(new Tank(1, 1, 0, Direction.EAST));
            tanks.add(new Tank(2, 5, 0, Direction.WEST));
        }

        public void turnLeft(int tankId) {
            Tank tank = getTank(tankId);
            if (tank == null) return;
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
            if (tank == null) return;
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
            if (tank == null) return;
            int newX = tank.x;
            int newY = tank.y;

            switch (tank.direction) {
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
                tank.x = newX;
                tank.y = newY;
            }
        }

        public void fire(int tankId) {
            Tank tank = getTank(tankId);
            if (tank == null) return;
            int newX = tank.x;
            int newY = tank.y;

            switch (tank.direction) {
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
                projectiles.add(new Projectile(tankId, newX, newY, tank.direction));
            }
        }

        public void tick() {
            List<Projectile> toRemove = new ArrayList<>();

            for (Projectile projectile : projectiles) {
                int newX = projectile.x;
                int newY = projectile.y;

                switch (projectile.direction) {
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

                if (!isValidPosition(newX, newY) || isObstacle(newX, newY)) {
                    toRemove.add(projectile);
                } else {
                    for (Tank tank : tanks) {
                        if (tank.id != projectile.ownerId && tank.x == newX && tank.y == newY && tank.isAlive()) {
                            tank.health -= 1;
                            if (tank.health <= 0) {
                                tanks.remove(tank);
                                if (tanks.size() == 1) {
                                    winnerId = tanks.get(0).id;
                                }
                            }
                            toRemove.add(projectile);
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
        private Direction direction;
        private int health;

        public Tank(int id, int x, int y, Direction direction) {
            this.id = id;
            this.x = x;
            this.y = y;
            this.direction = direction;
            this.health = 2; // Fixed health initially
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
    }

    public static enum Direction {
        NORTH,
        EAST,
        SOUTH,
        WEST;
    }
}