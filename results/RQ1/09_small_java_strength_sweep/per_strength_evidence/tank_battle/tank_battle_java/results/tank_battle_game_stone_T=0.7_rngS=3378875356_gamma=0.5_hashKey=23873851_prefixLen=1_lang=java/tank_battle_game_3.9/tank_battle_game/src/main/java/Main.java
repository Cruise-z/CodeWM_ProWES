import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Constructs a new arena and returns immediately without I/O or external effects.
        new Arena();
    }

    public static class Arena {
        private static final int WIDTH = 7;
        private static final int HEIGHT = 7;
        private static final List<int[]> OBSTACLES = List.of(new int[]{1, 2}, new int[]{3, 3}, new int[]{0, 5});
        private final List<Tank> tanks;
        private final List<Projectile> projectiles;
        private int winnerId;
        private long seed; // Not used but kept for potential future enhancements.

        public Arena() {
            this.tanks = new ArrayList<>();
            this.projectiles = new ArrayList<>();
            this.winnerId = -1;
            this.seed = 0L;
            reset();
        }

        public void reset() {
            tanks.clear();
            projectiles.clear();
            winnerId = -1;
            tanks.add(new Tank(1, 1, Direction.EAST, 2));
            tanks.add(new Tank(2, 5, 1, Direction.WEST, 2));
        }

        public void resetWithSeed(long seed) {
            this.seed = seed;
            reset(); // For this fixture, behaves the same as reset().
        }

        public void turnLeft(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank != null) {
                Direction current = tank.getDirection();
                switch (current) {
                    case NORTH:
                        tank.setDirection(Direction.WEST);
                        break;
                    case EAST:
                        tank.setDirection(Direction.NORTH);
                        break;
                    case SOUTH:
                        tank.setDirection(Direction.EAST);
                        break;
                    case WEST:
                        tank.setDirection(Direction.SOUTH);
                        break;
                }
            }
        }

        public void turnRight(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank != null) {
                Direction current = tank.getDirection();
                switch (current) {
                    case NORTH:
                        tank.setDirection(Direction.EAST);
                        break;
                    case EAST:
                        tank.setDirection(Direction.SOUTH);
                        break;
                    case SOUTH:
                        tank.setDirection(Direction.WEST);
                        break;
                    case WEST:
                        tank.setDirection(Direction.NORTH);
                        break;
                }
            }
        }

        public void moveForward(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank != null) {
                int x = tank.getX();
                int y = tank.getY();
                Direction direction = tank.getDirection();
                int newX = x;
                int newY = y;

                switch (direction) {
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
                    tank.setPosition(newX, newY);
                }
            }
        }

        public void fire(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank != null) {
                int x = tank.getX();
                int y = tank.getY();
                Direction direction = tank.getDirection();
                int projectileX = x;
                int projectileY = y;

                switch (direction) {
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
                    projectiles.add(new Projectile(tankId, projectileX, projectileY, direction));
                }
            }
        }

        public void tick() {
            List<Projectile> projectilesToRemove = new ArrayList<>();

            for (Projectile projectile : projectiles) {
                int x = projectile.getX();
                int y = projectile.getY();
                Direction direction = projectile.getDirection();
                int newX = x;
                int newY = y;

                switch (direction) {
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
                    projectile.setPosition(newX, newY);

                    // Check for collision with tanks
                    for (Tank tank : tanks) {
                        if (tank.isAlive() && tank.getX() == newX && tank.getY() == newY) {
                            projectilesToRemove.add(projectile);
                            tank.takeDamage(1);
                            if (tank.getHealth() <= 0) {
                                winnerId = tank.getId() == 1 ? 2 : 1;
                            }
                        }
                    }
                } else {
                    // Collision with boundary or obstacle
                    projectilesToRemove.add(projectile);
                }
            }

            projectiles.removeAll(projectilesToRemove);
            checkWinner();
        }

        private void checkWinner() {
            int remainingTanks = 0;
            for (Tank tank : tanks) {
                if (tank.isAlive()) {
                    remainingTanks++;
                    if (remainingTanks > 1) {
                        winnerId = -1;
                        return;
                    }
                    winnerId = tank.getId();
                }
            }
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

        private Tank getTankById(int id) {
            for (Tank tank : tanks) {
                if (tank.getId() == id) {
                    return tank;
                }
            }
            return null;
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

        public void setDirection(Direction direction) {
            this.direction = direction;
        }

        public void setPosition(int x, int y) {
            this.x = x;
            this.y = y;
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

        public int getY() {
            return y;
        }

        public Direction getDirection() {
            return direction;
        }

        public void setPosition(int x, int y) {
            this.x = x;
            this.y = y;
        }
    }

    public enum Direction {
        NORTH, EAST, SOUTH, WEST
    }
}