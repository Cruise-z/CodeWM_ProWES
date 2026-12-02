
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Main {

    public static class Arena {
        private static final int WIDTH = 7;
        private static final int HEIGHT = 7;
        private static final int[][] OBSTACLES = {{1, 2}, {3, 3}, {0, 5}};
        private static final int INITIAL_HEALTH = 2;

        private List<Tank> tanks;
        private List<Projectile> projectiles;
        private int winnerId;

        public Arena() {
            reset();
        }

        public void reset() {
            tanks = new ArrayList<>();
            tanks.add(new Tank(1, 1, 1, Direction.EAST));
            tanks.add(new Tank(2, 5, 1, Direction.WEST));
            projectiles = new ArrayList<>();
            winnerId = -1;
        }

        public void resetWithSeed(long seed) {
            reset();
            // This specific game implementation doesn't utilize seed.
            // It can be extended in a future version for randomization.
        }

        public void turnLeft(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank == null) return;
            switch (tank.direction) {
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

        public void turnRight(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank == null) return;
            switch (tank.direction) {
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

        public void moveForward(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank == null || isObstacle(tank.x, tank.y)) return;
            switch (tank.direction) {
                case NORTH:
                    if (tank.getY() > 0 && !isObstacle(tank.x, tank.y - 1)) {
                        tank.setY(tank.getY() - 1);
                    }
                    break;
                case EAST:
                    if (tank.getX() < WIDTH - 1 && !isObstacle(tank.x + 1, tank.y)) {
                        tank.setX(tank.getX() + 1);
                    }
                    break;
                case SOUTH:
                    if (tank.getY() < HEIGHT - 1 && !isObstacle(tank.x, tank.y + 1)) {
                        tank.setY(tank.getY() + 1);
                    }
                    break;
                case WEST:
                    if (tank.getX() > 0 && !isObstacle(tank.x - 1, tank.y)) {
                        tank.setX(tank.getX() - 1);
                    }
                    break;
            }
        }

        public void fire(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank == null || isObstacle(tank.x, tank.y)) return;
            switch (tank.direction) {
                case NORTH:
                    if (tank.getY() > 0 && !isObstacle(tank.x, tank.getY() - 1)) {
                        projectiles.add(new Projectile(tankId, tank.getX(), tank.getY() - 1, tank.getDirection()));
                    }
                    break;
                case EAST:
                    if (tank.getX() < WIDTH - 1 && !isObstacle(tank.getX() + 1, tank.getY())) {
                        projectiles.add(new Projectile(tankId, tank.getX() + 1, tank.getY(), tank.getDirection()));
                    }
                    break;
                case SOUTH:
                    if (tank.getY() < HEIGHT - 1 && !isObstacle(tank.x, tank.getY() + 1)) {
                        projectiles.add(new Projectile(tankId, tank.getX(), tank.getY() + 1, tank.getDirection()));
                    }
                    break;
                case WEST:
                    if (tank.getX() > 0 && !isObstacle(tank.getX() - 1, tank.getY())) {
                        projectiles.add(new Projectile(tankId, tank.getX() - 1, tank.getY(), tank.getDirection()));
                    }
                    break;
            }
        }

        public void tick() {
            for (int i = 0; i < projectiles.size(); ) {
                Projectile projectile = projectiles.get(i);
                switch (projectile.direction) {
                    case NORTH:
                        if (projectile.getY() > 0 && !isObstacle(projectile.getX(), projectile.getY() - 1)) {
                            projectile.setY(projectile.getY() - 1);
                        } else {
                            resolveCollision(projectile.getX(), projectile.getY() - 1, projectile);
                            projectiles.remove(i);
                            continue;
                        }
                        break;
                    case EAST:
                        if (projectile.getX() < WIDTH - 1 && !isObstacle(projectile.getX() + 1, projectile.getY())) {
                            projectile.setX(projectile.getX() + 1);
                        } else {
                            resolveCollision(projectile.getX() + 1, projectile.getY(), projectile);
                            projectiles.remove(i);
                            continue;
                        }
                        break;
                    case SOUTH:
                        if (projectile.getY() < HEIGHT - 1 && !isObstacle(projectile.getX(), projectile.getY() + 1)) {
                            projectile.setY(projectile.getY() + 1);
                        } else {
                            resolveCollision(projectile.getX(), projectile.getY() + 1, projectile);
                            projectiles.remove(i);
                            continue;
                        }
                        break;
                    case WEST:
                        if (projectile.getX() > 0 && !isObstacle(projectile.getX() - 1, projectile.getY())) {
                            projectile.setX(projectile.getX() - 1);
                        } else {
                            resolveCollision(projectile.getX() - 1, projectile.getY(), projectile);
                            projectiles.remove(i);
                            continue;
                        }
                        break;
                }
                i++;
            }
            updateWinner();
        }

        private void resolveCollision(int x, int y, Projectile projectile) {
            for (Tank tank : tanks) {
                if (tank.getX() == x && tank.getY() == y && projectile.ownerId != tank.getId()) {
                    tank.setHealth(tank.health - 1);
                    if (!tank.isAlive()) {
                        tanks.remove(tank);
                        return;
                    }
                }
            }
        }

        private void updateWinner() {
            if (tanks.size() == 1) {
                winnerId = tanks.get(0).id;
            }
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
        public int id;
        public int x;
        public int y;
        public int health;
        public Direction direction;

        public Tank(int id, int x, int y, Direction direction) {
            this.id = id;
            this.x = x;
            this.y = y;
            this.health = INITIAL_HEALTH;
            this.direction = direction;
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

        public int getHealth() {
            return health;
        }

        public Direction getDirection() {
            return direction;
        }

        public boolean isAlive() {
            return health > 0;
        }

        public void setX(int x) {
            this.x = x;
        }

        public void setY(int y) {
            this.y = y;
        }

        public void setDirection(Direction direction) {
            this.direction = direction;
        }

        public void setHealth(int health) {
            this.health = health;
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

        public void setX(int x) {
            this.x = x;
        }

        public void setY(int y) {
            this.y = y;
        }
    }

    public static enum Direction {
        NORTH,
        EAST,
        SOUTH,
        WEST;
    }

    public static void main(String[] args) {
        // Main entry point constructs a fresh Arena and exits immediately
        Arena arena = new Arena();
    }
}