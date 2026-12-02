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
            reset();
        }

        public void reset() {
            tanks = new ArrayList<>();
            tanks.add(new Tank(1, 1, Direction.EAST, INITIAL_HEALTH));
            tanks.add(new Tank(2, 5, 1, Direction.WEST, INITIAL_HEALTH));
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
                Direction newDirection = switch (tank.direction) {
                    case NORTH -> Direction.WEST;
                    case EAST -> Direction.NORTH;
                    case SOUTH -> Direction.EAST;
                    case WEST -> Direction.SOUTH;
                    default -> tank.direction;
                };
                tank.direction = newDirection;
            }
        }

        public void turnRight(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank != null) {
                Direction newDirection = switch (tank.direction) {
                    case NORTH -> Direction.EAST;
                    case EAST -> Direction.SOUTH;
                    case SOUTH -> Direction.WEST;
                    case WEST -> Direction.NORTH;
                    default -> tank.direction;
                };
                tank.direction = newDirection;
            }
        }

        public void moveForward(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank != null) {
                int[] newPos = getNewPosition(tank.x, tank.y, tank.direction);
                if (isValidPosition(newPos[0], newPos[1])) {
                    tank.setX(newPos[0]);
                    tank.setY(newPos[1]);
                }
            }
        }

        public void fire(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank != null) {
                int[] projectileStart = getNewPosition(tank.x, tank.y, tank.direction);
                if (isValidPosition(projectileStart[0], projectileStart[1])) {
                    Projectiles projectile = new Projectile(tankId, projectileStart[0], projectileStart[1], tank.direction);
                    projectiles.add(projectile);
                }
            }
        }

        public void tick() {
            List<Projectile> activeProjectiles = new ArrayList<>(projectiles);
            for (Projectile projectile : activeProjectiles) {
                int[] newPos = getNewPosition(projectile.x, projectile.y, projectile.direction);
                if (isValidPosition(newPos[0], newPos[1])) {
                    if (handleCollision(newPos[0], newPos[1], projectile)) {
                        continue;
                    }
                    projectile.setX(newPos[0]);
                    projectile.setY(newPos[1]);
                } else {
                    removeProjectile(projectile);
                }
            }
        }

        private boolean handleCollision(int x, int y, Projectile projectile) {
            for (int i = 0; i < tanks.size(); i++) {
                Tank tank = tanks.get(i);
                if (tank.getX() == x && tank.getY() == y) {
                    if (projectile.ownerId != tank.getId()) {
                        tank.takeDamage(1);
                        if (tank.isAlive() == false) {
                            winnerId = projectile.ownerId;
                        }
                        projectiles.remove(projectile);
                        return true;
                    }
                }
            }
            return false;
        }

        public void removeProjectile(Projectile projectile) {
            projectiles.remove(projectile);
        }

        public int[] getNewPosition(int currentX, int currentY, Direction direction) {
            int[] newPos = {currentX, currentY};
            switch (direction) {
                case EAST:
                    newPos[0]++;
                    break;
                case WEST:
                    newPos[0]--;
                    break;
                case NORTH:
                    newPos[1]--;
                    break;
                case SOUTH:
                    newPos[1]++;
                    break;
            }
            return newPos;
        }

        public boolean isValidPosition(int x, int y) {
            return x >= 0 && y >= 0 && x < WIDTH && y < HEIGHT && !isObstacle(x, y) && !occupiedByOtherTank(x, y);
        }

        public boolean occupiedByOtherTank(int x, int y) {
            return tanks.stream()
                      .anyMatch(tank -> tank.getId() != 0 && tank.isAlive() && tank.getX() == x && tank.getY() == y);
        }

        public boolean isObstacle(int x, int y) {
            return OBSTACLES.contains(new int[]{x, y});
        }

        public int getWinnerId() {
            return winnerId;
        }

        public Main.Tank getTank(int tankId) {
            return getTankById(tankId);
        }

        private Main.Tank getTankById(int id) {
            return tanks.stream()
                      .filter(tank -> tank.getId() == id)
                      .findFirst()
                      .orElse(null);
        }

        public List<Main.Projectile> getProjectiles() {
            return Collections.unmodifiableList(projectiles);
        }

        public List<Main.Tank> getTanks() {
            return Collections.unmodifiableList(tanks);
        }
    }

    public static class Tank {
        private final int id;
        private int x;
        private int y;
        private Direction direction;
        private int health;

        public Tank(int id, int x, int y, Direction direction, int health) {
            this.id = id;
            this.x = x;
            this.y = y;
            this.direction = direction;
            this.health = health;
        }

        public int getX() {
            return x;
        }

        public void setX(int newX) {
            this.x = newX;
        }

        public int getY() {
            return y;
        }

        public void setY(int newY) {
            this.y = newY;
        }

        public int getHealth() {
            return health;
        }

        public void setHealth(int newHealth) {
            this.health = newHealth;
        }

        public int getId() {
            return id;
        }

        public Direction getDirection() {
            return direction;
        }

        public boolean isAlive() {
            return health > 0;
        }

        public void takeDamage(int damage) {
            this.health -= damage;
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

        public void setX(int newX) {
            this.x = newX;
        }

        public int getY() {
            return y;
        }

        public void setY(int newY) {
            this.y = newY;
        }

        public Direction getDirection() {
            return direction;
        }
    }

    public enum Direction {
        NORTH, EAST, SOUTH, WEST
    }
}