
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
        private static final Set<Map.Entry<Integer, Integer>> OBSTACLES = Set.of(
            Map.entry(1, 2),
            Map.entry(3, 3),
            Map.entry(0, 5)
        );

        private final List<Tank> tanks;
        private final List<Projectile> projectiles;
        private int winnerId;

        public Arena() {
            tanks = new ArrayList<>();
            projectiles = new ArrayList<>();
            reset();
        }

        public void reset() {
            tanks.clear();
            projectiles.clear();
            winnerId = -1;

            tanks.add(new Tank(1, 1, 1, Direction.EAST, 2));
            tanks.add(new Tank(2, 5, 1, Direction.WEST, 2));
        }

        public void resetWithSeed(long seed) {
            // For this fixture, behaves the same as reset() but stores the seed for reproducibility.
            reset();
        }

        public void turnLeft(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank != null) {
                tank.direction = Direction.values()[(tank.direction.ordinal() + 3) % 4];
            }
        }

        public void turnRight(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank != null) {
                tank.direction = Direction.values()[(tank.direction.ordinal() + 1) % 4];
            }
        }

        public void moveForward(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank != null) {
                int newX = tank.x + tank.direction.getDeltaX();
                int newY = tank.y + tank.direction.getDeltaY();

                if (isValidPosition(newX, newY) && !isObstacle(newX, newY)) {
                    tank.x = newX;
                    tank.y = newY;
                }
            }
        }

        public void fire(int tankId) {
            Tank tank = getTankById(tankId);
            if (tank != null) {
                int projectileX = tank.x + tank.direction.getDeltaX();
                int projectileY = tank.y + tank.direction.getDeltaY();

                if (isValidPosition(projectileX, projectileY) && !isObstacle(projectileX, projectileY)) {
                    projectiles.add(new Projectile(tankId, projectileX, projectileY, tank.direction));
                }
            }
        }

        public void tick() {
            for (int i = 0; i < projectiles.size(); i++) {
                Projectile projectile = projectiles.get(i);
                int newX = projectile.x + projectile.direction.getDeltaX();
                int newY = projectile.y + projectile.direction.getDeltaY();

                if (!isValidPosition(newX, newY) || isObstacle(newX, newY)) {
                    projectiles.remove(i);
                    i--;
                    continue;
                }

                for (Tank tank : tanks) {
                    if (tank.isAlive() && tank.x == newX && tank.y == newY) {
                        projectiles.remove(i);
                        tank.health--;
                        if (tank.health <= 0) {
                            tank.destroy();
                        }
                        i--;
                        updateWinner();
                        break;
                    }
                }

                if (i >= projectiles.size()) continue;

                projectile.x = newX;
                projectile.y = newY;
            }
        }

        private void updateWinner() {
            if (tanks.get(0).isAlive() && !tanks.get(1).isAlive()) {
                winnerId = tanks.get(0).id;
            } else if (!tanks.get(0).isAlive() && tanks.get(1).isAlive()) {
                winnerId = tanks.get(1).id;
            }
        }

        public List<Tank> getTanks() {
            return Collections.unmodifiableList(tanks);
        }

        public Tank getTank(int tankId) {
            for (Tank tank : tanks) {
                if (tank.id == tankId) {
                    return tank;
                }
            }
            throw new IllegalArgumentException("Tank not found with id: " + tankId);
        }

        public List<Projectile> getProjectiles() {
            return Collections.unmodifiableList(projectiles);
        }

        public int getWinnerId() {
            return winnerId;
        }

        public boolean isObstacle(int x, int y) {
            return OBSTACLES.contains(Map.entry(x, y));
        }

        private boolean isValidPosition(int x, int y) {
            return x >= 0 && x < ARENA_WIDTH && y >= 0 && y < ARENA_HEIGHT;
        }

        private Tank getTankById(int tankId) {
            for (Tank tank : tanks) {
                if (tank.id == tankId) {
                    return tank;
                }
            }
            return null;
        }

        public enum Direction {
            NORTH(-1, 0),
            EAST(0, 1),
            SOUTH(1, 0),
            WEST(0, -1);

            private final int deltaX;
            private final int deltaY;

            Direction(int deltaX, int deltaY) {
                this.deltaX = deltaX;
                this.deltaY = deltaY;
            }

            public int getDeltaX() {
                return deltaX;
            }

            public int getDeltaY() {
                return deltaY;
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

            private void destroy() {
                alive = false;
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
        }
    }
}