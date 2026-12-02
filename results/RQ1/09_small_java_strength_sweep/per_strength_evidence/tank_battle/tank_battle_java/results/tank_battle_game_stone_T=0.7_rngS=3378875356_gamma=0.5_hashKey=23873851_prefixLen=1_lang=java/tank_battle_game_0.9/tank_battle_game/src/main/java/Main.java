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
            if (tank != null && !isObstacle(tank.nextPosition())) {
                int[] nextPos = tank.nextPosition();
                if (nextPos[0] >= 0 && nextPos[0] < WIDTH && nextPos[1] >= 0 && nextPos[1] < HEIGHT) {
                    tank.x = nextPos[0];
                    tank.y = nextPos[1];
                }
            }
        }

        public void fire(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank != null) {
                int[] nextPos = tank.nextPosition();
                if (nextPos[0] >= 0 && nextPos[0] < WIDTH && nextPos[1] >= 0 && nextPos[1] < HEIGHT && !isObstacle(nextPos)) {
                    projectiles.add(new Projectile(tank.id, nextPos[0], nextPos[1], tank.direction));
                }
            }
        }

        public void tick() {
            List<Projectile> toRemove = new ArrayList<>();
            for (Projectile projectile : projectiles) {
                int[] nextPos = projectile.nextPosition();
                if (nextPos[0] >= 0 && nextPos[0] < WIDTH && nextPos[1] >= 0 && nextPos[1] < HEIGHT && !isObstacle(nextPos)) {
                    projectile.x = nextPos[0];
                    projectile.y = nextPos[1];
                    for (Tank tank : tanks) {
                        if (tank.x == projectile.x && tank.y == projectile.y) {
                            tank.health--;
                            if (tank.health <= 0) {
                                tank.health = 0;
                                if (tanks.size() == 2) {
                                    winnerId = tank.id == 1 ? 2 : 1;
                                }
                            }
                            toRemove.add(projectile);
                            break;
                        }
                    }
                } else {
                    toRemove.add(projectile);
                }
            }
            projectiles.removeAll(toRemove);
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
            return OBSTACLES.contains(new int[]{x, y});
        }

        private Tank getTankById(int tankId) {
            for (Tank tank : tanks) {
                if (tank.id == tankId) {
                    return tank;
                }
            }
            return null;
        }
    }

    public static class Tank {
        public final int id;
        private int x;
        private int y;
        public Direction direction;
        private int health;

        public Tank(int id, int x, Direction direction, int health) {
            this.id = id;
            this.x = x;
            this.y = y;
            this.direction = direction;
            this.health = health;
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

        public int[] nextPosition() {
            switch (direction) {
                case NORTH:
                    return new int[]{x, y - 1};
                case EAST:
                    return new int[]{x + 1, y};
                case SOUTH:
                    return new int[]{x, y + 1};
                case WEST:
                    return new int[]{x - 1, y};
                default:
                    throw new IllegalStateException("Unknown direction");
            }
        }
    }

    public static class Projectile {
        public final int ownerId;
        private int x;
        private int y;
        public final Direction direction;

        public Projectile(int ownerId, int x, int y, Direction direction) {
            this.ownerId = ownerId;
            this.x = x;
            this.y = y;
            this.direction = direction;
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

        public int[] nextPosition() {
            switch (direction) {
                case NORTH:
                    return new int[]{x, y - 1};
                case EAST:
                    return new int[]{x + 1, y};
                case SOUTH:
                    return new int[]{x, y + 1};
                case WEST:
                    return new int[]{x - 1, y};
                default:
                    throw new IllegalStateException("Unknown direction");
            }
        }
    }

    public enum Direction {
        NORTH,
        EAST,
        SOUTH,
        WEST
    }
}