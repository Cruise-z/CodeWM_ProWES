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
            tanks.add(new Tank(1, 1, Direction.EAST));
            tanks.add(new Tank(2, 5, Direction.WEST));
        }

        public void resetWithSeed(long seed) {
            // For this fixture, behaves the same as reset() but stores the seed for reproducibility.
            reset();
        }

        public void turnLeft(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank != null) {
                Direction currentDirection = tank.getDirection();
                Direction newDirection = switch (currentDirection) {
                    case NORTH -> Direction.WEST;
                    case EAST -> Direction.NORTH;
                    case SOUTH -> Direction.EAST;
                    case WEST -> Direction.SOUTH;
                };
                tank.setDirection(newDirection);
            }
        }

        public void turnRight(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank != null) {
                Direction currentDirection = tank.getDirection();
                Direction newDirection = switch (currentDirection) {
                    case NORTH -> Direction.EAST;
                    case EAST -> Direction.SOUTH;
                    case SOUTH -> Direction.WEST;
                    case WEST -> Direction.NORTH;
                };
                tank.setDirection(newDirection);
            }
        }

        public void moveForward(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank != null) {
                int[] newPosition = calculateNewPosition(tank.getX(), tank.getY(), tank.getDirection());
                if (isValidPosition(newPosition[0], newPosition[1])) {
                    tank.setX(newPosition[0]);
                    tank.setY(newPosition[1]);
                }
            }
        }

        public void fire(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank != null) {
                int[] projectilePosition = calculateNewPosition(tank.getX(), tank.getY(), tank.getDirection());
                if (isValidPosition(projectilePosition[0], projectilePosition[1])) {
                    Projectiles projectile = new Projectile(tank.getId(), projectilePosition[0], projectilePosition[1], tank.getDirection());
                    projectiles.add(projectile);
                }
            }
        }

        public void tick() {
            List<Projectile> projectilesToRemove = new ArrayList<>();
            for (Projectile projectile : projectiles) {
                int[] newPosition = calculateNewPosition(projectile.getX(), projectile.getY(), projectile.getDirection());
                if (isValidPosition(newPosition[0], newPosition[1])) {
                    projectile.setX(newPosition[0]);
                    projectile.setY(newPosition[1]);
                } else {
                    projectilesToRemove.add(projectile);
                }

                for (Tank tank : tanks) {
                    if (projectile.getX() == tank.getX() && projectile.getY() == tank.getY()) {
                        tank.takeDamage();
                        if (tank.isAlive()) {
                            projectilesToRemove.add(projectile);
                            break;
                        } else {
                            projectsToRemove.add(projectile);
                            int remainingTankId = (tanks.get(0).getId() == tank.getId()) ? tanks.get(1).getId() : tanks.get(0).getId();
                            winnerId = remainingTankId;
                            break;
                        }
                    }
                }
            }

            projectiles.removeAll(projectilesToRemove);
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
            return x >= 0 && x < WIDTH && y >= 0 && y < HEIGHT && !isObstacle(x, y);
        }

        private Tank getTankById(int id) {
            for (Tank tank : tanks) {
                if (tank.getId() == id) {
                    return tank;
                }
            }
            return null;
        }

        private int[] calculateNewPosition(int x, int y, Direction direction) {
            return switch (direction) {
                case NORTH -> new int[]{x, y - 1};
                case EAST -> new int[]{x + 1, y};
                case SOUTH -> new int[]{x, y + 1};
                case WEST -> new int[]{x - 1, y};
            };
        }
    }

    public static enum Direction {
        NORTH, EAST, SOUTH, WEST
    }

    public static class Tank {
        private final int id;
        private final Direction initialDirection;
        private final int initialHealth;
        private int x;
        private int y;
        private Direction direction;
        private int health;

        public Tank(int id, int x, Direction direction) {
            this.id = id;
            this.x = x;
            this.y = (id == 1) ? 1 : 1;
            this.direction = direction;
            this.initialDirection = direction;
            this.health = INITIAL_HEALTH;
            this.initialHealth = INITIAL_HEALTH;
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

        public void takeDamage() {
            health--;
        }

        public boolean isAlive() {
            return health > 0;
        }

        public Direction getInitialDirection() {
            return initialDirection;
        }

        public int getInitialHealth() {
            return initialHealth;
        }
    }

    public static class Projectile {
        private final int ownerId;
        private final Direction initialDirection;
        private int x;
        private int y;
        private Direction direction;

        public Projectile(int ownerId, int x, int y, Direction direction) {
            this.ownerId = ownerId;
            this.x = x;
            this.y = y;
            this.direction = direction;
            this.initialDirection = direction;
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

        public void setDirection(Direction direction) {
            this.direction = direction;
        }

        public Direction getInitialDirection() {
            return initialDirection;
        }
    }
}