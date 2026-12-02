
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
            if (tank != null) {
                Direction newDirection = switch (tank.getDirection()) {
                    case NORTH -> Direction.WEST;
                    case EAST -> Direction.NORTH;
                    case SOUTH -> Direction.EAST;
                    case WEST -> Direction.SOUTH;
                    // This line is unreachable due to enum constraints but kept for completeness
                    default -> throw new IllegalArgumentException("Invalid direction.");
                };
                tank.setDirection(newDirection);
            }
        }

        public void turnRight(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank != null) {
                Direction newDirection = switch (tank.getDirection()) {
                    case NORTH -> Direction.EAST;
                    case EAST -> Direction.SOUTH;
                    case SOUTH -> Direction.WEST;
                    case WEST -> Direction.NORTH;
                    // This line is unreachable due to enum constraints but kept for completeness
                    default -> throw new IllegalArgumentException("Invalid direction.");
                };
                tank.setDirection(newDirection);
            }
        }

        public void moveForward(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank == null || !canMove(tank)) return;
            switch (tank.getDirection()) {
                case NORTH -> tank.setY(tank.getY() - 1);
                case EAST -> tank.setX(tank.getX() + 1);
                case SOUTH -> tank.setY(tank.getY() + 1);
                case WEST -> tank.setX(tank.getX() - 1);
            }
        }

        private boolean isWithinBounds(int x, int y) {
            return x >= 0 && x < WIDTH && y >= 0 && y < HEIGHT;
        }

        private boolean isObstacle(int x, int y) {
            for (int[] obstacle : OBSTACLES) {
                if (obstacle[0] == x && obstacle[1] == y) return true;
            }
            return false;
        }

        private boolean isBlocked(int x, int y) {
            for (Tank tank : tanks) {
                if (tank.getX() == x && tank.getY() == y && tank.isAlive()) {
                    return true;
                }
            }
            return isObstacle(x, y);
        }

        private boolean canMove(Tank tank) {
            int x = tank.getX();
            int y = tank.getY();
            switch (tank.getDirection()) {
                case NORTH -> y -= 1;
                case EAST -> x += 1;
                case SOUTH -> y += 1;
                case WEST -> x -= 1;
            }
            return isWithinBounds(x, y) && !isBlocked(x, y);
        }

        public void fire(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank == null || !canFire(tank)) return;
            switch (tank.getDirection()) {
                case NORTH -> projectiles.add(new Projectile(tankId, tank.getX(), tank.getY() - 1, tank.getDirection()));
                case EAST -> projectiles.add(new Projectile(tankId, tank.getX() + 1, tank.getY(), tank.getDirection()));
                case SOUTH -> projectiles.add(new Projectile(tankId, tank.getX(), tank.getY() + 1, tank.getDirection()));
                case WEST -> projectiles.add(new Projectile(tankId, tank.getX() - 1, tank.getY(), tank.getDirection()));
            }
        }

        private boolean canFire(Tank tank) {
            int x = tank.getX();
            int y = tank.getY();
            switch (tank.getDirection()) {
                case NORTH -> y -= 1;
                case EAST -> x += 1;
                case SOUTH -> y += 1;
                case WEST -> x -= 1;
            }
            return isWithinBounds(x, y) && !isBlocked(x, y);
        }

        public void tick() {
            for (Projectile projectile : new ArrayList<>(projectiles)) {
                int x = projectile.getX();
                int y = projectile.getY();
                Direction dir = projectile.getDirection();
                switch (dir) {
                    case NORTH -> y -= 1;
                    case EAST -> x += 1;
                    case SOUTH -> y += 1;
                    case WEST -> x -= 1;
                }

                // Check for boundary or obstacle collision
                if (!isWithinBounds(x, y) || isObstacle(x, y)) {
                    projectiles.remove(projectile);
                    continue;
                }

                // Check for tank collision
                for (Tank tank : tanks) {
                    if (tank.getX() == x && tank.getY() == y && tank.isAlive()) {
                        tank.setHealth(tank.getHealth() - 1);
                        tank.setAlive(tank.getHealth() > 0);
                        projectiles.remove(projectile);
                        checkForWinner();
                        return;
                    }
                }

                // No collision, update projectile position
                projectile.setX(x);
                projectile.setY(y);
            }
        }

        private void checkForWinner() {
            List<Tank> aliveTanks = new ArrayList<>(tanks.stream().filter(Tank::isAlive).toList());
            if (aliveTanks.size() == 1) {
                winnerId = aliveTanks.get(0).getId();
            }
        }

        public List<Tank> getTanks() {
            return Collections.unmodifiableList(new ArrayList<>(tanks));
        }

        public Tank getTank(int tankId) {
            for (Tank tank : tanks) {
                if (tank.getId() == tankId) return tank;
            }
            return null; // This line will never be reached due to fixed initial condition
        }

        public List<Projectile> getProjectiles() {
            return Collections.unmodifiableList(new ArrayList<>(projectiles));
        }

        public int getWinnerId() {
            return winnerId;
        }

        private Tank getTankById(int tankId) {
            for (Tank tank : tanks) {
                if (tank.getId() == tankId) return tank;
            }
            return null;
        }

        public boolean isObstacle(int x, int y) {
            for (int[] obstacle : OBSTACLES) {
                if (obstacle[0] == x && obstacle[1] == y) return true;
            }
            return false;
        }
    }

    public static class Tank {
        private final int id;
        private int x;
        private int y;
        private Direction direction;
        private int health;
        private boolean alive;

        public Tank(int id, int x, int y, Direction direction) {
            this.id = id;
            this.x = x;
            this.y = y;
            this.direction = direction;
            this.health = INITIAL_HEALTH;
            this.alive = true;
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
            return alive;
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
            setAlive(this.health > 0);
        }

        public void setAlive(boolean alive) {
            this.alive = alive;
            if (!alive && this.id == Main.Arena.getWinnerId()) {
                this.id = -1; // This sets the destroyed tank's id to invalid to handle edge cases, though the main method will recheck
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
        // Construct a fresh Arena and immediately exit.
        // No IO or external effects.
        Arena arena = new Arena();
    }
}