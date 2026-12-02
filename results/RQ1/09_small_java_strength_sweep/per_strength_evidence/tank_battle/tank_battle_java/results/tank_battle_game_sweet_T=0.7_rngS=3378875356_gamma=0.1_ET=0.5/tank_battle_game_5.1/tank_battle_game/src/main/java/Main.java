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
            // For this fixture, reset behaviors the same as reset() but stores the seed for reproducibility.
            reset();
            // Seed storage can be added here if needed for future randomization.
        }

        public void turnLeft(int tankId) {
            Tank tank = tanksById.get(tankId);
            if (tank != null) {
                Direction dir = tank.getDirection();
                switch (dir) {
                    case NORTH -> tank.setDirection(Direction.WEST);
                    case EAST -> tank.setDirection(Direction.NORTH);
                    case SOUTH -> tank.setDirection(Direction.EAST);
                    case WEST -> tank.setDirection(Direction.SOUTH);
                }
            }
        }

        public void turnRight(int tankId) {
            Tank tank = tanksById.get(tankId);
            if (tank != null) {
                Direction dir = tank.getDirection();
                switch (dir) {
                    case NORTH -> tank.setDirection(Direction.EAST);
                    case EAST -> tank.setDirection(Direction.SOUTH);
                    case SOUTH -> tank.setDirection(Direction.WEST);
                    case WEST -> tank.setDirection(Direction.NORTH);
                }
            }
        }

        public void moveForward(int tankId) {
            Tank tank = tanksById.get(tankId);
            if (tank != null) {
                int newX = tank.getX();
                int newY = tank.getY();
                switch (tank.getDirection()) {
                    case NORTH -> newY--;
                    case EAST -> newX++;
                    case SOUTH -> newY++;
                    case WEST -> newX--;
                }
                if (isValidPosition(newX, newY) && !isObstacle(newX, newY)) {
                    tank.setX(newX);
                    tank.setY(newY);
                }
            }
        }

        public void fire(int tankId) {
            Tank tank = tanksById.get(tankId);
            if (tank != null) {
                int projX = tank.getX();
                int projY = tank.getY();
                switch (tank.getDirection()) {
                    case NORTH -> projY--;
                    case EAST -> projX++;
                    case SOUTH -> projY++;
                    case WEST -> projX--;
                }
                if (isValidPosition(projX, projY) && !isObstacle(projX, projY)) {
                    projectiles.add(new Projectile(tankId, projX, projY, tank.getDirection()));
                }
            }
        }

        public void tick() {
            List<Projectile> toRemove = new ArrayList<>();
            for (Projectile projectile : projectiles) {
                int newX = projectile.getX();
                int newY = projectile.getY();
                switch (projectile.getDirection()) {
                    case NORTH -> newY--;
                    case EAST -> newX++;
                    case SOUTH -> newY++;
                    case WEST -> newX--;
                }
                if (isValidPosition(newX, newY)) {
                    if (isObstacle(newX, newY)) {
                        toRemove.add(projectile);
                    } else {
                        boolean hit = false;
                        for (Tank tank : tanks) {
                            if (tank.isAlive() && tank.getX() == newX && tank.getY() == newY) {
                                toRemove.add(projectile);
                                hit = true;
                                tank.setHealth(tank.getHealth() - 1);
                                if (tank.getHealth() <= 0) {
                                    tank.setHealth(0);
                                }
                                if (!tank.isAlive()) {
                                    determineWinner();
                                }
                                break;
                            }
                        }
                        if (!hit) {
                            projectile.setX(newX);
                            projectile.setY(newY);
                        }
                    }
                } else {
                    toRemove.add(projectile);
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

        private boolean isValidPosition(int x, int y) {
            return x >= 0 && x < WIDTH && y >= 0 && y < HEIGHT;
        }

        private void determineWinner() {
            for (Tank tank : tanks) {
                if (tank.isAlive()) {
                    winnerId = tank.getId();
                    break;
                }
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

            public void setHealth(int health) {
                this.health = health;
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
            NORTH, EAST, SOUTH, WEST
        }
    }
}