import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Main {
    
    public static void main(String[] args) {
        new Arena(); // constructs a fresh Arena, per requirement
    }

    public static class Arena {
        private final int width = 7;
        private final int height = 7;
        private final List<Tank> tanks;
        private final List<Projectile> projectiles;
        private final long seed;
        private int winnerId;

        private final int[][] obstacles = new int[][]{
            {1, 2}, {3, 3}, {0, 5}
        };

        public Arena() {
            this(42L); // using default seed for deterministic resetWithSeed
        }

        public Arena(long seed) {
            this.seed = seed;
            this.tanks = new ArrayList<>();
            this.projectiles = new ArrayList<>();
            reset();
        }

        public void reset() {
            resetWithSeed(this.seed);
        }

        public void resetWithSeed(long seed) {
            this.tanks.clear();
            this.projectiles.clear();
            this.winnerId = -1;
            this.tanks.add(new Tank(1, 1, Direction.EAST, 2));
            this.tanks.add(new Tank(2, 5, Direction.WEST, 2));
        }

        public void turnLeft(int tankId) {
            Tank tank = getTankInternal(tankId);
            if (tank != null) {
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
        }

        public void turnRight(int tankId) {
            Tank tank = getTankInternal(tankId);
            if (tank != null) {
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
        }

        public void moveForward(int tankId) {
            Tank tank = getTankInternal(tankId);
            if (tank != null && !isObstacle(getNextX(tank), getNextY(tank))) {
                tank.setX(getNextX(tank));
                tank.setY(getNextY(tank));
            }
        }

        public void fire(int tankId) {
            Tank tank = getTankInternal(tankId);
            if (tank != null) {
                int nextX = getNextX(tank);
                int nextY = getNextY(tank);
                if (!isObstacle(nextX, nextY)) {
                    projectiles.add(new Projectile(tank.getId(), nextX, nextY, tank.getDirection()));
                }
            }
        }

        public void tick() {
            List<Projectile> newProjectiles = new ArrayList<>();
            for (Projectile proj : projectiles) {
                int nextX = getNextX(proj);
                int nextY = getNextY(proj);
                if (!isValidPosition(nextX, nextY)) {
                    continue; // projectile removed
                }
                if (isObstacle(nextX, nextY)) {
                    continue; // projectile removed
                }
                Tank hitTank = checkTankCollision(nextX, nextY, proj.owner);
                if (hitTank != null) {
                    hitTank.takeDamage();
                    if (!hitTank.isAlive()) {
                        winnerId = 3 - hitTank.id; // sets winner when opponent destroyed
                    }
                    continue; // projectile removed
                }
                proj.setX(nextX);
                proj.setY(nextY);
                newProjectiles.add(proj);
            }
            projectiles.clear();
            projectiles.addAll(newProjectiles);
        }

        public java.util.List<Tank> getTanks() {
            return Collections.unmodifiableList(tanks);
        }

        public Tank getTank(int tankId) {
            for (Tank tank : tanks) {
                if (tank.getId() == tankId) {
                    return tank;
                }
            }
            throw new IllegalArgumentException("Tank ID not found");
        }

        public java.util.List<Projectile> getProjectiles() {
            return Collections.unmodifiableList(projectiles);
        }

        public int getWinnerId() {
            return winnerId;
        }

        public boolean isObstacle(int x, int y) {
            for (int[] obs : obstacles) {
                if (obs[0] == x && obs[1] == y) return true;
            }
            return false;
        }

        private Tank getTankInternal(int tankId) {
            for (Tank tank : tanks) {
                if (tank.getId() == tankId) return tank;
            }
            return null;
        }

        private int getNextX(Movable obj) {
            if (obj instanceof Tank) return getNextX((Tank)obj);
            if (obj instanceof Projectile) return getNextX((Projectile)obj);
            throw new UnsupportedOperationException();
        }

        private int getNextY(Movable obj) {
            if (obj instanceof Tank) return getNextY((Tank)obj);
            if (obj instanceof Projectile) return getNextY((Projectile)obj);
            throw new UnsupportedOperationException();
        }

        private int getNextX(Tank tank) {
            if (!isValidPosition(tank.getX(), tank.getY())) {
                throw new IllegalStateException("Tank in invalid position");
            }
            switch (tank.direction) {
                case WEST:
                    return tank.getX() - 1;
                case EAST:
                    return tank.getX() + 1;
            }
            return tank.getX(); // NORTH or SOUTH
        }

        private int getNextY(Tank tank) {
            if (!isValidPosition(tank.getX(), tank.getY())) {
                throw new IllegalStateException("Tank in invalid position");
            }
            switch (tank.direction) {
                case SOUTH:
                    return tank.getY() - 1;
                case NORTH:
                    return tank.getY() + 1;
            }
            return tank.getY(); // EAST or WEST
        }

        private int getNextX(Projectile proj) {
            if (!isValidPosition(proj.getX(), proj.getY())) {
                throw new IllegalStateException("Projectile in invalid position");
            }
            switch (proj.direction) {
                case WEST:
                    return proj.getX() - 1;
                case EAST:
                    return proj.getX() + 1;
            }
            return proj.getX(); // NORTH or SOUTH
        }

        private int getNextY(Projectile proj) {
            if (!isValidPosition(proj.getX(), proj.getY())) {
                throw new IllegalStateException("Projectile in invalid position");
            }
            switch (proj.direction) {
                case SOUTH:
                    return proj.getY() - 1;
                case NORTH:
                    return proj.getY() + 1;
            }
            return proj.getY(); // EAST or WEST
        }

        private boolean isValidPosition(int x, int y) {
            return x >= 0 && x < width && y >= 0 && y < height;
        }

        private Tank checkTankCollision(int x, int y, int ownerId) {
            for (Tank tank : tanks) {
                if (tank.getId() == ownerId) continue; // skip owner's tank
                if (tank.getX() == x && tank.getY() == y) return tank;
            }
            return null;
        }

    }

    public static enum Direction { NORTH, EAST, SOUTH, WEST }

    private interface Movable {
        int getX();
        int getY();
        Direction getDirection();
        void setX(int x);
        void setY(int y);
    }

    private static abstract class AbstractEntity implements Movable {
        private final Direction[] DIRECTIONS = new Direction[] { Direction.NORTH, Direction.EAST, Direction.SOUTH, Direction.WEST };
        private final int id;
        private int x, y;
        private Direction direction;

        public AbstractEntity(int id, int x, int y, Direction direction) {
            this.id = id;
            this.x = x;
            this.y = y;
            this.direction = direction;
        }

        @Override
        public int getId() { return id; }

        @Override
        public int getX() { return x; }

        @Override
        public int getY() { return y; }

        @Override
        public Direction getDirection() { return direction; }

        @Override
        public void setX(int x) { this.x = x; }

        @Override
        public void setY(int y) { this.y = y; }

    }


    public static class Tank extends AbstractEntity {
        private final Direction[] DIRECTIONS = new Direction[] { Direction.NORTH, Direction.EAST, Direction.SOUTH, Direction.WEST };
        private final Direction initialDirection;
        private final int initialHealth;

        private int health;
        private final int id, startX, startY;

        public Tank(int id, int startX, int startY, Direction initialDirection, int initialHealth) {
            super(id, startX, startY, initialDirection);
            this.health = initialHealth;
            this.initialDirection = initialDirection;
            this.initialHealth = health;
            this.startX = startX;
            this.startY = startY;
            this.id = id;
            this.direction = initialDirection;
            this.health = initialHealth;
        }

        public int getId() { return id; }

        public int getX() { return super.getX(); }

        public int getY() { return super.getY(); }

        public Direction getDirection() { return super.getDirection(); }

        public int getHealth() { return health; }

        public boolean isAlive() { return health > 0; }

        public void setHealth(int health) { this.health = health; }

        public int getStartX() { return startX; }

        public int getStartY() { return startY; }

        public Direction getInitialDirection() { return initialDirection; }

        public int getInitialHealth() { return initialHealth; }

        public void setX(int x) { super.setX(x); }

        public void setY(int y) { super.setY(y); }

        public void setDirection(Direction direction) { this.direction = direction; }

        public void takeDamage() { this.health--; }

    }


    private static abstract class AbstractProjectile extends AbstractEntity {
        private final Direction initialDirection;
        private final Direction[] DIRECTIONS = new Direction[] { Direction.NORTH, Direction.EAST, Direction.SOUTH, Direction.WEST };
        private final Direction[] DIRECTIONS_ARRAY;

        public AbstractProjectile(int ownerId, int startX, int startY, Direction initialDirection) {
            super(ownerId, startX, startY, initialDirection);
            this.initialDirection = initialDirection;
            this.DIRECTIONS_ARRAY = new Direction[] { Direction.NORTH, Direction.EAST, Direction.SOUTH, Direction.WEST };
        }

    }


    public static class Projectile extends AbstractProjectile {
        private final Direction[] DIRECTIONS = new Direction[] { Direction.NORTH, Direction.EAST, Direction.SOUTH, Direction.WEST };
        private final Direction initialDirection;
        private final Direction[] DIRECTIONS_ARRAY;

        public Projectile(int ownerId, int startX, int startY, Direction initialDirection) {
            super(ownerId, startX, startY, initialDirection);
            this.initialDirection = initialDirection;
            this.DIRECTIONS_ARRAY = new Direction[] { Direction.NORTH, Direction.EAST, Direction.SOUTH, Direction.WEST };
        }

        public int getOwnerId() { return super.getId(); }

        public int getX() { return super.getX(); }

        public int getY() { return super.getY(); }

        public Direction getDirection() { return super.getDirection(); }

    }


}