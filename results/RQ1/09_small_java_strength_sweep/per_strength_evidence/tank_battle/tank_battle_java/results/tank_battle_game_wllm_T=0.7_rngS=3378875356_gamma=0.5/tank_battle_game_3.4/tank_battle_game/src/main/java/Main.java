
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
            tanks = new ArrayList<>(2);
            projectiles = new ArrayList<>();
            winnerId = -1;
            reset();
        }

        public void reset() {
            tanks.clear();
            projectiles.clear();
            winnerId = -1;

            tanks.add(new Tank(1, 1, 0, Direction.EAST));
            tanks.add(new Tank(2, 5, 0, Direction.WEST));
        }

        public void resetWithSeed(long seed) {
            // For now, seed does not influence anything, it's just stored for reproducibility
            reset();
        }

        public void turnLeft(int tankId) {
            Tank tank = getTank(tankId);
            if (tank != null) {
                Direction currentDirection = tank.getDirection();
                switch (currentDirection) {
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
            Tank tank = getTank(tankId);
            if (tank != null) {
                Direction currentDirection = tank.getDirection();
                switch (currentDirection) {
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
            Tank tank = getTank(tankId);
            if (tank == null || !canMove(tank)) {
                return;
            }
            switch (tank.getDirection()) {
                case NORTH:
                    tank.setY(tank.getY() - 1);
                    break;
                case EAST:
                    tank.setX(tank.getX() + 1);
                    break;
                case SOUTH:
                    tank.setY(tank.getY() + 1);
                    break;
                case WEST:
                    tank.setX(tank.getX() - 1);
                    break;
            }
        }

        private boolean canMove(Tank tank) {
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
            return isValidCell(newX, newY);
        }

        private boolean isValidCell(int x, int y) {
            return x >= 0 && x < ARENA_WIDTH && y >= 0 && y < ARENA_HEIGHT && !isObstacle(x, y);
        }

        private boolean isObstacle(int x, int y) {
            for (int[] obstacle : OBSTACLES) {
                if (obstacle[0] == x && obstacle[1] == y) {
                    return true;
                }
            }
            return false;
        }

        public void fire(int tankId) {
            Tank tank = getTank(tankId);
            if (tank == null) {
                return;
            }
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
            if (isValidCell(newX, newY)) {
                projectiles.add(new Projectile(tankId, newX, newY, tank.getDirection()));
            }
        }

        public void tick() {
            List<Projectile> toRemove = new ArrayList<>();
            for (Projectile projectile : projectiles) {
                if (!moveProjectile(projectile, toRemove)) {
                    applyCollision(projectile, toRemove);
                }
            }
            projectiles.removeAll(toRemove);

            if (tanks.size() == 1) {
                winnerId = tanks.get(0).getId();
            }
        }

        private boolean moveProjectile(Projectile projectile, List<Projectile> toRemove) {
            switch (projectile.getDirection()) {
                case NORTH:
                    if (isValidCell(projectile.getX(), projectile.getY() - 1)) {
                        projectile.setY(projectile.getY() - 1);
                        return true;
                    }
                    break;
                case EAST:
                    if (isValidCell(projectile.getX() + 1, projectile.getY())) {
                        projectile.setX(projectile.getX() + 1);
                        return true;
                    }
                    break;
                case SOUTH:
                    if (isValidCell(projectile.getX(), projectile.getY() + 1)) {
                        projectile.setY(projectile.getY() + 1);
                        return true;
                    }
                    break;
                case WEST:
                    if (isValidCell(projectile.getX() - 1, projectile.getY())) {
                        projectile.setX(projectile.getX() - 1);
                        return true;
                    }
                    break;
            }
            toRemove.add(projectile); // Out of bounds or obstacle
            return false;
        }

        private void applyCollision(Projectile projectile, List<Projectile> toRemove) {
            for (Tank tank : tanks) {
                if (tank.getX() == projectile.getX() && tank.getY() == projectile.getY()) {
                    tank.setHealth(tank.getHealth() - 1);
                    if (tank.getHealth() <= 0) {
                        tanks.remove(tank);
                    }
                    toRemove.add(projectile);
                    return;
                }
            }
            // If not collided with a tank, it's an obstacle
            toRemove.add(projectile);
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
            return null; // This should never happen in default fixture
        }

        public List<Projectile> getProjectiles() {
            return Collections.unmodifiableList(projectiles);
        }

        public int getWinnerId() {
            return winnerId;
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
            this.health = 2; // Fixed health for now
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

        private void setX(int x) {
            this.x = x;
        }

        private void setY(int y) {
            this.y = y;
        }

        private void setDirection(Direction direction) {
            this.direction = direction;
        }

        private void setHealth(int health) {
            this.health = health;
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

        private void setX(int x) {
            this.x = x;
        }

        private void setY(int y) {
            this.y = y;
        }
    }

    public static enum Direction {
        NORTH,
        EAST,
        SOUTH,
        WEST;
    }
}