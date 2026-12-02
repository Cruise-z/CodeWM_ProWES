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
            // Seed storage for reproducibility, but no randomness in this fixture.
            TANKS.get(1).reset(1, 1, Direction.EAST);
            TANKS.get(2).reset(5, 1, Direction.WEST);
            winnerId = -1;
            PROJECTILES.clear();
        }

        public void turnLeft(int tankId) {
            Tank tank = TANKS.get(tankId);
            if (tank != null) {
                tank.turnLeft();
            }
        }

        public void turnRight(int tankId) {
            Tank tank = TANKS.get(tankId);
            if (tank != null) {
                tank.turnRight();
            }
        }

        public void moveForward(int tankId) {
            Tank tank = TANKS.get(tankId);
            if (tank != null && canMove(tank.getX(), tank.getY(), tank.getDirection())) {
                switch (tank.getDirection()) {
                    case NORTH:
                        tank.setY(tank.getY() - 1);
                        break;
                    case EAST:
                        tank.setX(tank.getX() + 1);
                        break;
                    case SOUTH:
                        tank.setY(tank.getY() + 1);
                        break;
                    case WEST:
                        tank.setX(tank.getX() - 1);
                        break;
                }
            }
        }

        public void fire(int tankId) {
            Tank tank = TANKS.get(tankId);
            if (tank != null) {
                int x = tank.getX();
                int y = tank.getY();
                switch (tank.getDirection()) {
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
                    PROJECTILES.add(new Projectile(tankId, x, y, tank.getDirection()));
                }
            }
        }

        public void tick() {
            List<Projectile> toRemove = new ArrayList<>();
            for (Projectile projectile : PROJECTILES) {
                int x = projectile.getX();
                int y = projectile.getY();
                switch (projectile.getDirection()) {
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
                    projectile.setX(x);
                    projectile.setY(y);
                    if (TANKS.values().stream().anyMatch(t -> t.getX() == x && t.getY() == y && t.getId() != projectile.getOwnerId())) {
                        Tank hitTank = TANKS.values().stream().filter(t -> t.getX() == x && t.getY() == y).findFirst().orElse(null);
                        if (hitTank != null) {
                            hitTank.takeDamage();
                            if (!hitTank.isAlive()) {
                                winnerId = projectile.getOwnerId();
                            }
                        }
                        toRemove.add(projectile);
                    }
                } else {
                    toRemove.add(projectile);
                }
            }
            PROJECTILES.removeAll(toRemove);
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
                default:
                    return false;
            }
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

        public void reset(int x, int y, Direction direction) {
            this.x = x;
            this.y = y;
            this.direction = direction;
            this.health = 2;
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
            health -= 1;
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

        public void setX(int x) {
            this.x = x;
        }

        public void setY(int y) {
            this.y = y;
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
    }

    public static enum Direction {
        NORTH, EAST, SOUTH, WEST
    }
}