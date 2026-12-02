import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Main {
    
    public static void main(String[] args) {
        new Arena(); // constructs a fresh Arena, per requirement
    }

    public static class Arena {
        private static final int WIDTH = 7;
        private static final int HEIGHT = 7;
        private static final int DEFAULT_TANK_HEALTH = 2;
        private static final int PROJECTILE_DAMAGE = 1;
        
        private List<Tank> tanks;
        private List<Projectile> projectiles;
        private int winnerId;
        private long seed; // Seed for reproducibility, not used for randomization in this design

        private boolean[][] obstacleMap;

        public Arena() {
            reset();
        }

        public void reset() {
            resetWithSeed(0L); // By default, use 0 as the seed
        }

        public void resetWithSeed(long seed) {
            this.seed = seed;
            this.winnerId = -1;
            this.tanks = new ArrayList<>();
            this.projectiles = new ArrayList<>();
            this.obstacleMap = new boolean[HEIGHT][WIDTH];

            // Initialize obstacles
            setObstacle(1, 2);
            setObstacle(3, 3);
            setObstacle(0, 5);

            // Initialize tanks
            tanks.add(new Tank(1, 1, 0, Direction.EAST));
            tanks.add(new Tank(2, 5, 0, Direction.WEST));
        }

        private void setObstacle(int x, int y) {
            obstacleMap[y][x] = true;
        }

        public void turnLeft(int tankId) {
            Tank tank = getTankOrNull(tankId);
            if (tank != null) {
                tank.setDirection(Direction.values()[(tank.getDirection().ordinal() + 3) % 4]);
            }
        }

        public void turnRight(int tankId) {
            Tank tank = getTankOrNull(tankId);
            if (tank != null) {
                tank.setDirection(Direction.values()[(tank.getDirection().ordinal() + 1) % 4]);
            }
        }

        public void moveForward(int tankId) {
            Tank tank = getTankOrNull(tankId);
            if (tank != null) {
                int nextX = getNextCoordinate(tank.getX(), tank.getY(), tank.getDirection());
                int nextY = getNextCoordinate(tank.getY(), tank.getX(), tank.getDirection());

                if (isValidMove(nextX, nextY)) {
                    tank.setX(nextX);
                    tank.setY(nextY);
                }
            }
        }

        private int getNextCoordinate(int current, int adjacent, Direction direction) {
            switch (direction) {
                case NORTH:
                    return current - 1;
                case SOUTH:
                    return current + 1;
                case EAST:
                    return current + 1;
                case WEST:
                    return current - 1;
            }
            return current; // unreachable
        }

        private boolean isValidMove(int x, int y) {
            return x >= 0 && x < WIDTH && y >= 0 && y < HEIGHT && !isObstacle(x, y);
        }

        public void fire(int tankId) {
            Tank tank = getTankOrNull(tankId);
            if (tank != null) {
                int projectileX = getNextCoordinate(tank.getX(), tank.getY(), tank.getDirection());
                int projectileY = getNextCoordinate(tank.getY(), tank.getX(), tank.getDirection());

                if (isValidMove(projectileX, projectileY)) {
                    projectiles.add(new Projectile(tank.getId(), projectileX, projectileY, tank.getDirection()));
                }
            }
        }

        public void tick() {
            List<Projectile> newProjectiles = new ArrayList<>();

            for (Projectile projectile : projectiles) {
                int nextX = getNextCoordinate(projectile.getX(), projectile.getY(), projectile.getDirection());
                int nextY = getNextCoordinate(projectile.getY(), projectile.getX(), projectile.getDirection());

                if (isValidMove(nextX, nextY)) {
                    if (collideTank(projectile, nextX, nextY)) {
                        continue;
                    }
                    projectile.setX(nextX);
                    projectile.setY(nextY);
                    newProjectiles.add(projectile);
                }
            }

            projectiles = newProjectiles;
            determineWinner();
        }

        private boolean collideTank(Projectile projectile, int nextX, int nextY) {
            for (Tank tank : tanks) {
                if (tank.getX() == nextX && tank.getY() == nextY && tank.isAlive()) {
                    tank.takeDamage(PROJECTILE_DAMAGE);
                    if (!tank.isAlive()) {
                        determineWinner();
                    }
                    return true;
                }
            }
            return false;
        }

        private void determineWinner() {
            List<Tank> aliveTanks = tanks.stream().filter(Tank::isAlive).toList();
            if (aliveTanks.size() == 1) {
                winnerId = aliveTanks.get(0).getId();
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

        private Tank getTankOrNull(int tankId) {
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
            return x >= 0 && x < WIDTH && y >= 0 && y < HEIGHT && obstacleMap[y][x];
        }
    }

    public static class Tank {
        private final int id;
        private int x;
        private int y;
        private Direction direction;
        private int health;

        public Tank(int id, int startX, int startY, Direction startDirection) {
            this.id = id;
            this.x = startX;
            this.y = startY;
            this.direction = startDirection;
            this.health = DEFAULT_TANK_HEALTH;
        }

        public int getId() {
            return id;
        }

        public int getX() {
            return x;
        }

        public void setX(int x) {
            this.x = x;
        }

        public int getY() {
            return y;
        }

        public void setY(int y) {
            this.y = y;
        }

        public Direction getDirection() {
            return direction;
        }

        public void setDirection(Direction direction) {
            this.direction = direction;
        }

        public int getHealth() {
            return health;
        }

        public void takeDamage(int damage) {
            this.health -= damage;
            if (this.health < 0) {
                this.health = 0;
            }
        }

        public boolean isAlive() {
            return health > 0;
        }
    }

    public static class Projectile {
        private final int ownerId;
        private int x;
        private int y;
        private Direction direction;

        public Projectile(int ownerId, int startX, int startY, Direction startDirection) {
            this.ownerId = ownerId;
            this.x = startX;
            this.y = startY;
            this.direction = startDirection;
        }

        public int getOwnerId() {
            return ownerId;
        }

        public int getX() {
            return x;
        }

        public void setX(int x) {
            this.x = x;
        }

        public int getY() {
            return y;
        }

        public void setY(int y) {
            this.y = y;
        }

        public Direction getDirection() {
            return direction;
        }
    }

    public static enum Direction {
        NORTH, EAST, SOUTH, WEST
    }
}