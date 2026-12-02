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
        private final boolean[][] obstacles;

        public Arena() {
            this(42L); // using default seed for deterministic reset
        }

        public Arena(long seed) {
            this.seed = seed;
            this.tanks = new ArrayList<>();
            this.projectiles = new ArrayList<>();
            this.winnerId = -1;
            this.obstacles = new boolean[width][height];
            initializeObstacles();
            reset();
        }

        private void initializeObstacles() {
            setObstacle(1, 2);
            setObstacle(3, 3);
            setObstacle(0, 5);
        }

        private void setObstacle(int x, int y) {
            if (isValidPosition(x, y)) {
                obstacles[x][y] = true;
            }
        }

        public void reset() {
            tanks.clear();
            projectiles.clear();
            winnerId = -1;
            addDefaultTanks();
        }

        public void resetWithSeed(long seed) {
            this.seed = seed;
            reset();
        }

        private void addDefaultTanks() {
            tanks.add(new Tank(1, 1, 1, Direction.EAST, 2));
            tanks.add(new Tank(2, 5, 1, Direction.WEST, 2));
        }

        public void turnLeft(int tankId) {
            Tank tank = findTankById(tankId);
            if (tank != null) {
                tank.turnLeft();
            }
        }

        public void turnRight(int tankId) {
            Tank tank = findTankById(tankId);
            if (tank != null) {
                tank.turnRight();
            }
        }

        public void moveForward(int tankId) {
            Tank tank = findTankById(tankId);
            if (tank != null) {
                int nextX = tank.getX();
                int nextY = tank.getY();

                switch (tank.getDirection()) {
                    case NORTH:
                        nextY -= 1;
                        break;
                    case EAST:
                        nextX += 1;
                        break;
                    case SOUTH:
                        nextY += 1;
                        break;
                    case WEST:
                        nextX -= 1;
                        break;
                }

                if (isValidPosition(nextX, nextY) && !isObstacle(nextX, nextY)) {
                    tank.setX(nextX);
                    tank.setY(nextY);
                }
            }
        }

        public void fire(int tankId) {
            Tank tank = findTankById(tankId);
            if (tank != null) {
                int nextX = tank.getX();
                int nextY = tank.getY();

                switch (tank.getDirection()) {
                    case NORTH:
                        nextY -= 1;
                        break;
                    case EAST:
                        nextX += 1;
                        break;
                    case SOUTH:
                        nextY += 1;
                        break;
                    case WEST:
                        nextX -= 1;
                        break;
                }

                if (isValidPosition(nextX, nextY) && !isObstacle(nextX, nextY)) {
                    projectiles.add(new Projectile(tank.getId(), nextX, nextY, tank.getDirection()));
                }
            }
        }

        public void tick() {
            List<Projectile> newProjectiles = new ArrayList<>(projectiles);
            for (int i = 0; i < newProjectiles.size(); i++) {
                Projectile projectile = newProjectiles.get(i);

                int nextX = projectile.getX();
                int nextY = projectile.getY();

                switch (projectile.getDirection()) {
                    case NORTH:
                        nextY -= 1;
                        break;
                    case EAST:
                        nextX += 1;
                        break;
                    case SOUTH:
                        nextY += 1;
                        break;
                    case WEST:
                        nextX -= 1;
                        break;
                }

                if (!isValidPosition(nextX, nextY) || isObstacle(nextX, nextY)) {
                    projectiles.remove(projectile);
                    continue;
                }

                Tank targetTank = isProjectileCollided(nextX, nextY, projectile.getOwnerId());
                if (targetTank != null) {
                    targetTank.takeDamage();
                    if (!targetTank.isAlive()) {
                        determineWinner(targetTank.getId());
                    }
                    projectiles.remove(projectile);
                    continue;
                }

                projectile.setX(nextX);
                projectile.setY(nextY);
            }
        }

        private Tank findTankById(int tankId) {
            for (Tank tank : tanks) {
                if (tank.getId() == tankId) {
                    return tank;
                }
            }
            return null;
        }

        private Tank isProjectileCollided(int x, int y, int ownerId) {
            for (Tank tank : tanks) {
                if (tank.getId() != ownerId && tank.getX() == x && tank.getY() == y) {
                    return tank;
                }
            }
            return null;
        }

        private void determineWinner(int destroyedTankId) {
            if (destroyedTankId == 1) {
                winnerId = 2;
            } else if (destroyedTankId == 2) {
                winnerId = 1;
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
            throw new IllegalArgumentException("Tank ID not found");
        }

        public List<Projectile> getProjectiles() {
            return Collections.unmodifiableList(projectiles);
        }

        public int getWinnerId() {
            return winnerId;
        }

        public boolean isObstacle(int x, int y) {
            if (!isValidPosition(x, y)) {
                return true;
            }
            return obstacles[x][y];
        }

        private boolean isValidPosition(int x, int y) {
            return x >= 0 && y >= 0 && x < width && y < height;
        }
    }

    public static enum Direction {
        NORTH, EAST, SOUTH, WEST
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

        public void setX(int x) {
            this.x = x;
        }

        public void setY(int y) {
            this.y = y;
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

        public void turnLeft() {
            switch (direction) {
                case NORTH:
                    direction = Direction.WEST;
                    break;
                case EAST:
                    direction = Direction.NORTH;
                    break;
                case SOUTH:
                    direction = Direction.EAST;
                    break;
                case WEST:
                    direction = Direction.SOUTH;
                    break;
            }
        }

        public void turnRight() {
            switch (direction) {
                case NORTH:
                    direction = Direction.EAST;
                    break;
                case EAST:
                    direction = Direction.SOUTH;
                    break;
                case SOUTH:
                    direction = Direction.WEST;
                    break;
                case WEST:
                    direction = Direction.NORTH;
                    break;
            }
        }

        public void takeDamage() {
            if (health > 0) {
                health -= 1;
            }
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

        public void setX(int x) {
            this.x = x;
        }

        public void setY(int y) {
            this.y = y;
        }

        public Direction getDirection() {
            return direction;
        }
    }
}