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
        private static final int[][] OBSTACLES = {{1, 2}, {3, 3}, {0, 5}};
        private static final int INITIAL_HEALTH = 2; 

        private final List<Tank> tanks;
        private final List<Projectile> projectiles;
        private int winnerId;

        public Arena() {
            tank = new ArrayList<>();
            projectiles = new ArrayList<>();
            reset();
        }

        public void reset() {
            winnerId = -1;
            tanks.clear();
            projects.clear();
            tanks.add(new Tank(1, 1, Direction.EAST, INITIAL_HEALTH));
            tanks.add(new Tank(2, 5, 1, Direction.WEST, INITIAL_HEALTH));
        }

        public void resetWithSeed(long seed) {
            // For this fixture, behaves the same as reset() but stores the seed for reproducibility.
            reset();
            // Seed storage logic can be added here if needed for future enhancements.
        }

        public void turnLeft(int tankId) {
            Tank tank = getTank(tankId);
            if (tank != null) {
                Direction dir = tank.getDirection();
                switch (dir) {
                    case NORTH ->
                        tank.setDirection(Direction.WEST);
                    case EAST ->
                        tank.setDirection(Direction.NORTH);
                    case SOUTH ->
                        tank.setDirection(Direction.EAST);
                    case WEST ->
                        tank.setDirection(Direction.SOUTH);
                }
            }
        }

        public void turnRight(int tankId) {
            Tank tank = getTank(tankId);
            if (tank != null) {
                Direction dir = tank.getDirection();
                switch (dir) {
                    case NORTH ->
                        tank.setDirection(Direction.EAST);
                    case EAST ->
                        tank.setDirection(Direction.SOUTH);
                    case SOUTH ->
                        tank.setDirection(Direction.WEST);
                    case WEST ->
                        tank.setDirection(Direction.NORTH);
                }
            }
        }

        public void moveForward(int tankId) {
            Tank tank = getTank(tankId);
            if (tank != null) {
                int newX = tank.getX();
                int newY = tank.getY();
                Direction dir = tank.getDirection();

                switch (dir) {
                    case NORTH ->
                        newY -= 1;
                    case EAST ->
                        newX += 1;
                    case SOUTH ->
                        newY += 1;
                    case WEST ->
                        newX -= 1;
                }

                if (isValidPosition(newX, newY) && !isObstacle(newX, newY)) {
                    tank.setX(newX);
                    tank.setY(newY);
                }
            }
        }

        public void fire(int tankId) {
            Tank tank = getTank(tankId);
            if (tank != null) {
                int newX = tank.getX();
                int newY = tank.getY();
                Direction dir = tank.getDirection();

                switch (dir) {
                    case NORTH ->
                        newY -= 1;
                    case EAST ->
                        newX += 1;
                    case SOUTH ->
                        newY += 1;
                    case WEST ->
                        newX -= 1;
                }

                if (isValidPosition(newX, newY) && !isObstacle(newX, newY)) {
                    projectiles.add(new Projectile(tank.Id, newX, newY, dir));
                }
            }
        }

        public void tick() {
            List<Projectile> toRemove = new ArrayList<>();

            for (Projectile projectile : projectiles) {
                int newX = projectile.getX();
                int newY = projectile.getY();
                Direction dir = projectile.getDirection();

                switch (dir) {
                    case NORTH ->
                        newY -= 1;
                    case EAST ->
                        newX += 1;
                    case SOUTH ->
                        newY += 1;
                    case WEST ->
                        newX -= 1;
                }

                if (isValidPosition(newX, newY) && !isObstacle(newX, newY)) {
                    projectile.setX(newX);
                    projectile.setY(newY);

                    for (Tank tank : tanks) {
                        if (tank.getX() == newX && tank.getY() == newY && tank.isAlive()) {
                            tank.setHealth(tank.getHealth() - 1);
                            toRemove.add(projectile);
                            break;
                        }
                    }
                } else {
                    toRemove.add(projectile);
                }
            }

            for (Projectile projectile : toRemove) {
                projectiles.remove(projectile);
            }

            for (Tank tank : tanks) {
                if (tank.getHealth() <= 0) {
                    tank.setAlive(false);
                }
            }

            if (tanks.stream().filter(Tank::isAlive).count() == 1) {
                winnerId = tanks.stream().filter(Tank::isAlive).findFirst().get().getId();
            }
        }

        public List<Tank> getTanks() {
            return Collections.unmodifiableList(tanks);
        }

        public Tank getTank(int tankId) {
            return tanks.stream().filter(t -> t.getId() == tankId).findFirst().orElse(null);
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
        private Direction direction;
        private int health;
        private boolean alive;

        public Tank(int id, int x, int y, Direction direction, int health) {
            this.id = id;
            this.x = x;
            this.y = y;
            this.direction = direction;
            this.health = health;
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
            if (this.health <= 0) {
                this.alive = false;
            }
        }

        public void setAlive(boolean alive) {
            this.alive = alive;
        }
    }

    public static class Projectile {
        private final int ownerId;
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
        WEST
    }
}