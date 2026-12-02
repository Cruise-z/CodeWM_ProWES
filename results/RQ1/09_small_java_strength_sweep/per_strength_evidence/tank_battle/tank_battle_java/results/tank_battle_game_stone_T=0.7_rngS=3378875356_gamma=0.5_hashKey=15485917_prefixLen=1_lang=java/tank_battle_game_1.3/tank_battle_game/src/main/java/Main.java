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
        private static final int PROJECTILE_DAMAGE = 1;

        private final Map<Integer, Tank> tanks;
        private final List<Projectile> projectiles;
        private int winnerId;
        private final boolean[][] obstacles;

        public Arena() {
            tanks = new EnumMap<>(Integer.class);
            projectiles = new ArrayList<>();
            winnerId = -1;
            obstacles = new boolean[ARENA_WIDTH][ARENA_HEIGHT];
            initializeObstacles();
            reset();
        }

        public void reset() {
            resetWithSeed(0L);
        }

        public void resetWithSeed(long seed) {
            tanks.clear();
            projectiles.clear();
            winnerId = -1;
            initializeTanks();
        }

        private void initializeTanks() {
            tanks.put(1, new Tank(1, 1, 1, Direction.EAST, INITIAL_TANK_HEALTH));
            tanks.put(2, new Tank(2, 5, 1, Direction.WEST, INITIAL_TANK_HEALTH));
        }

        private void initializeObstacles() {
            for (int i = 0; i < ARENA_WIDTH; i++) {
                for (int j = 0; j < ARENA_HEIGHT; j++) {
                    obstacles[i][j] = false;
                }
            }
            obstacles[1][2] = true;
            obstacles[3][3] = true;
            obstacles[0][5] = true;
        }

        public void turnLeft(int tankId) {
            Tank tank = tanks.get(tankId);
            if (tank != null) {
                Direction newDirection = turn(tank.getDirection(), -1);
                tank.setDirection(newDirection);
            }
        }

        public void turnRight(int tankId) {
            Tank tank = tanks.get(tankId);
            if (tank != null) {
                Direction newDirection = turn(tank.getDirection(), 1);
                tank.setDirection(newDirection);
            }
        }

        private Direction turn(Direction current, int steps) {
            Direction[] directions = Direction.values();
            int index = current.ordinal() + steps;
            if (index < 0) {
                index += directions.length;
            }
            index %= directions.length;
            return directions[index];
        }

        public void moveForward(int tankId) {
            Tank tank = tanks.get(tankId);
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
                if (isValidPosition(newX, newY) && !isObstacle(newX, newY)) {
                    tank.setX(newX);
                    tank.setY(newY);
                }
            }
        }

        public void fire(int tankId) {
            Tank tank = tanks.get(tankId);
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
                if (isValidPosition(newX, newY) && !isObstacle(newX, newY)) {
                    projectiles.add(new Projectile(tankId, newX, newY, tank.getDirection()));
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
                if (!isValidPosition(newX, newY) || isObstacle(newX, newY)) {
                    toRemove.add(projectile);
                } else {
                    projectile.setX(newX);
                    projectile.setY(newY);
                    for (Tank tank : tanks.values()) {
                        if (tank.getId() != projectile.getOwnerId() && tank.getX() == newX && tank.getY() == newY) {
                            tank.takeDamage(PROJECTILE_DAMAGE);
                            if (!tank.isAlive()) {
                                winnerId = projectile.getOwnerId();
                            }
                            toRemove.add(projectile);
                            break;
                        }
                    }
                }
            }
            projectiles.removeAll(toRemove);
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
            return isValidPosition(x, y) && obstacles[x][y];
        }

        private boolean isValidPosition(int x, int y) {
            return x >= 0 && x < ARENA_WIDTH && y >= 0 && y < ARENA_HEIGHT;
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

            public void setDirection(Direction direction) {
                this.direction = direction;
            }

            public int getHealth() {
                return health;
            }

            public boolean isAlive() {
                return health > 0;
            }

            public void takeDamage(int damage) {
                health -= damage;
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

        public enum Direction {
            NORTH,
            EAST,
            SOUTH,
            WEST
        }
    }
}