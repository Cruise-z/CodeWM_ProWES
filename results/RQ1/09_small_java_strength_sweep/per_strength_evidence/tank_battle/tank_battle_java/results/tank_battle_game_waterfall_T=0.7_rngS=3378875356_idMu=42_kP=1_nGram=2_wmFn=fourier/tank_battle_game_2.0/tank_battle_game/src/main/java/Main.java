import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public class Main {

    public static void main(String[] args) {
        // Constructs a new Arena and returns immediately without I/O or external effects.
        new Arena();
    }

    public static class Arena {
        private static final int ARENA_WIDTH = 7;
        private static final int ARENA_HEIGHT = 7;
        private static final Map<Integer, Tank> tanks;
        private static final List<Projectile> projectiles;
        private static final List<int[]> obstacles;
        private int winnerId;

        static {
            obstacles = new ArrayList<>();
            obstacles.add(new int[]{1, 2});
            obstacles.add(new int[]{3, 3});
            obstacles.add(new int[]{0, 5});

            tanks = new EnumMap<>(Direction.class);
            tanks.put(1, new Tank(1, 1, 1, Direction.EAST));
            tanks.put(2, new Tank(2, 5, 1, Direction.WEST));

            projectiles = new ArrayList<>();
        }

        public Arena() {
            reset();
        }

        public void reset() {
            resetWithSeed(0L);
        }

        public void resetWithSeed(long seed) {
            winnerId = -1;
            tanks.get(1).setPosition(1, 1).setDirection(Direction.EAST).setHealth(2);
            tanks.get(2).setPosition(5, 1).setDirection(Direction.WEST).setHealth(2);
            projectiles.clear();
        }

        public void turnLeft(int tankId) {
            Tank tank = tanks.get(tankId);
            if (tank != null) {
                switch (tank.getDirection()) {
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
            Tank tank = tanks.get(tankId);
            if (tank != null) {
                switch (tank.getDirection()) {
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
            Tank tank = tanks.get(tankId);
            if (tank != null && canMove(tank.getX(), tank.getY(), tank.getDirection())) {
                switch (tank.getDirection()) {
                    case NORTH:
                        tank.setPosition(tank.getX(), tank.getY() - 1);
                        break;
                    case EAST:
                        tank.setPosition(tank.getX() + 1, tank.getY());
                        break;
                    case SOUTH:
                        tank.setPosition(tank.getX(), tank.getY() + 1);
                        break;
                    case WEST:
                        tank.setPosition(tank.getX() - 1, tank.getY());
                        break;
                }
            }
        }

        private boolean canMove(int x, int y, Direction direction) {
            switch (direction) {
                case NORTH:
                    return y > 0 && !isObstacle(x, y - 1);
                case EAST:
                    return x < ARENA_WIDTH - 1 && !isObstacle(x + 1, y);
                case SOUTH:
                    return y < ARENA_HEIGHT - 1 && !isObstacle(x, y + 1);
                case WEST:
                    return x > 0 && !isObstacle(x - 1, y);
            }
            return false;
        }

        public void fire(int tankId) {
            Tank tank = tanks.get(tankId);
            if (tank != null) {
                int x = tank.getX();
                int y = tank.getY();
                Direction direction = tank.getDirection();

                switch (direction) {
                    case NORTH:
                        if (y > 0 && !isObstacle(x, y - 1)) {
                            projectiles.add(new Projectile(tankId, x, y - 1, direction));
                        }
                        break;
                    case EAST:
                        if (x < ARENA_WIDTH - 1 && !isObstacle(x + 1, y)) {
                            projectiles.add(new Projectile(tankId, x + 1, y, direction));
                        }
                        break;
                    case SOUTH:
                        if (y < ARENA_HEIGHT - 1 && !isObstacle(x, y + 1)) {
                            projectiles.add(new Projectile(tankId, x, y + 1, direction));
                        }
                        break;
                    case WEST:
                        if (x > 0 && !isObstacle(x - 1, y)) {
                            projectiles.add(new Projectile(tankId, x - 1, y, direction));
                        }
                        break;
                }
            }
        }

        public void tick() {
            List<Projectile> toRemove = new ArrayList<>();
            for (Projectile projectile : projectiles) {
                int x = projectile.getX();
                int y = projectile.getY();
                Direction direction = projectile.getDirection();

                switch (direction) {
                    case NORTH:
                        y--;
                        break;
                    case EAST:
                        x++;
                        break;
                    case SOUTH:
                        y++;
                        break;
                    case WEST:
                        x--;
                        break;
                }

                if (x < 0 || x >= ARENA_WIDTH || y < 0 || y >= ARENA_HEIGHT || isObstacle(x, y)) {
                    toRemove.add(projectile);
                } else {
                    Tank targetTank = findTankAt(x, y);
                    if (targetTank != null) {
                        toRemove.add(projectile);
                        targetTank.takeDamage();
                        if (!targetTank.isAlive()) {
                            winnerId = projectile.getOwnerId() == 1 ? 2 : 1;
                        }
                    } else {
                        projectile.setPosition(x, y);
                    }
                }
            }
            projectiles.removeAll(toRemove);
        }

        private Tank findTankAt(int x, int y) {
            for (Tank tank : tanks.values()) {
                if (tank.getX() == x && tank.getY() == y) {
                    return tank;
                }
            }
            return null;
        }

        public List<Tank> getTanks() {
            return Collections.unmodifiableList(new ArrayList<>(tanks.values()));
        }

        public Tank getTank(int tankId) {
            return tanks.get(tankId);
        }

        public List<Projectile> getProjectiles() {
            return Collections.unmodifiableList(projectiles);
        }

        public int getWinnerId() {
            return winnerId;
        }

        public boolean isObstacle(int x, int y) {
            for (int[] obstacle : obstacles) {
                if (obstacle[0] == x && obstacle[1] == y) {
                    return true;
                }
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

        public Tank(int id, int x, int y, Direction direction) {
            this.id = id;
            this.x = x;
            this.y = y;
            this.direction = direction;
            this.health = 2;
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

        public Tank setPosition(int x, int y) {
            this.x = x;
            this.y = y;
            return this;
        }

        public Tank setDirection(Direction direction) {
            this.direction = direction;
            return this;
        }

        public Tank setHealth(int health) {
            this.health = health;
            return this;
        }

        public void takeDamage() {
            health--;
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

        public Projectile setPosition(int x, int y) {
            this.x = x;
            this.y = y;
            return this;
        }
    }

    public static enum Direction {
        NORTH, EAST, SOUTH, WEST
    }
}