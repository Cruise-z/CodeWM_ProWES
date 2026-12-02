import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Entry point; constructs a fresh Arena and returns immediately without I/O or external effects.
        new Arena();
    }

    public static class Arena {
        private static final int ARENA_WIDTH = 7;
        private static final int ARENA_HEIGHT = 7;
        private static final int[][] OBSTACLE_MAP = {
            {1, 2},
            {3, 3},
            {0, 5}
        };
        
        private List<Tank> tanks;
        private List<Projectile> projectiles;
        private int winnerId;

        public Arena() {
            reset();
        }

        public void reset() {
            resetWithSeed(42); // Use a default seed for reproducibility.
        }

        public void resetWithSeed(long seed) {
            tanks = new ArrayList<>();
            tanks.add(new Tank(1, 1, Direction.EAST, 2));
            tanks.add(new Tank(2, 5, Direction.WEST, 2));
            projectiles = new ArrayList<>();
            winnerId = -1;
        }

        public void turnLeft(int tankId) {
            for (Tank tank : tanks) {
                if (tank.getId() == tankId) {
                    Direction current = tank.getDirection();
                    tank.setDirection(Direction.values()[(current.ordinal() + 3) % 4]); // Rotate left.
                    break;
                }
            }
        }

        public void turnRight(int tankId) {
            for (Tank tank : tanks) {
                if (tank.getId() == tankId) {
                    Direction current = tank.getDirection();
                    tank.setDirection(Direction.values()[(current.ordinal() + 1) % 4]); // Rotate right.
                    break;
                }
            }
        }

        public void moveForward(int tankId) {
            for (Tank tank : tanks) {
                if (tank.getId() == tankId && canMove(tank)) {
                    int[] nextPosition = getNextPosition(tank);
                    tank.setX(nextPosition[0]);
                    tank.setY(nextPosition[1]);
                    break;
                }
            }
        }

        private boolean canMove(Tank tank) {
            int[] nextPosition = getNextPosition(tank);
            int x = nextPosition[0];
            int y = nextPosition[1];
            return isWithinBounds(x, y) && !isObstacle(x, y);
        }

        private int[] getNextPosition(Tank tank) {
            int[] position = {tank.getX(), tank.getY()};
            switch (tank.getDirection()) {
                case NORTH:
                    position[1]--;
                    break;
                case EAST:
                    position[0]++;
                    break;
                case SOUTH:
                    position[1]++;
                    break;
                case WEST:
                    position[0]--;
                    break;
            }
            return position;
        }

        private boolean isWithinBounds(int x, int y) {
            return x >= 0 && x < ARENA_WIDTH && y >= 0 && y < ARENA_HEIGHT;
        }

        public void fire(int tankId) {
            for (Tank tank : tanks) {
                if (tank.getId() == tankId && canFire(tank)) {
                    int[] nextPosition = getNextPosition(tank);
                    projectiles.add(new Projectile(tank.getId(), nextPosition[0], nextPosition[1], tank.getDirection()));
                }
            }
        }

        private boolean canFire(Tank tank) {
            int[] nextPosition = getNextPosition(tank);
            int x = nextPosition[0];
            int y = nextPosition[1];
            return isWithinBounds(x, y) && !isObstacle(x, y);
        }

        public void tick() {
            List<Projectile> newProjectiles = new ArrayList<>();
            for (Projectile projectile : projectiles) {
                if (advanceProjectile(projectile) && applyCollisionDamage(projectile)) {
                    newProjectiles.add(projectile);
                }
            }
            projectiles = newProjectiles;
            checkWinner();
        }

        private boolean advanceProjectile(Projectile projectile) {
            int[] nextPosition = getNextPosition(projectile);
            int x = nextPosition[0];
            int y = nextPosition[1];
            projectile.setX(x);
            projectile.setY(y);
            return isWithinBounds(x, y) && !isObstacle(x, y);
        }

        private boolean applyCollisionDamage(Projectile projectile) {
            for (Tank tank : tanks) {
                if (projectile.getX() == tank.getX() && projectile.getY() == tank.getY() && tank.isAlive()) {
                    tank.setHealth(tank.getHealth() - 1);
                    return false; // Remove projectile.
                }
            }
            return true; // Keep projectile.
        }

        private int[] getNextPosition(Projectile projectile) {
            int[] position = {projectile.getX(), projectile.getY()};
            switch (projectile.getDirection()) {
                case NORTH:
                    position[1]--;
                    break;
                case EAST:
                    position[0]++;
                    break;
                case SOUTH:
                    position[1]++;
                    break;
                case WEST:
                    position[0]--;
                    break;
            }
            return position;
        }

        private boolean isObstacle(int x, int y) {
            for (int[] obstacle : OBSTACLE_MAP) {
                if (x == obstacle[0] && y == obstacle[1]) {
                    return true;
                }
            }
            return false;
        }

        private void checkWinner() {
            int aliveTanks = 0;
            for (Tank tank : tanks) {
                if (tank.isAlive()) {
                    winnerId = tank.getId();
                    aliveTanks++;
                }
                if (aliveTanks > 1) {
                    winnerId = -1;
                    return;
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
            throw new IllegalArgumentException("Tank ID not found");
        }

        public List<Projectile> getProjectiles() {
            return Collections.unmodifiableList(projectiles);
        }

        public int getWinnerId() {
            return winnerId;
        }

        public boolean isObstacle(int x, int y) {
            for (int[] obstacle : OBSTACLE_MAP) {
                if (x == obstacle[0] && y == obstacle[1]) {
                    return true;
                }
            }
            return false;
        }

    }

    public static class Tank {
        private int id;
        private int x;
        private int y;
        private Direction direction;
        private int health;
        private boolean alive;

        public Tank(int id, int x, int y, Direction direction, int health) {
            this.id = id;
            this.x = x;
            this.y = y;
            this.direction = direction;
            this.health = health;
            this.alive = health > 0;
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

        public void setHealth(int health) {
            this.health = health;
            this.alive = health > 0;
        }

        public boolean isAlive() {
            return alive;
        }

    }

    public static class Projectile {
        private int ownerId;
        private int x;
        private int y;
        private Direction direction;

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
        NORTH, EAST, SOUTH, WEST;
    }

}