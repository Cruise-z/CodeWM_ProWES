import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        // Construct a new Arena and return immediately
        new Arena();
    }

    public static class Arena {
        private static final int WIDTH = 7;
        private static final int HEIGHT = 7;
        private static final int INITIAL_HEALTH = 2;
        private static final Map<Integer, Tank> tanksById;
        private static final List<Tank> tanks;
        private static final List<Projectile> projectiles;
        private static final Map<String, Boolean> obstacles;
        private int winnerId;

        static {
            Map<Integer, Tank> tempTanksById = new EnumMap<>(Integer.class);
            List<Tank> tempTanks = new ArrayList<>();
            Map<String, Boolean> tempObstacles = new EnumMap<>(String.class);

            // Initialize default tanks
            tempTanksById.put(1, new Tank(1, 1, 1, Direction.EAST, INITIAL_HEALTH));
            tempTanksById.put(2, new Tank(2, 5, 1, Direction.WEST, INITIAL_HEALTH));
            tempTanks.add(tempTanksById.get(1));
            tempTanks.add(tempTanksById.get(2));

            // Initialize default obstacles
            tempObstacles.put("1,2", true);
            tempObstacles.put("3,3", true);
            tempObstacles.put("0,5", true);

            tanksById = Collections.unmodifiableMap(tempTanksById);
            tanks = Collections.unmodifiableList(tempTanks);
            obstacles = Collections.unmodifiableMap(tempObstacles);
        }

        public Arena() {
            reset();
        }

        public void reset() {
            for (Tank tank : tanks) {
                tank.setHealth(INITIAL_HEALTH);
                switch (tank.getId()) {
                    case 1:
                        tank.setX(1);
                        tank.setY(1);
                        tank.setDirection(Direction.EAST);
                        break;
                    case 2:
                        tank.setX(5);
                        tank.setY(1);
                        tank.setDirection(Direction.WEST);
                        break;
                }
            }
            projectiles.clear();
            winnerId = -1;
        }

        public void resetWithSeed(long seed) {
            // For this fixture, resetWithoutSeed and resetWithSeed behave the same
            reset();
        }

        public void turnLeft(int tankId) {
            Tank tank = tanksById.get(tankId);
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
            Tank tank = tanksById.get(tankId);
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
            Tank tank = tanksById.get(tankId);
            if (tank != null) {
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
                if (newX >= 0 && newX < WIDTH && newY >= 0 && newY < HEIGHT && !isObstacle(newX, newY)) {
                    tank.setX(newX);
                    tank.setY(newY);
                }
            }
        }

        public void fire(int tankId) {
            Tank tank = tanksById.get(tankId);
            if (tank != null) {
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
                if (projectileX >= 0 && projectileX < WIDTH && projectileY >= 0 && projectileY < HEIGHT && !isObstacle(projectileX, projectileY)) {
                    projectiles.add(new Projectile(tankId, projectileX, projectileY, tank.getDirection()));
                }
            }
        }

        public void tick() {
            List<Projectile> toRemove = new ArrayList<>();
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
                if (newX < 0 || newX >= WIDTH || newY < 0 || newY >= HEIGHT || isObstacle(newX, newY)) {
                    toRemove.add(projectile);
                } else {
                    for (Tank tank : tanks) {
                        if (tank.isAlive() && tank.getX() == newX && tank.getY() == newY) {
                            tank.setHealth(tank.getHealth() - 1);
                            if (!tank.isAlive()) {
                                if (tanks.stream().filter(Tank::isAlive).count() == 1) {
                                    winnerId = tanks.stream().filter(Tank::isAlive).findFirst().get().getId();
                                }
                            }
                            toRemove.add(projectile);
                            break;
                        }
                    }
                    if (!toRemove.contains(projectile)) {
                        projectile.setX(newX);
                        projectile.setY(newY);
                    }
                }
            }
            projectiles.removeAll(toRemove);
        }

        public List<Tank> getTanks() {
            return tanks;
        }

        public Tank getTank(int tankId) {
            return tanksById.get(tankId);
        }

        public List<Projectile> getProjectiles() {
            return Collections.unmodifiableList(projectiles);
        }

        public int getWinnerId() {
            return winnerId;
        }

        public boolean isObstacle(int x, int y) {
            return obstacles.containsKey(x + "," + y);
        }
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