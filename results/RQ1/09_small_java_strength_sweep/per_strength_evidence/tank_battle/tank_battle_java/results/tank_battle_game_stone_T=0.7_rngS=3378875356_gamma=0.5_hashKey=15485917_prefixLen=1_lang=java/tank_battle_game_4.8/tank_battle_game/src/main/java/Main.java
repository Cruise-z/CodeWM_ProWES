import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.EnumSet;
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
        private static final Map<Integer, Tank> tanksById = new EnumMap<>(Integer.class);
        private static final List<Projectile> projectiles = new ArrayList<>();
        private static final Map<Integer, Integer> obstaclePositions = Map.of(
            30, 1,  // (1, 2)
            39, 1,  // (3, 3)
            30, 0   // (0, 5)
        );
        private static int winnerId = -1;

        public Arena() {
            reset();
        }

        public void reset() {
            tanksById.clear();
            projectiles.clear();
            winnerId = -1;
            tanksById.put(1, new Tank(1, 1, 0, Direction.EAST, 2));
            tanksById.put(2, new Tank(2, 5, 0, Direction.WEST, 2));
        }

        public void resetWithSeed(long seed) {
            // This method is currently behaving the same as reset() and stores the seed for future use if needed.
            // Since we don't need randomness for the current implementation, we simply reset.
            reset();
        }

        public void turnLeft(int tankId) {
            if (tanksById.containsKey(tankId)) {
                Tank tank = tanksById.get(tankId);
                switch (tank.direction) {
                    case NORTH:
                        tank.direction = Direction.WEST;
                        break;
                    case SOUTH:
                        tank.direction = Direction.EAST;
                        break;
                    case EAST:
                        tank.direction = Direction.NORTH;
                        break;
                    case WEST:
                        tank.direction = Direction.SOUTH;
                        break;
                }
            }
        }

        public void turnRight(int tankId) {
            if (tanksById.containsKey(tankId)) {
                Tank tank = tanksById.get(tankId);
                switch (tank.direction) {
                    case NORTH:
                        tank.direction = Direction.EAST;
                        break;
                    case SOUTH:
                        tank.direction = Direction.WEST;
                        break;
                    case EAST:
                        tank.direction = Direction.SOUTH;
                        break;
                    case WEST:
                        tank.direction = Direction.NORTH;
                        break;
                }
            }
        }

        public void moveForward(int tankId) {
            if (tanksById.containsKey(tankId)) {
                Tank tank = tanksById.get(tankId);
                int newX = tank.x;
                int newY = tank.y;

                switch (tank.direction) {
                    case NORTH:
                        newY--;
                        break;
                    case SOUTH:
                        newY++;
                        break;
                    case EAST:
                        newX++;
                        break;
                    case WEST:
                        newX--;
                        break;
                }

                if (isValidPosition(newX, newY) && !isObstacle(newX, newY)) {
                    tank.setX(newX);
                    tank.setY(newY);
                }
            }
        }

        public void fire(int tankId) {
            if (tanksById.containsKey(tankId)) {
                Tank tank = tanksById.get(tankId);
                int startX = tank.x;
                int startY = tank.y;
                int endX = startX;
                int endY = startY;

                switch (tank.direction) {
                    case NORTH:
                        endY--;
                        break;
                    case SOUTH:
                        endY++;
                        break;
                    case EAST:
                        endX++;
                        break;
                    case WEST:
                        endX--;
                        break;
                }

                if (isValidPosition(endX, endY) && !isObstacle(endX, endY)) {
                    projectiles.add(new Projectile(tankId, endX, endY, tank.direction));
                }
            }
        }

        public void tick() {
            // Move the projectiles and handle collisions.
            projectiles.removeIf(projectile -> {
                int targetX = 0;
                int targetY = 0;

                switch (projectile.direction) {
                    case NORTH:
                        targetY = projectile.getY() - 1;
                        break;
                    case SOUTH:
                        targetY = projectile.getY() + 1;
                        break;
                    case EAST:
                        targetX = projectile.getX() + 1;
                        break;
                    case WEST:
                        targetX = projectile.getX() - 1;
                        break;
                }

                if (!isValidPosition(targetX, targetY) || isObstacle(targetX, targetY)) {
                    return true;
                }

                projectile.setX(targetX);
                projectile.setY(targetY);

                Tank hitTank = getTankAt(targetX, targetY);
                if (hitTank != null) {
                    hitTank.setHealth(hitTank.getHealth() - 1);
                    if (hitTank.getHealth() <= 0) {
                        hitTank.setHealth(0);
                        hitTank.setIsAlive(false);
                        determineWinner();
                    }
                    return true;
                }

                return false;
            });

        }

        private void determineWinner() {
            List<Tank> aliveTanks = getTanks().stream()
                .filter(Tank::isAlive)
                .toList();
            if (aliveTanks.size() == 1) {
                winnerId = aliveTanks.get(0).getId();
            }
        }

        public List<Tank> getTanks() {
            return Collections.unmodifiableList(new ArrayList<>(tanksById.values()));
        }

        public Tank getTank(int tankId) {
            return tanksById.getOrDefault(tankId, null);
        }

        public List<Projectile> getProjectiles() {
            return Collections.unmodifiableList(new ArrayList<>(projectiles));
        }

        public int getWinnerId() {
            return winnerId;
        }

        public boolean isObstacle(int x, int y) {
            return obstaclePositions.containsKey(x + y * ARENA_WIDTH);
        }

        private boolean isValidPosition(int x, int y) {
            return 0 <= x && x < ARENA_WIDTH && 0 <= y && y < ARENA_HEIGHT;
        }

        private Tank getTankAt(int x, int y) {
            for (Tank tank : tanksById.values()) {
                if (tank.x == x && tank.y == y) {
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

        public int getY() {
            return y;
        }

        public void setX(int x) {
            this.x = x;
        }

        public void setY(int y) {
            this.y = y;
        }

        public Direction getDirection() {
            return direction;
        }

        public int getHealth() {
            return health;
        }

        public void setHealth(int health) {
            this.health = health;
        }

        public boolean isAlive() {
            return alive;
        }

        public void setIsAlive(boolean alive) {
            this.alive = alive;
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
        NORTH,
        EAST,
        SOUTH,
        WEST
    }
}