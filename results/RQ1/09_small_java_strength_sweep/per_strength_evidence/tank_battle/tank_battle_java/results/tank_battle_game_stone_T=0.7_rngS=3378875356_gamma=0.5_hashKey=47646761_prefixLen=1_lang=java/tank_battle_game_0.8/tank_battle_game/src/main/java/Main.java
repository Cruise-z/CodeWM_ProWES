import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class Main {

    public static void main(String[] args) {
        // Entry point; constructs a fresh Arena and returns immediately without I/O or external effects.
        new Arena();
    }

    public static class Arena {
        private static final int ARENA_WIDTH = 7;
        private static final int ARENA_HEIGHT = 7;
        private static final Set<String> OBSTACLES = new HashSet<>();
        private static final Map<Integer, Tank> TANKS = new EnumMap<>(Direction.class);
        private static final List<Projectile> PROJECTILES = new ArrayList<>();
        private int winnerId = -1;

        static {
            OBSTACLES.add("1,2");
            OBSTACLES.add("3,3");
            OBSTACLES.add("0,5");
            TANKS.put(1, new Tank(1, 1, 1, Direction.EAST));
            TANKS.put(2, new Tank(2, 5, 1, Direction.WEST));
        }

        public Arena() {
            reset();
        }

        public void reset() {
            resetWithSeed(0L);
        }

        public void resetWithSeed(long seed) {
            TANKS.get(1).setPosition(1, 1).setDirection(Direction.EAST).setHealth(2);
            TANKS.get(2).setPosition(5, 1).setDirection(Direction.WEST).setHealth(2);
            PROJECTILES.clear();
            winnerId = -1;
        }

        public void turnLeft(int tankId) {
            Tank tank = TANKS.get(tankId);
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
            Tank tank = TANKS.get(tankId);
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
            Tank tank = TANKS.get(tankId);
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

        public void fire(int tankId) {
            Tank tank = TANKS.get(tankId);
            if (tank != null) {
                int x = tank.getX();
                int y = tank.getY();
                Direction direction = tank.getDirection();
                switch (direction) {
                    case NORTH:
                        y -= 1;
                        break;
                    case EAST:
                        x += 1;
                        break;
                    case SOUTH:
                        y += 1;
                        break;
                    case WEST:
                        x -= 1;
                        break;
                }
                if (isValidPosition(x, y) && !isObstacle(x, y)) {
                    PROJECTILES.add(new Projectile(tankId, x, y, direction));
                }
            }
        }

        public void tick() {
            for (int i = 0; i < PROJECTILES.size(); i++) {
                Projectile projectile = PROJECTILES.get(i);
                int x = projectile.getX();
                int y = projectile.getY();
                Direction direction = projectile.getDirection();
                switch (direction) {
                    case NORTH:
                        y -= 1;
                        break;
                    case EAST:
                        x += 1;
                        break;
                    case SOUTH:
                        y += 1;
                        break;
                    case WEST:
                        x -= 1;
                        break;
                }
                if (isValidPosition(x, y) && !isObstacle(x, y)) {
                    projectile.setPosition(x, y);
                    Tank hitTank = getTankAt(x, y);
                    if (hitTank != null) {
                        hitTank.takeDamage();
                        if (!hitTank.isAlive()) {
                            winnerId = (hitTank.getId() == 1) ? 2 : 1;
                        }
                        PROJECTILES.remove(i);
                        i--;
                    }
                } else {
                    PROJECTILES.remove(i);
                    i--;
                }
            }
        }

        public List<Tank> getTanks() {
            return Collections.unmodifiableList(new ArrayList<>(TANKS.values()));
        }

        public Tank getTank(int tankId) {
            return TANKS.get(tankId);
        }

        public List<Projectile> getProjectiles() {
            return Collections.unmodifiableList(PROJECTILES);
        }

        public int getWinnerId() {
            return winnerId;
        }

        public boolean isObstacle(int x, int y) {
            return OBSTACLES.contains(x + "," + y);
        }

        private boolean isValidPosition(int x, int y) {
            return x >= 0 && x < ARENA_WIDTH && y >= 0 && y < ARENA_HEIGHT;
        }

        private boolean canMove(int x, int y, Direction direction) {
            switch (direction) {
                case NORTH:
                    return isValidPosition(x, y - 1) && !isObstacle(x, y - 1);
                case EAST:
                    return isValidPosition(x + 1, y) && !isObstacle(x + 1, y);
                case SOUTH:
                    return isValidPosition(x, y + 1) && !isObstacle(x, y + 1);
                case WEST:
                    return isValidPosition(x - 1, y) && !isObstacle(x - 1, y);
            }
            return false;
        }

        private Tank getTankAt(int x, int y) {
            for (Tank tank : TANKS.values()) {
                if (tank.getX() == x && tank.getY() == y) {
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

        public Direction getDirection() {
            return direction;
        }

        public Projectile setPosition(int x, int y) {
            this.x = x;
            this.y = y;
            return this;
        }
    }

    public enum Direction {
        NORTH,
        EAST,
        SOUTH,
        WEST
    }
}