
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
            this.tanks = new ArrayList<>();
            this.projectiles = new ArrayList<>();
            this.winnerId = -1;
            reset();
        }

        public void reset() {
            resetWithSeed(0L);
        }

        public void resetWithSeed(long seed) {
            tanks.clear();
            projectiles.clear();
            winnerId = -1;

            tanks.add(new Tank(1, 1, 0, 2, this));  // Tank 1: id=1, position (1,1), direction EAST, health=2
            tanks.add(new Tank(2, 5, 2, 2, this));  // Tank 2: id=2, position (5,1), direction WEST, health=2
        }

        public void turnLeft(int tankId) {
            Tank tank = getTank(tankId);
            if (tank != null) {
                tank.setDirection((tank.getDirection().ordinal() + 3) % 4);
            }
        }

        public void turnRight(int tankId) {
            Tank tank = getTank(tankId);
            if (tank != null) {
                tank.setDirection((tank.getDirection().ordinal() + 1) % 4);
            }
        }

        public void moveForward(int tankId) {
            Tank tank = getTank(tankId);
            if (tank == null) return;

            int newX = tank.getX();
            int newY = tank.getY();
            switch (tank.getDirection()) {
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
                tank.setX(newX);
                tank.setY(newY);
            }
        }

        public void fire(int tankId) {
            Tank tank = getTank(tankId);
            if (tank == null) return;

            int newX = tank.getX();
            int newY = tank.getY();
            switch (tank.getDirection()) {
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
                projectiles.add(new Projectile(tank.getId(), newX, newY, tank.getDirection()));
            }
        }

        public void tick() {
            for (Projectile projectile : new ArrayList<>(projectiles)) {
                int newX = projectile.getX();
                int newY = projectile.getY();
                switch (projectile.getDirection()) {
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
                    projectiles.remove(projectile);
                } else {
                    projectile.setX(newX);
                    projectile.setY(newY);
                    for (Tank tank : tanks) {
                        if (tank.getX() == newX && tank.getY() == newY) {
                            tank.setHealth(tank.getHealth() - 1);
                            if (tank.getHealth() <= 0) {
                                tanks.remove(tank);
                                if (tanks.size() == 1) {
                                    winnerId = tanks.get(0).getId();
                                }
                            }
                            projectiles.remove(projectile);
                            break;
                        }
                    }
                }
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
        private int direction;
        private int health;
        private final Arena arena;

        public Tank(int id, int x, int y, int health, Arena arena) {
            this.id = id;
            this.x = x;
            this.y = y;
            this.direction = direction;
            this.health = health;
            this.arena = arena;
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
            return Direction.values()[direction];
        }

        private void setDirection(int direction) {
            this.direction = direction;
        }

        public int getHealth() {
            return health;
        }

        private void setHealth(int health) {
            this.health = health;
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

    public static enum Direction {
        NORTH,
        EAST,
        SOUTH,
        WEST;
    }
}