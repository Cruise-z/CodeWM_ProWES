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
            resetWithSeed(0);
        }

        public void resetWithSeed(long seed) {
            TANKS.get(1).reset(1, 1, Direction.EAST);
            TANKS.get(2).reset(5, 1, Direction.WEST);
            PROJECTILES.clear();
            winnerId = -1;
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
            if (tank != null && !isObstacle(tank.getX() + tank.getDirection().dx, tank.getY() + tank.getDirection().dy)) {
                tank.moveForward();
            }
        }

        public void fire(int tankId) {
            Tank tank = TANKS.get(tankId);
            if (tank != null) {
                int x = tank.getX() + tank.getDirection().dx;
                int y = tank.getY() + tank.getDirection().dy;
                if (!isObstacle(x, y) && isValidPosition(x, y)) {
                    PROJECTILES.add(new Projectile(tank.getId(), x, y, tank.getDirection()));
                }
            }
        }

        public void tick() {
            List<Projectile> toRemove = new ArrayList<>();
            for (Projectile projectile : PROJECTILES) {
                int newX = projectile.getX() + projectile.getDirection().dx;
                int newY = projectile.getY() + projectile.getDirection().dy;
                if (!isValidPosition(newX, newY) || isObstacle(newX, newY)) {
                    toRemove.add(projectile);
                } else {
                    projectile.moveForward();
                    Tank hitTank = TANKS.values().stream()
                            .filter(t -> t.getX() == newX && t.getY() == newY)
                            .findFirst()
                            .orElse(null);
                    if (hitTank != null) {
                        hitTank.takeDamage();
                        if (!hitTank.isAlive()) {
                            winnerId = projectile.getOwnerId();
                        }
                        toRemove.add(projectile);
                    }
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

            public void turnLeft() {
                direction = Direction.values()[(direction.ordinal() + 3) % 4];
            }

            public void turnRight() {
                direction = Direction.values()[(direction.ordinal() + 1) % 4];
            }

            public void moveForward() {
                x += direction.dx;
                y += direction.dy;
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

            public void moveForward() {
                x += direction.dx;
                y += direction.dy;
            }
        }
    }
}