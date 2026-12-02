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
            // Initialize obstacles
            OBSTACLES.add("1,2");
            OBSTACLES.add("3,3");
            OBSTACLES.add("0,5");

            // Initialize tanks
            TANKS.put(1, new Tank(1, 1, 1, Direction.EAST, 2));
            TANKS.put(2, new Tank(2, 5, 1, Direction.WEST, 2));
        }

        public Arena() {
            reset();
        }

        public void reset() {
            resetWithSeed(0);
        }

        public void resetWithSeed(long seed) {
            // Seed is stored for reproducibility, but not used in this deterministic implementation
            winnerId = -1;
            PROJECTILES.clear();
            for (Tank tank : TANKS.values()) {
                tank.reset();
            }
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
            if (tank == null || !canMoveTo(tank.getX() + tank.getDirection().dx, tank.getY() + tank.getDirection().dy)) {
                return;
            }
            tank.moveForward();
        }

        public void fire(int tankId) {
            Tank tank = TANKS.get(tankId);
            if (tank == null) {
                return;
            }
            int x = tank.getX() + tank.getDirection().dx;
            int y = tank.getY() + tank.getDirection().dy;
            if (canMoveTo(x, y)) {
                PROJECTILES.add(new Projectile(tank.getId(), x, y, tank.getDirection()));
            }
        }

        public void tick() {
            List<Projectile> toRemove = new ArrayList<>();
            for (Projectile projectile : PROJECTILES) {
                int newX = projectile.getX() + projectile.getDirection().dx;
                int newY = projectile.getY() + projectile.getDirection().dy;
                if (!canMoveTo(newX, newY)) {
                    toRemove.add(projectile);
                    continue;
                }
                projectile.setPosition(newX, newY);
                if (collidesWithTank(projectile)) {
                    toRemove.add(projectile);
                    handleCollision(projectile.getOwnerId(), newX, newY);
                }
            }
            PROJECTILES.removeAll(toRemove);
        }

        private boolean collidesWithTank(Projectile projectile) {
            for (Tank tank : TANKS.values()) {
                if (tank.isAlive() && tank.getX() == projectile.getX() && tank.getY() == projectile.getY()) {
                    return true;
                }
            }
            return false;
        }

        private void handleCollision(int ownerId, int x, int y) {
            for (Tank tank : TANKS.values()) {
                if (tank.isAlive() && tank.getX() == x && tank.getY() == y) {
                    tank.takeDamage();
                    if (!tank.isAlive()) {
                        winnerId = (ownerId == 1) ? 2 : 1;
                    }
                    break;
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

        private boolean canMoveTo(int x, int y) {
            return x >= 0 && x < ARENA_WIDTH && y >= 0 && y < ARENA_HEIGHT && !isObstacle(x, y);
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

            public void reset() {
                this.health = 2;
                if (id == 1) {
                    this.x = 1;
                    this.y = 1;
                    this.direction = Direction.EAST;
                } else if (id == 2) {
                    this.x = 5;
                    this.y = 1;
                    this.direction = Direction.WEST;
                }
            }

            public void turnLeft() {
                direction = direction.left();
            }

            public void turnRight() {
                direction = direction.right();
            }

            public void moveForward() {
                this.x += direction.dx;
                this.y += direction.dy;
            }

            public void takeDamage() {
                this.health--;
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

            public void setPosition(int x, int y) {
                this.x = x;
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

        public enum Direction {
            NORTH(-1, 0),
            EAST(0, 1),
            SOUTH(1, 0),
            WEST(0, -1);

            private final int dx;
            private final int dy;

            Direction(int dx, int dy) {
                this.dx = dx;
                this.dy = dy;
            }

            public Direction left() {
                switch (this) {
                    case NORTH: return WEST;
                    case EAST: return NORTH;
                    case SOUTH: return EAST;
                    case WEST: return SOUTH;
                }
                throw new IllegalStateException("Invalid direction");
            }

            public Direction right() {
                switch (this) {
                    case NORTH: return EAST;
                    case EAST: return SOUTH;
                    case SOUTH: return WEST;
                    case WEST: return NORTH;
                }
                throw new IllegalStateException("Invalid direction");
            }
        }
    }
}