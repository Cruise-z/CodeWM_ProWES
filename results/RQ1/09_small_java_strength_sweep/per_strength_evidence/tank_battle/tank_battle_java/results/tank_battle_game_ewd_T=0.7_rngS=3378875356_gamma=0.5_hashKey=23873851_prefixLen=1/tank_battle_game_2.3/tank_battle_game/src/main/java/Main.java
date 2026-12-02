import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Constructs a new Arena and returns immediately without I/O or external effects.
    }

    public static class Arena {
        private static final int WIDTH = 7;
        private static final int HEIGHT = 7;
        private static final List<int[]> OBSTACLES = List.of(new int[]{1, 2}, new int[]{3, 3}, new int[]{0, 5});
        private List<Tank> tanks;
        private List<Projectile> projectiles;
        private int winnerId;

        public Arena() {
            reset();
        }

        public void reset() {
            resetWithSeed(0L);
        }

        public void resetWithSeed(long seed) {
            tanks = new ArrayList<>();
            tanks.add(new Tank(1, 1, Direction.EAST, 2));
            tanks.add(new Tank(2, 5, Direction.WEST, 2));
            projectiles = new ArrayList<>();
            winnerId = -1;
        }

        public void turnLeft(int tankId) {
            Tank tank = findTankById(tankId);
            if (tank != null) {
                int index = (tank.direction.ordinal() - 1 + 4) % 4; // Rotate counter-clockwise
                tank.direction = Direction.values()[index];
            }
        }

        public void turnRight(int tankId) {
            Tank tank = findTankById(tankId);
            if (tank != null) {
                int index = (tank.direction.ordinal() + 1) % 4; // Rotate clockwise
                tank.direction = Direction.values()[index];
            }
        }

        public void moveForward(int tankId) {
            Tank tank = findTankById(tankId);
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
            Tank tank = findTankById(tankId);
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
            List<Projectile> remainingProjectiles = new ArrayList<>();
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
                    projectile.x = newX;
                    projectile.y = newY;
                    remainingProjectiles.add(projectile);
                } else {
                    if (isTankAt(projectile.x, projectile.y)) {
                        int tankId = getTankIdAt(projectile.x, projectile.y);
                        if (tankId != -1) {
                            Tank tank = findTankById(tankId);
                            if (tank != null) {
                                tank.health--;
                                if (tank.health <= 0) {
                                    tank.health = 0;
                                    determineWinner();
                                }
                            }
                        }
                    }
                }
            }
            projectiles = remainingProjectiles;
        }

        public List<Tank> getTanks() {
            return Collections.unmodifiableList(tanks);
        }

        public Tank getTank(int tankId) {
            return findTankById(tankId);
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

        private Tank findTankById(int tankId) {
            for (Tank tank : tanks) {
                if (tank.id == tankId) {
                    return tank;
                }
            }
            return null;
        }

        private boolean isTankAt(int x, int y) {
            for (Tank tank : tanks) {
                if (tank.x == x && tank.y == y) {
                    return true;
                }
            }
            return false;
        }

        private int getTankIdAt(int x, int y) {
            for (Tank tank : tanks) {
                if (tank.x == x && tank.y == y) {
                    return tank.id;
                }
            }
            return -1;
        }

        private void determineWinner() {
            if (tanks.size() == 1) {
                winnerId = tanks.get(0).id;
            }
        }
    }

    public static class Tank {
        public int id;
        public int x;
        public int y;
        public Direction direction;
        public int health;

        public Tank(int id, int x, Direction direction, int health) {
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
        public int ownerId;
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
        NORTH, EAST, SOUTH, WEST
    }
}