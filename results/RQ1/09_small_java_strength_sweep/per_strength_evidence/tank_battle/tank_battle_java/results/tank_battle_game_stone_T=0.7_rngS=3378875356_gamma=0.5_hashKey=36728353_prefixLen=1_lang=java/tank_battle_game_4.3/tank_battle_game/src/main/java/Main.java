import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Main {
    
    public static void main(String[] args) {
        new Arena(); // constructs a fresh Arena instance
    }

    public static class Arena {
        private static final int WIDTH = 7;
        private static final int HEIGHT = 7;
        private static final int DEFAULT_TANK_HEALTH = 2;
        private static final int PROJECTILE_DAMAGE = 1;

        private final List<Tank> tanks;
        private final List<Projectile> projectiles;
        private final List<int[]> obstacles;
        private int winnerId;

        public Arena() {
            tanks = new ArrayList<>();
            projectiles = new ArrayList<>();
            obstacles = List.of(
                new int[]{1, 2}, 
                new int[]{3, 3}, 
                new int[]{0, 5}
            );
            reset();
        }

        public void reset() {
            tanks.clear();
            projectiles.clear();
            winnerId = -1;
            tanks.add(new Tank(1, 1, 1, Direction.EAST, DEFAULT_TANK_HEALTH));
            tanks.add(new Tank(2, 5, 1, Direction.WEST, DEFAULT_TANK_HEALTH));
        }

        public void resetWithSeed(long seed) {
            reset();
            // For this task, seed is not used as there is no randomization
        }

        public void turnLeft(int tankId) {
            Tank tank = getTankInternal(tankId);
            if (tank != null) {
                Direction newDir = rotateLeft(tank.getDirection());
                tank.setDirection(newDir);
            }
        }

        public void turnRight(int tankId) {
            Tank tank = getTankInternal(tankId);
            if (tank != null) {
                Direction newDir = rotateRight(tank.getDirection());
                tank.setDirection(newDir);
            }
        }

        public void moveForward(int tankId) {
            Tank tank = getTankInternal(tankId);
            if (tank != null) {
                int nextX = getNextCoordinate(tank.getX(), tank.getY(), tank.getDirection())[0];
                int nextY = getNextCoordinate(tank.getX(), tank.getY(), tank.getDirection())[1];

                if (isValidMove(nextX, nextY)) {
                    tank.setX(nextX);
                    tank.setY(nextY);
                }
            }
        }

        public void fire(int tankId) {
            Tank tank = getTankInternal(tankId);
            if (tank != null) {
                int nextX = getNextCoordinate(tank.getX(), tank.getY(), tank.getDirection())[0];
                int nextY = getNextCoordinate(tank.getX(), tank.getY(), tank.getDirection())[1];

                if (isValidMove(nextX, nextY)) {
                    projectiles.add(new Projectile(tank.getId(), nextX, nextY, tank.getDirection()));
                }
            }
        }

        public void tick() {
            List<Projectile> newProjectiles = new ArrayList<>();
            for (Projectile proj : projectiles) {
                int nextX = getNextCoordinate(proj.getX(), proj.getY(), proj.getDirection())[0];
                int nextY = getNextCoordinate(proj.getX(), proj.getY(), proj.getDirection())[1];

                if (isValidMove(nextX, nextY)) {
                    if (handleCollision(proj, nextX, nextY)) {
                        continue;
                    }
                    proj.setX(nextX);
                    proj.setY(nextY);
                    newProjectiles.add(proj);
                }
            }
            projectiles.clear();
            projectiles.addAll(newProjectiles);
            determineWinner();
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
            for (int[] obs : obstacles) {
                if (obs[0] == x && obs[1] == y) {
                    return true;
                }
            }
            return false;
        }

        private boolean isValidMove(int x, int y) {
            return x >= 0 && x < WIDTH && y >= 0 && y < HEIGHT && !isObstacle(x, y);
        }

        private Direction rotateLeft(Direction dir) {
            switch (dir) {
                case NORTH: return Direction.WEST;
                case WEST: return Direction.SOUTH;
                case SOUTH: return Direction.EAST;
                case EAST: return Direction.NORTH;
            }
            return dir;
        }

        private Direction rotateRight(Direction dir) {
            switch (dir) {
                case NORTH: return Direction.EAST;
                case EAST: return Direction.SOUTH;
                case SOUTH: return Direction.WEST;
                case WEST: return Direction.NORTH;
            }
            return dir;
        }

        private int[] getNextCoordinate(int x, int y, Direction dir) {
            switch (dir) {
                case NORTH: return new int[]{x, y - 1};
                case SOUTH: return new int[]{x, y + 1};
                case WEST: return new int[]{x - 1, y};
                case EAST: return new int[]{x + 1, y};
            }
            return new int[]{x, y};
        }

        private boolean handleCollision(Projectile proj, int nextX, int nextY) {
            for (Tank tank : tanks) {
                if (tank.getX() == nextX && tank.getY() == nextY) {
                    tank.takeDamage(PROJECTILE_DAMAGE);
                    if (!tank.isAlive()) {
                        winnerId = proj.getOwnerId();
                    }
                    return true;
                }
            }
            return false;
        }

        private void determineWinner() {
            if (tanks.stream().filter(Tank::isAlive).count() == 1) {
                for (Tank tank : tanks) {
                    if (tank.isAlive()) {
                        winnerId = tank.getId();
                    }
                }
            }
        }

        private Tank getTankInternal(int tankId) {
            for (Tank tank : tanks) {
                if (tank.getId() == tankId) {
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

        public boolean isAlive() {
            return health > 0;
        }

        public void takeDamage(int damage) {
            health -= damage;
            if (health < 0) {
                health = 0;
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