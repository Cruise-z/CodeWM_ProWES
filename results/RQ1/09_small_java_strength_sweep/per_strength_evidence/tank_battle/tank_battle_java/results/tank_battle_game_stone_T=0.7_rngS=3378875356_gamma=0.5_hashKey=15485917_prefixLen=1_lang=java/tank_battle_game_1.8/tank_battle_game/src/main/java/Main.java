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
        private static final int INITIAL_TANK_HEALTH = 2;
        private static final Map<Integer, Tank> tanks;
        private static final List<Projectile> projectiles;
        private static final Map<Integer, Integer> obstacles;
        private int winnerId;

        static {
            tanks = new EnumMap<>(Integer.class);
            tanks.put(1, new Tank(1, 1, 1, Direction.EAST, INITIAL_TANK_HEALTH));
            tanks.put(2, new Tank(2, 5, 1, Direction.WEST, INITIAL_TANK_HEALTH));

            projectiles = new ArrayList<>();

            obstacles = new EnumMap<>(Integer.class);
            obstacles.put(1 * ARENA_WIDTH + 2, 1);
            obstacles.put(3 * ARENA_WIDTH + 3, 1);
            obstacles.put(0 * ARENA_WIDTH + 5, 1);
        }

        public Arena() {
            reset();
        }

        public void reset() {
            tanks.get(1).reset(1, 1, Direction.EAST, INITIAL_TANK_HEALTH);
            tanks.get(2).reset(5, 1, Direction.WEST, INITIAL_TANK_HEALTH);
            projectiles.clear();
            winnerId = -1;
        }

        public void resetWithSeed(long seed) {
            // For this fixture, behaves the same as reset() but stores the seed for reproducibility.
            reset();
            // Seed storage can be added here if needed for future enhancements.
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
            if (tank == null || !tank.isAlive()) {
                return;
            }

            int newX = tank.getX();
            int newY = tank.getY();
            switch (tank.getDirection()) {
                case NORTH:
                    newY--;
                    break;
                case EAST:
                    newX++;
                    break;
                case SOUTH:
                    newY++;
                    break;
                case WEST:
                    newX--;
                    break;
            }

            if (newX >= 0 && newX < ARENA_WIDTH && newY >= 0 && newY < ARENA_HEIGHT && !isObstacle(newX, newY)) {
                tank.setPosition(newX, newY);
            }
        }

        public void fire(int tankId) {
            Tank tank = tanks.get(tankId);
            if (tank == null || !tank.isAlive()) {
                return;
            }

            int projectileX = tank.getX();
            int projectileY = tank.getY();
            switch (tank.getDirection()) {
                case NORTH:
                    projectileY--;
                    break;
                case EAST:
                    projectileX++;
                    break;
                case SOUTH:
                    projectileY++;
                    break;
                case WEST:
                    projectileX--;
                    break;
            }

            if (projectileX >= 0 && projectileX < ARENA_WIDTH && projectileY >= 0 && projectileY < ARENA_HEIGHT && !isObstacle(projectileX, projectileY)) {
                projectiles.add(new Projectile(tank.getId(), projectileX, projectileY, tank.getDirection()));
            }
        }

        public void tick() {
            List<Projectile> projectilesToRemove = new ArrayList<>();
            for (Projectile projectile : projectiles) {
                int newX = projectile.getX();
                int newY = projectile.getY();
                switch (projectile.getDirection()) {
                    case NORTH:
                        newY--;
                        break;
                    case EAST:
                        newX++;
                        break;
                    case SOUTH:
                        newY++;
                        break;
                    case WEST:
                        newX--;
                        break;
                }

                if (newX < 0 || newX >= ARENA_WIDTH || newY < 0 || newY >= ARENA_HEIGHT || isObstacle(newX, newY)) {
                    projectilesToRemove.add(projectile);
                    continue;
                }

                Tank hitTank = tanks.get(1).getPosition().equals(newX + "," + newY) ? tanks.get(1) : tanks.get(2).getPosition().equals(newX + "," + newY) ? tanks.get(2) : null;
                if (hitTank != null) {
                    hitTank.takeDamage(1);
                    if (!hitTank.isAlive()) {
                        winnerId = (hitTank.getId() == 1) ? 2 : 1;
                    }
                    projectilesToRemove.add(projectile);
                } else {
                    projectile.setPosition(newX, newY);
                }
            }

            projectiles.removeAll(projectilesToRemove);
        }

        public List<Tank> getTanks() {
            return Collections.unmodifiableList(new ArrayList<>(tanks.values()));
        }

        public Tank getTank(int tankId) {
            return tanks.get(tankId);
        }

        public List<Projectile> getProjectiles() {
            return Collections.unmodifiableList(new ArrayList<>(projectiles));
        }

        public int getWinnerId() {
            return winnerId;
        }

        public boolean isObstacle(int x, int y) {
            return obstacles.containsKey(y * ARENA_WIDTH + x);
        }
    }

    public static class Tank {
        private int id;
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

        public void reset(int x, int y, Direction direction, int health) {
            this.x = x;
            this.y = y;
            this.direction = direction;
            this.health = health;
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

        public String getPosition() {
            return x + "," + y;
        }

        public void setPosition(int x, int y) {
            this.x = x;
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

        public void takeDamage(int damage) {
            this.health -= damage;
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

        public int getOwnerId() {
            return ownerId;
        }

        public int getX() {
            return x;
        }

        public int getY() {
            return y;
        }

        public void setPosition(int x, int y) {
            this.x = x;
            this.y = y;
        }

        public Direction getDirection() {
            return direction;
        }
    }

    public enum Direction {
        NORTH, EAST, SOUTH, WEST
    }
}