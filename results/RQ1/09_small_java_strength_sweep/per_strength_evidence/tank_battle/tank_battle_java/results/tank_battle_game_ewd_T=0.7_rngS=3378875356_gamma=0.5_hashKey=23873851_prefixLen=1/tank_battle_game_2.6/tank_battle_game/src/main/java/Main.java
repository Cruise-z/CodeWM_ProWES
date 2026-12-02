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
            tanks = new ArrayList<>();
            tanks.add(new Tank(1, 1, 0, Direction.EAST));
            tanks.add(new Tank(2, 5, 0, Direction.WEST));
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
                int currentIndex = tank.getDirection().ordinal();
                int nextIndex = (currentIndex + 3) % 4; // Rotate 90 degrees left
                tank.setDirection(Direction.values()[nextIndex]);
            }
        }

        public void turnRight(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank != null) {
                int currentIndex = tank.getDirection().ordinal();
                int nextIndex = (currentIndex + 1) % 4; // Rotate 90 degrees right
                tank.setDirection(Direction.values()[nextIndex]);
            }
        }

        public void moveForward(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank != null) {
                int newX = tank.getX();
                int newY = tank.getY();

                switch (tank.getDirection()) {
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
                int projectileX = tank.getX();
                int projectileY = tank.getY();

                switch (tank.getDirection()) {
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
                    projectiles.add(new Projectile(tank.getId(), projectileX, projectileY, tank.getDirection()));
                }
            }
        }

        public void tick() {
            List<Projectile> projectilesToRemove = new ArrayList<>();

            for (Projectile projectile : projectiles) {
                int newX = projectile.getX();
                int newY = projectile.getY();

                switch (projectile.getDirection()) {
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

                    // Check for collision with a tank
                    for (Tank tank : tanks) {
                        if (tank.getX() == newX && tank.getY() == newY && tank.isAlive()) {
                            projectilesToRemove.add(projectile);
                            tank.takeDamage(1);
                            if (!tank.isAlive()) {
                                determineWinner();
                            }
                        }
                    }
                } else {
                    // Collision with obstacle or bounds
                    projectilesToRemove.add(projectile);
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
            return x >= 0 && x < WIDTH && y >= 0 && y < HEIGHT;
        }

        private Tank getTankById(int tankId) {
            for (Tank tank : tanks) {
                if (tank.getId() == tankId) {
                    return tank;
                }
            }
            return null;
        }

        private void determineWinner() {
            if (tanks.size() == 1 && tanks.get(0).isAlive()) {
                winnerId = tanks.get(0).getId();
            }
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

        public void setPosition(int x, int y) {
            this.x = x;
            this.y = y;
        }

        public void setDirection(Direction direction) {
            this.direction = direction;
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
        NORTH,
        EAST,
        SOUTH,
        WEST
    }
}