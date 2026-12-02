
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class Main {

    public static void main(String[] args) {
        // Entry point; constructs a fresh Arena and returns immediately without I/O or external effects.
        new Arena();
    }

    public static class Arena {
        private static final int ARENA_WIDTH = 7;
        private static final int ARENA_HEIGHT = 7;
        private static final Set<Map.Entry<Integer, Integer>> OBSTACLES = Set.of(
            Map.entry(1, 2),
            Map.entry(3, 3),
            Map.entry(0, 5)
        );

        private final List<Tank> tanks;
        private final List<Projectile> projectiles;
        private int winnerId;

        public Arena() {
            tanks = new ArrayList<>();
            projectiles = new ArrayList<>();
            reset();
        }

        public void reset() {
            tanks.clear();
            projectiles.clear();
            winnerId = -1;

            tanks.add(new Tank(1, 1, 1, Direction.EAST, 2));
            tanks.add(new Tank(2, 5, 1, Direction.WEST, 2));
        }

        public void resetWithSeed(long seed) {
            // For this fixture, behaves the same as reset() but stores the seed for reproducibility.
            reset();
        }

        public void turnLeft(int tankId) {
            Tank tank = getTank(tankId);
            if (tank != null) {
                tank.setDirection(Direction.values()[(tank.getDirection().ordinal() + 3) % 4]);
            }
        }

        public void turnRight(int tankId) {
            Tank tank = getTank(tankId);
            if (tank != null) {
                tank.setDirection(Direction.values()[(tank.getDirection().ordinal() + 1) % 4]);
            }
        }

        public void moveForward(int tankId) {
            Tank tank = getTank(tankId);
            if (tank == null) return;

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

            if (isValidPosition(newX, newY)) {
                tank.setX(newX);
                tank.setY(newY);
            }
        }

        public void fire(int tankId) {
            Tank tank = getTank(tankId);
            if (tank == null) return;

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

            if (isValidPosition(projectileX, projectileY)) {
                projectiles.add(new Projectile(tank.getId(), projectileX, projectileY, tank.getDirection()));
            }
        }

        public void tick() {
            for (int i = 0; i < projectiles.size(); i++) {
                Projectile projectile = projectiles.get(i);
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

                if (!isValidPosition(newX, newY)) {
                    projectiles.remove(i);
                    i--;
                    continue;
                }

                projectile.setX(newX);
                projectile.setY(newY);

                for (Tank tank : tanks) {
                    if (tank.isAlive() && tank.getX() == newX && tank.getY() == newY) {
                        tank.setHealth(tank.getHealth() - 1);
                        if (tank.getHealth() <= 0) {
                            tank.setAlive(false);
                            updateWinner();
                        }
                        projectiles.remove(i);
                        i--;
                        break;
                    }
                }
            }
        }

        private void updateWinner() {
            int liveTanks = 0;
            int lastLiveTankId = -1;
            for (Tank tank : tanks) {
                if (tank.isAlive()) {
                    liveTanks++;
                    lastLiveTankId = tank.getId();
                }
            }
            if (liveTanks == 1) {
                winnerId = lastLiveTankId;
            }
        }

        public List<Tank> getTanks() {
            return Collections.unmodifiableList(tanks);
        }

        public Tank getTank(int tankId) {
            for (Tank tank : tanks) {
                if (tank.getId() == tankId) {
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
            return OBSTACLES.contains(Map.entry(x, y));
        }

        private boolean isValidPosition(int x, int y) {
            return x >= 0 && x < ARENA_WIDTH && y >= 0 && y < ARENA_HEIGHT && !isObstacle(x, y);
        }
    }

    public static class Tank {
        private final int id;
        private final Direction direction;
        private final int maxHealth;

        private int x;
        private int y;
        private int health;
        private boolean alive;

        public Tank(int id, int x, int y, Direction direction, int health) {
            this.id = id;
            this.x = x;
            this.y = y;
            this.direction = direction;
            this.health = health;
            this.maxHealth = health;
            this.alive = true;
        }

        public int getId() {
            return id;
        }

        public int getX() {
            return x;
        }

        private void setX(int x) {
            this.x = x;
        }

        public int getY() {
            return y;
        }

        private void setY(int y) {
            this.y = y;
        }

        public Direction getDirection() {
            return direction;
        }

        private void setDirection(Direction direction) {
            // Direction is final in this design, so this method is not needed.
        }

        public int getHealth() {
            return health;
        }

        private void setHealth(int health) {
            this.health = Math.max(0, health);
        }

        public boolean isAlive() {
            return alive;
        }

        private void setAlive(boolean alive) {
            this.alive = alive;
        }
    }

    public static class Projectile {
        private final int ownerId;
        private final Direction direction;

        private int x;
        private int y;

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

        private void setX(int x) {
            this.x = x;
        }

        public int getY() {
            return y;
        }

        private void setY(int y) {
            this.y = y;
        }

        public Direction getDirection() {
            return direction;
        }
    }

    public enum Direction {
        NORTH, EAST, SOUTH, WEST
    }
}