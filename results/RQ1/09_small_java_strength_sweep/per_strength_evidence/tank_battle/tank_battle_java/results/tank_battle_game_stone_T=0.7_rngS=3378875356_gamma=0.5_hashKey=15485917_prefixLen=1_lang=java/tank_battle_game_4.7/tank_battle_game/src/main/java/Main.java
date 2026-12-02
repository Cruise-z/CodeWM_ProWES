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
                int newX = projectile.getX();
                int newY = projectile.getY();

                switch (projectile.direction) {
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

                if (!isValidPosition(newX, newY) || isObstacle(newX, newY)) {
                    return true; // Projectiles outside the map or hitting obstacles are removed.
                }

                projectile.setX(newX);
                projectile.setY(newY);

                int projectId = projectile.ownerId;
                for (Integer id : EnumSet.complementOf(EnumSet.of(Direction.values()[projectId - 1]))) {
                    if (id != projectId && tanksById.containsKey(id) && tanksById.get(id).isAlive()
                            && tanksById.get(id).getX() == projectile.getX() && tanksById.get(id).getY() == projectile.getY()) {
                        takeDamage(id);
                        return true;
                    }
                }

                return false; // Return false to retain projectile if it didn't hit any tank or obstacle.
            });

            // Check for winner.
            if (tanksById.values().stream().filter(Tank::isAlive).count() == 1) {
                winnerId = tanksById.values().stream().filter(Tank::isAlive).findFirst().orElseThrow().id;
            }
        }

        public List<Tank> getTanks() {
            return Collections.unmodifiableList(new ArrayList<>(tanksById.values()));
        }

        public Tank getTank(int tankId) {
            return tanksById.getOrDefault(tankId, null);
        }

        public List<Projectile> getProjectiles() {
            return Collections.unmodifiableList(projectiles);
        }

        public int getWinnerId() {
            return winnerId;
        }

        public boolean isObstacle(int x, int y) {
            return obstaclePositions.getOrDefault(y * ARENA_WIDTH + x, 0) == 1;
        }

        private boolean isValidPosition(int x, int y) {
            return x >= 0 && y >= 0 && x < ARENA_WIDTH && y < ARENA_HEIGHT;
        }

        private void takeDamage(int tankId) {
            if (tanksById.containsKey(tankId)) {
                Tank tank = tanksById.get(tankId);
                int newHealth = tank.health - 1;
                if (newHealth <= 0) {
                    newHealth = 0;
                    winnerId = EnumSet.complementOf(EnumSet.of(tank.getId())).first(); // Only two tanks, so the other is winner.
                }
                tank.health = newHealth;
            }
        }
    }

    public static class Tank {
        private final int id;
        private int x;
        private int y;
        private Direction direction;
        private int health;

        public Tank(int id, int startX, int startY, Direction startDirection, int startHealth) {
            this.id = id;
            this.x = startX;
            this.y = startY;
            this.direction = startDirection;
            this.health = startHealth;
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

        public void setX(int newX) {
            this.x = newX;
        }

        public void setY(int newY) {
            this.y = newY;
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

        public Projectile(int ownerId, int startX, int startY, Direction startDirection) {
            this.ownerId = ownerId;
            this.x = startX;
            this.y = startY;
            this.direction = startDirection;
        }

        public int getOwnerId() {
            return ownerId;
        }

        public int getX() {
            return x;
        }

        public void setX(int newX) {
            this.x = newX;
        }

        public int getY() {
            return y;
        }

        public void setY(int newY) {
            this.y = newY;
        }

        public Direction getDirection() {
            return direction;
        }
    }

    public enum Direction {
        NORTH, EAST, SOUTH, WEST
    }
}