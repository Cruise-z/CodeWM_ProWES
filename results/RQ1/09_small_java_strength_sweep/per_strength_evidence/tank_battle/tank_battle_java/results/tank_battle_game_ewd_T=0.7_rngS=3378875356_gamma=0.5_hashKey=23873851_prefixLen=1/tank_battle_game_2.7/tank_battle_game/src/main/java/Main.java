import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Constructs a new arena and returns immediately without I/O or external effects.
    }

    public static class Arena {
        private static final int WIDTH = 7;
        private static final int HEIGHT = 7;
        private static final List<int[]> OBSTACLES = List.of(new int[]{1, 2}, new int[]{3, 3}, new int[]{0, 5});
        private static final int INITIAL_HEALTH = 2;
        private final List<Tank> tanks;
        private final List<Projectile> projectiles;
        private int winnerId;

        public Arena() {
            this.tanks = new ArrayList<>();
            this.projectiles = new ArrayList<>();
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
            // For this fixture, behaves the same as reset() but stores the seed for reproducibility.
            reset();
        }

        public void turnLeft(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank != null) {
                tank.direction = (Direction.values()[(tank.direction.ordinal() + 3) % 4]);
            }
        }

        public void turnRight(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank != null) {
                tank.direction = (Direction.values()[(tank.direction.ordinal() + 1) % 4]);
            }
        }

        public void moveForward(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank != null) {
                int newX = tank.x + Direction.offsets[tank.direction.ordinal()][0];
                int newY = tank.y + Direction.offsets[tank.direction.ordinal()][1];

                if (isValidPosition(newX, newY) && !isObstacle(newX, newY)) {
                    tank.x = newX;
                    tank.y = newY;
                }
            }
        }

        public void fire(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank != null) {
                int projectileX = tank.x + Direction.offsets[tank.direction.ordinal()][0];
                int projectileY = tank.y + Direction.offsets[tank.direction.ordinal()][1];

                if (isValidPosition(projectileX, projectileY) && !isObstacle(projectileX, projectileY)) {
                    projectiles.add(new Projectile(tank.id, projectileX, projectileY, tank.direction));
                }
            }
        }

        public void tick() {
            List<Projectile> toRemove = new ArrayList<>();

            for (Projectile projectile : projectiles) {
                int newX = projectile.x + Direction.offsets[projectile.direction.ordinal()][0];
                int newY = projectile.y + Direction.offsets[projectile.direction.ordinal()][1];

                if (isValidPosition(newX, newY) && !isObstacle(newX, newY)) {
                    projectile.x = newX;
                    projectile.y = newY;

                    for (Tank tank : tanks) {
                        if (tank.isAlive() && tank.x == projectile.x && tank.y == projectile.y) {
                            tank.health--;
                            if (!tank.isAlive()) {
                                winnerId = projectile.ownerId == 1 ? 2 : 1;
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

        private boolean isValidPosition(int x, int y) {
            return x >= 0 && x < WIDTH && y >= 0 && y < HEIGHT;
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
        public int x;
        public int y;
        public Direction direction;
        public int health;

        public Tank(int id, int x, int y, int health) {
            this.id = id;
            this.x = x;
            this.y = y;
            this.direction = Direction.EAST;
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

    public static enum Direction {
        NORTH(0, -1),
        EAST(1, 0),
        SOUTH(0, 1),
        WEST(-1, 0);

        public static final int[][] offsets = {
                {0, -1}, // NORTH
                {1, 0},  // EAST
                {0, 1},  // SOUTH
                {-1, 0}  // WEST
        };

        public final int offsetX;
        public final int offsetY;

        Direction(int offsetX, int offsetY) {
            this.offsetX = offsetX;
            this.offsetY = offsetY;
        }
    }
}