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
        private static final int DEFAULT_HEALTH = 2;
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
            tanks.add(new Tank(1, 1, 1, Direction.EAST, DEFAULT_HEALTH));
            tanks.add(new Tank(2, 5, 1, Direction.WEST, DEFAULT_HEALTH));
        }

        public void resetWithSeed(long seed) {
            // For this task, seed is unused, and we just reset normally
            reset();
        }

        public void turnLeft(int tankId) {
            Tank tank = getTankInternal(tankId);
            if (tank != null) {
                switch (tank.direction) {
                    case NORTH:
                        tank.setDirection(Direction.WEST);
                        break;
                    case WEST:
                        tank.setDirection(Direction.SOUTH);
                        break;
                    case SOUTH:
                        tank.setDirection(Direction.EAST);
                        break;
                    case EAST:
                        tank.setDirection(Direction.NORTH);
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
                    case WEST:
                        tank.setDirection(Direction.NORTH);
                        break;
                    case SOUTH:
                        tank.setDirection(Direction.WEST);
                        break;
                    case EAST:
                        tank.setDirection(Direction.SOUTH);
                        break;
                }
            }
        }

        public void moveForward(int tankId) {
            Tank tank = getTankInternal(tankId);
            if (tank != null && !isObstacleOrBoundary(tank.nextX(), tank.nextY())) {
                tank.setPosition(tank.nextX(), tank.nextY());
            }
        }

        public void fire(int tankId) {
            Tank tank = getTankInternal(tankId);
            if (tank != null) {
                int nextX = getNextCoordinate(tank.getX(), tank.direction, 1);
                int nextY = getNextCoordinate(tank.getY(), tank.direction, 1);
                if (!isObstacleOrBoundary(nextX, nextY)) {
                    projectiles.add(new Projectile(tank.getId(), nextX, nextY, tank.getDirection()));
                }
            }
        }

        public void tick() {
            List<Projectile> collidedProjectiles = new ArrayList<>();
            for (Projectile projectile : projectiles) {
                int nextX = getNextCoordinate(projectile.getX(), projectile.getDirection(), 1);
                int nextY = getNextCoordinate(projectile.getY(), projectile.getDirection(), 1);
                if (nextX < 0 || nextX >= WIDTH || nextY < 0 || nextY >= HEIGHT || isObstacleOrBoundary(nextX, nextY)) {
                    collidedProjectiles.add(projectile); // Remove obstacle-boundary hits
                } else {
                    projectile.setPosition(nextX, nextY);
                    for (Tank tank : tanks) {
                        if (projectile.isCollidedWithTank(tank)) {
                            tank.takeDamage(PROJECTILE_DAMAGE);
                            if (!tank.isAlive()) {
                                int opponentId = (tank.getId() % 2) + 1;
                                getTankInternal(opponentId).setAsWinner();
                            }
                            collidedProjectiles.add(projectile); // Remove hit projectiles
                            break;
                        }
                    }
                }
            }
            projectiles.removeAll(collidedProjectiles);
            updateWinState();
        }

        private void updateWinState() {
            if (winnerId == -1 && tanks.size() == 1) {
                winnerId = tanks.get(0).getId();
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
            return null; // According to task doc, never null in default fixture
        }

        public List<Projectile> getProjectiles() {
            return Collections.unmodifiableList(projectiles);
        }

        public int getWinnerId() {
            return winnerId;
        }

        public boolean isObstacle(int x, int y) {
            return obstacles.contains(new int[]{x, y});
        }

        private boolean isObstacleOrBoundary(int x, int y) {
            return x < 0 || y < 0 || x >= WIDTH || y >= HEIGHT || isObstacle(x, y);
        }

        private int getNextCoordinate(int current, Direction direction, int offset) {
            switch (direction) {
                case NORTH:
                    return current - offset;
                case SOUTH:
                    return current + offset;
                case WEST:
                    return current - offset;
                case EAST:
                    return current + offset;
            }
            return current;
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
        private boolean isDestroyed;

        public Tank(int id, int startX, int startY, Direction startDirection, int startHealth) {
            this.id = id;
            this.x = startX;
            this.y = startY;
            this.direction = startDirection;
            this.health = startHealth;
            this.isDestroyed = false;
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

        public int nextX() {
            return getNextCoordinate(getX(), getDirection(), 1);
        }

        public int nextY() {
            return getNextCoordinate(getY(), getDirection(), 1);
        }

        private int getNextCoordinate(int current, Direction direction, int offset) {
            switch (direction) {
                case NORTH:
                    return current - offset;
                case SOUTH:
                    return current + offset;
                case WEST:
                    return current - offset;
                case EAST:
                    return current + offset;
            }
            return current;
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

        public void setPosition(int newX, int newY) {
            this.x = newX;
            this.y = newY;
        }

        public void takeDamage(int amount) {
            this.health -= amount;
            if (health <= 0) {
                destroy();
            }
        }

        public void setAsWinner() {
            this.winner = true;
        }

        public boolean isAlive() {
            return !isDestroyed;
        }

        private void destroy() {
            this.health = 0;
            this.isDestroyed = true;
            // Remove from arena's tanks
            Main.Arena arena = new Main.Arena();
            arena.getTanks().remove(this); // Simplification, typically managed by the containing arena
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

        public int getY() {
            return y;
        }

        public Direction getDirection() {
            return direction;
        }

        public void setPosition(int newX, int newY) {
            this.x = newX;
            this.y = newY;
        }

        public boolean isCollidedWithTank(Main.Tank tank) {
            return this.x == tank.getX() && this.y == tank.getY();
        }
    }

    public static enum Direction {
        NORTH, 
        EAST, 
        SOUTH, 
        WEST
    }
}